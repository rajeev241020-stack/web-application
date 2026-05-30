package com.example.chitchat

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.util.Log

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.chitchat.databinding.ActivitySplashScreenBinding
import androidx.core.graphics.toColorInt

class Splash_Screen : AppCompatActivity() {
    private val binding: ActivitySplashScreenBinding by lazy {
        ActivitySplashScreenBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        val condition="Chit Chat"
        val stringSpan= SpannableString(condition)
        stringSpan.setSpan(ForegroundColorSpan("#CE4F46".toColorInt()),5,condition.length,0)
//        binding.font.text=stringSpan
        Handler(Looper.getMainLooper()).postDelayed({
         startActivity(Intent(this@Splash_Screen, Log_In_Screen::class.java))
            finish()
        },10000)
    }

}