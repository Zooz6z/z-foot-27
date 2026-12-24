package com.zeyad.zfoot27.data

data class PackUnlockGuide(
    val id: String,
    val packType: String,
    val badge: String,
    val costSummary: String,
    val requiredEvents: List<String>,
    val proTip: String
)

data class FeatureExplainer(
    val id: String,
    val title: String,
    val tag: String,
    val summary: String,
    val howToUse: String
)

data class GameMessageGuide(
    val id: String,
    val title: String,
    val category: String,
    val meaning: String,
    val actionToTake: String
)

object EventsGuideData {

    fun matchUnlockGuideForPack(category: String, title: String): PackUnlockGuide {
        val text = "$category $title".lowercase()
        return when {
            "potw" in text || "pots" in text || "potm" in text -> packUnlockGuides[0]
            "show time" in text -> packUnlockGuides[1]
            "epic" in text || "big time" in text || "legend" in text -> packUnlockGuides[2]
            "manager" in text || "guardiola" in text || "klopp" in text || "wenger" in text -> packUnlockGuides[4]
            "26-27" in text || "club" in text || "messi" in text || "yamal" in text -> packUnlockGuides[3]
            else -> packUnlockGuides[5]
        }
    }

    val packUnlockGuides = listOf(
        PackUnlockGuide(
            id = "potw",
            packType = "POTW / POTS (لاعبي الأسبوع والموسم)",
            badge = "تفتيحة مجانية أسبوعياً",
            costSummary = "1 Chance Deal مجاني + حتى 3 فتحات بـ 100 Coins للفتحة",
            requiredEvents = listOf(
                "ادخل على Matches -> Events -> Tour Event (ضد الكمبيوتر AI).",
                "اجمع 3,000 نقطة (مباراتين فقط على مستوى Top Player أو Superstar).",
                "استلم الـ Chance Deal المجاني من قائمة الـ Inbox وافتح باكدج POTW فوراً.",
                "كمل Challenge Event أونلاين عشان تاخد 50 Coins مجانية كل أسبوع."
            ),
            proTip = "لا تصرف كوينز على POTW إلا لو فيه لاعبين Booster أو 97+ فعلياً زي Mbappé أو Vinicius، لأن الفتحة المجانية كفاية في أغلب الأسابيع."
        ),
        PackUnlockGuide(
            id = "showtime",
            packType = "Show Time (باكدجات المهارات الخارقة)",
            badge = "Box 150 لاعب",
            costSummary = "100 Coins للفتحة أو 900 Coins لـ 10 فتحات (أو Chance Deal من الحملات)",
            requiredEvents = listOf(
                "تابع قائمة Objectives (المهام) في الحملات الموسمية — أحياناً بتنزل تذكرة Show Time مجانية بعد تسجيل 15-20 هدف.",
                "خلص أحداث PvP Challenge Event الأسبوعية لجمع 50-100 Coins أسبوعياً.",
                "سجّل دخول يومياً لجمع مكافآت الـ Login Bonus (50 Coins كل أسبوع)."
            ),
            proTip = "لو معاك أقل من 9,000 Coins ما تفتحش على Box 150 إلا لو عندك استعداد للمخاطرة؛ الأفضل تستنى باكدج فيه 3 لاعبين Show Time بمهارات زي Blitz Curler أو Phenomenal Finishing."
        ),
        PackUnlockGuide(
            id = "epic",
            packType = "Epic & Big Time (الأساطير بـ Double Booster)",
            badge = "أقوى كروت اللعبة",
            costSummary = "100 Coins للفتحة (900 Coins لـ 10 فتحات) + بطاقات Epic مجانية من ركلات الجزاء",
            requiredEvents = listOf(
                "العب Daily Game (ضربة الجزاء اليومية) كل يوم بدون تفويت عشان تفتح صندوق الـ Epic المجاني أوتوماتيك.",
                "في أحداث Festive Season و New Year بتاخد Chance Deals مجانية بمجرد إنهاء مهام الأهداف والمباريات في Campaign Objectives.",
                "اجمع كوينز الـ eFootball League ومكافآت الفعاليات للـ 150-Box."
            ),
            proTip = "كروت الـ Epic دايماً حالتها Permanent B (سهم أخضر أو أزرق)، فاستثمار الكوينز في باكدج أساطير مضمون أفضل على المدى الطويل."
        ),
        PackUnlockGuide(
            id = "club_pack",
            packType = "Club & Ambassador Packs (باكدجات الأندية وميسي/يامال)",
            badge = "مضمون 100% بدون حظ",
            costSummary = "900 إلى 1,500 Coins (بتاخد كل الـ 11 لاعب + مدرب Booster مضمونين)",
            requiredEvents = listOf(
                "ما يحتاجش أحداث معينة — بيتجاب مباشرة من Shop -> Packs.",
                "تقدر تجمع الـ 1,500 Coins مجاناً في حوالي 6-8 أسابيع من: Login Bonus + Challenge Events + Match Pass المجاني."
            ),
            proTip = "أفضل استثمار للاعبين الـ F2P (بدون شحن): بتضمن 11 لاعب قوي ومدرب 88+ بدون أي نسبة حظ."
        ),
        PackUnlockGuide(
            id = "manager",
            packType = "Manager Packs (باكدجات المدربين Booster)",
            badge = "تطوير الفريق بالكامل",
            costSummary = "500 Coins من المتجر (Shop -> Managers)",
            requiredEvents = listOf(
                "ادخل Contract -> Managers أو Shop -> Packs لاختيار مدرب 88+ في أسلوب لعبك (Quick Counter / Possession / LBC).",
                "جمّع الـ 500 Coins من فعاليات الأسبوع والـ Login Bonus خلال شهر واحد."
            ),
            proTip = "أول 500 كوين تجمعهم اصرفهم على مدرب Proficiency 88 بـ Double Booster قبل ما تفتح أي باكدج لاعبين، لأنه بيرفع كل التشكيلة +3."
        ),
        PackUnlockGuide(
            id = "nominating",
            packType = "Nominating Contracts & Free Campaigns (عقود الترشيح)",
            badge = "مجاني عبر Match Pass",
            costSummary = "عقد ترشيح 5 نجوم مجاني من لعب المباريات",
            requiredEvents = listOf(
                "العب أي 15-25 مباراة (حتى ضد AI في Tour Event) عشان تفتح مستويات الـ Regular Match Pass.",
                "استلم عقد الـ 5★ Nominating Contract من Missions -> Match Pass.",
                "ادخل Contract -> Special Player List واختار اللاعب اللي محتاجه مباشرة بدون حظ."
            ),
            proTip = "دايماً راقب تاريخ انتهاء عقود الـ Nominating Contracts في الـ Inbox عشان ما تروحش عليك."
        )
    )

