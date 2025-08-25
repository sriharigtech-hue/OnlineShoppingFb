package com.example.onlineshoppingfb.activity

import android.os.Bundle
import com.example.onlineshoppingfb.databinding.ActivityIntroBinding
import android.content.Intent

import androidx.appcompat.app.AppCompatActivity
import com.example.onlineshoppingfb.activity.MainActivity


class IntroActivity : BaseActivity() {
    private lateinit var binding: ActivityIntroBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityIntroBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.startBtn.setOnClickListener {
            startActivity(Intent(this@IntroActivity, MainActivity::class.java))
        }

    }
}