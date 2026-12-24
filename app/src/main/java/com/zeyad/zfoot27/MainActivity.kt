package com.zeyad.zfoot27

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.zeyad.zfoot27.ui.ZFoot27App
import com.zeyad.zfoot27.ui.theme.ZFootTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ZFootTheme {
                ZFoot27App()
            }
        }
    }
}
