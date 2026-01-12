package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.myapplication.databinding.ActivityMainBinding


class MainActivity : ComponentActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 로그인 버튼 클릭
        binding.btnLogin.setOnClickListener {
            Toast.makeText(this, "로그인 화면으로 이동합니다.", Toast.LENGTH_SHORT).show()
        }

        // 랜덤 번호 추첨 버튼 클릭
        binding.btnRandom.setOnClickListener {
            val luckyNumbers = (1..45).shuffled().take(6).sorted()
            Toast.makeText(this, "추천 번호: $luckyNumbers", Toast.LENGTH_LONG).show()
        }
    }
}
