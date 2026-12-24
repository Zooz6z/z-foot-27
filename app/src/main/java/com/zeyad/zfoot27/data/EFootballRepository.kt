package com.zeyad.zfoot27.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.FileOutputStream
import java.util.concurrent.TimeUnit
import java.util.zip.GZIPInputStream

@Serializable
data class ApiMeta(
    val game: String = "eFootball 2027",
    @SerialName("game_version") val gameVersion: String = "6.2.1",
    @SerialName("source_last_updated") val sourceLastUpdated: String? = null,
    @SerialName("synced_at_utc") val syncedAtUtc: String? = null,
    @SerialName("total_players") val totalPlayers: Int = 0,
    @SerialName("total_packs") val totalPacks: Int = 0,
    @SerialName("db_sha256") val dbSha256: String = ""
)

data class PlayerCard(
    val id: String,
    val name: String,
    val position: String,
    val overall: Int,
    val maxOverall: Int,
    val cardType: String,
    val packName: String,
    val imageUrl: String,
    val sourceUrl: String
)

data class PackItem(
    val id: String,
    val category: String,
    val title: String,
    val playerCount: Int,
    val releaseDate: String,
    val imageUrl: String,
    val sourceUrl: String
)

data class SyncResult(
    val meta: ApiMeta,
    val players: List<PlayerCard>,
    val packs: List<PackItem>,
    val fromCache: Boolean
)

class EFootballRepository(private val context: Context) {
    private val json = Json { ignoreUnknownKeys = true }
    private val client = OkHttpClient.Builder()
        .connectTimeout(20, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val cdnBase = "https://cdn.jsdelivr.net/gh/Zooz6z/efootball-live-api@main/api/v1"
    private val rawBase = "https://raw.githubusercontent.com/Zooz6z/efootball-live-api/main/api/v1"
    private val dbFile = File(context.filesDir, "efootball.db")
    private val prefs = context.getSharedPreferences("zfoot27_sync", Context.MODE_PRIVATE)

    private fun fetchBytes(path: String): ByteArray {
        val urls = listOf("$cdnBase/$path", "$rawBase/$path")
        var lastError: Exception? = null
        for (url in urls) {
            try {
                val req = Request.Builder()
                    .url(url)
                    .header("Cache-Control", "no-cache")
                    .build()
                client.newCall(req).execute().use { res ->
                    if (res.isSuccessful) {
                        return res.body?.bytes() ?: throw IllegalStateException("Empty response body")
                    }
                }
            } catch (e: Exception) {
                lastError = e
            }
        }
        throw lastError ?: IllegalStateException("Failed to fetch $path")
    }

    suspend fun syncAndLoad(forceRefresh: Boolean = false): SyncResult = withContext(Dispatchers.IO) {
        val cachedSha = prefs.getString("db_sha256", "") ?: ""
        var meta = ApiMeta(
            gameVersion = prefs.getString("game_version", "6.2.1") ?: "6.2.1",
            sourceLastUpdated = prefs.getString("last_updated", null),
            dbSha256 = cachedSha
        )
        var fromCache = true

        try {
            val metaText = fetchBytes("meta.json").toString(Charsets.UTF_8)
            val remoteMeta = json.decodeFromString<ApiMeta>(metaText)
            meta = remoteMeta

            if (forceRefresh || !dbFile.exists() || remoteMeta.dbSha256 != cachedSha) {
                val gzBytes = fetchBytes("efootball.db.gz")
                val tmp = File(context.filesDir, "efootball.db.tmp")
                GZIPInputStream(gzBytes.inputStream()).use { gis ->
                    FileOutputStream(tmp).use { fos -> gis.copyTo(fos) }
                }
                if (dbFile.exists()) dbFile.delete()
                tmp.renameTo(dbFile)
                prefs.edit()
                    .putString("db_sha256", remoteMeta.dbSha256)
                    .putString("game_version", remoteMeta.gameVersion)
                    .putString("last_updated", remoteMeta.sourceLastUpdated)
                    .apply()
                fromCache = false
            }
        } catch (e: Exception) {
            if (!dbFile.exists()) throw e
        }

        val players = readPlayers()
        val packs = readPacks()
        SyncResult(
            meta = meta.copy(totalPlayers = players.size, totalPacks = packs.size),
            players = players,
            packs = packs,
            fromCache = fromCache
        )
    }

    private fun readPlayers(): List<PlayerCard> {
        if (!dbFile.exists()) return emptyList()
        val list = mutableListOf<PlayerCard>()
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READONLY).use { db ->
            db.rawQuery(
                "SELECT id, name, position, overall, max_overall, card_type, pack_name, image_url, source_url " +
                    "FROM players ORDER BY max_overall DESC, overall DESC",
                null
            ).use { c ->
                while (c.moveToNext()) {
                    list.add(
                        PlayerCard(
                            id = c.getString(0) ?: "",
                            name = c.getString(1) ?: "",
                            position = c.getString(2) ?: "N/A",
                            overall = c.getInt(3),
                            maxOverall = c.getInt(4),
                            cardType = c.getString(5) ?: "Standard",
                            packName = c.getString(6) ?: "",
                            imageUrl = c.getString(7) ?: "",
                            sourceUrl = c.getString(8) ?: ""
                        )
                    )
                }
            }
        }
        return list
    }

    private fun readPacks(): List<PackItem> {
        if (!dbFile.exists()) return emptyList()
        val list = mutableListOf<PackItem>()
        SQLiteDatabase.openDatabase(dbFile.absolutePath, null, SQLiteDatabase.OPEN_READONLY).use { db ->
            db.rawQuery(
                "SELECT id, category, title, player_count, release_date, image_url, source_url " +
                    "FROM packs ORDER BY release_date DESC",
                null
            ).use { c ->
                while (c.moveToNext()) {
                    list.add(
                        PackItem(
                            id = c.getString(0) ?: "",
                            category = c.getString(1) ?: "Pack",
                            title = c.getString(2) ?: "",
                            playerCount = c.getInt(3),
                            releaseDate = c.getString(4) ?: "",
                            imageUrl = c.getString(5) ?: "",
                            sourceUrl = c.getString(6) ?: ""
                        )
                    )
                }
            }
        }
        return list
    }
}