    val featureExplainers = listOf(
        FeatureExplainer(
            id = "double_booster",
            title = "Double Booster (التعزيز المزدوج)",
            tag = "ميزة أساسية 2027",
            summary = "الكروت الجديدة (Epic / Show Time) فيها Booster ثابت + خانة Booster ثانية تقدر تضيفها بنفسك لرفع 4 طاقات إضافية (+1 لكل طاقة).",
            howToUse = "ادخل على My Team -> اللاعب -> Booster Crafting -> استخدم Select Booster Token (100 توكن) لاختيار الـ Booster المناسب لمركزه زي Striker's Instinct أو Shutdown."
        ),
        FeatureExplainer(
            id = "link_up",
            title = "Manager Proficiency 88+ & Link-Up",
            tag = "تكتيك المدربين",
            summary = "أي مدرب كفاءته 88 في أسلوب اللعب بيدي كل لاعب في التشكيلة +3 على كل طاقة فوق 85، ومع Link-Up بيحسن تحركات الخطوط تلقائياً.",
            howToUse = "تأكد إن أسلوب اللعب في Game Plan -> Team Playstyle مطابق لأعلى رقم عند المدرب (مثلاً Quick Counter 88)."
        ),
        FeatureExplainer(
            id = "blitz_curler",
            title = "مهارات Show Time الجديدة (Blitz Curler / Phenomenal)",
            tag = "مهارات ذهبية",
            summary = "Blitz Curler: تسديدات R2 مقوسة بدقة خارقة من خارج المنطقة. Phenomenal Finishing: إنهاء دقيق حتى لو جسم اللاعب مش متوازن. Visionary Pass: تمريرات بتسهل الاستلام والتسديد من لمسة واحدة.",
            howToUse = "استغل Blitz Curler بقطع الجناح للداخل (Cut Inside) والتسديد بـ Controlled Shot من زاوية 45 درجة."
        ),
        FeatureExplainer(
            id = "progression_reset",
            title = "إعادة توزيع النقاط مجاناً (Free Progression Reset)",
            tag = "تطوير اللاعبين",
            summary = "تقدر تعدل توزيع نقاط التطوير (Progression Points) لأي لاعب في أي وقت مجاناً بدون GP لتجربة Build مخصص بدل الـ Auto-Allocate.",
            howToUse = "My Team -> اللاعب -> Player Progression -> Actions -> Reset Player Progression -> وزع النقاط يدوياً حسب مركزك."
        ),
        FeatureExplainer(
            id = "smart_assist",
            title = "Smart Assist (المساعد الذكي في اللعب)",
            tag = "إضافات التحكم",
            summary = "بيساعد تلقائياً في ضبط قوة التمرير، اختيار نوع التسديدة، وتوجيه الدفاع في المواقف الصعبة (مفيد للمبتدئين لكنه يقلل التحكم الدقيق للمحترفين).",
            howToUse = "تقدر تفعله أو تقفله من Extras -> Game Settings -> Play Settings -> Smart Assist."
        )
    )

    val gameMessagesGuide = listOf(
        GameMessageGuide(
            id = "maintenance",
            title = "رسالة الصيانة الأسبوعية (Regular Maintenance)",
            category = "الخميس أسبوعياً",
            meaning = "توقف السيرفرات كل خميس صباحاً لتنزيل تحديث Live Update وتغيير أسهم الحالة (A/B/C/D/E) وإضافة باكدجات POTW والـ Epic الجديدة.",
            actionToTake = "خلّص أي Event باقي فيه ساعات قبل فجر الخميس عشان ما تضيعش منك الـ Chance Deals أو الـ 50 Coins."
        ),
        GameMessageGuide(
            id = "compensation",
            title = "رسائل التعويض والاعتذار (Apology / Compensation)",
            category = "هدايا Inbox",
            meaning = "لما يحصل تمديد صيانة أو خطأ في طاقة لاعب أو فعالية، كونامي بتبعت GP أو Skill Tokens أو Coins كتعويض في الصندوق الوارد.",
            actionToTake = "افتح الـ Inbox واضغط Receive All فوراً لأن أغلب الرسائل لها صلاحية محددة (7 إلى 30 يوم)."
        ),
        GameMessageGuide(
            id = "chance_deal_expiry",
            title = "رسائل Chance Deal & Free Spin",
            category = "تذاكر باكدجات",
            meaning = "تذكرة سحب مجاني على باكدج معين (POTW / Festive / National Legends) جاية من Login Bonus أو إنهاء حدث.",
            actionToTake = "استخدمها قبل انتهاء مدة الباكدج لأن تذكرة الـ Chance Deal بتختفي أوتوماتيك لما الباكدج يتشال من المتجر."
        ),
        GameMessageGuide(
            id = "login_campaign",
            title = "رسائل حملات الدخول (Campaign Login Bonus)",
            category = "كوينز وهدايا",
            meaning = "مكافآت يومية متتالية (كوينز، Exp 10,000، Position Training، أو بطاقة Show Time/Epic مجانية بعد 7 أيام دخول).",
            actionToTake = "افتح اللعبة دقيقة واحدة يومياً بعد الساعة 4 فجراً بتوقيت القاهرة عشان العداد ما يقفش."
        ),
        GameMessageGuide(
            id = "division_rewards",
            title = "رسائل مكافآت الديفيجن (eFootball League Phase Rewards)",
            category = "مكافآت نهاية الموسم",
            meaning = "تتوزع مع بداية كل Phase جديد حسب أعلى Division وصلتله (بطاقة لاعب مجاني + Skill & Position Tokens + GP).",
            actionToTake = "حاول توصل على الأقل Division 3 كل Phase عشان تضمن أعلى حزمة Tokens لتطوير لاعبيك."
        )
    )
}
