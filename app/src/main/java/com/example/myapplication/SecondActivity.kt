package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvShow = findViewById<TextView>(R.id.tv_show)
        val btnBack = findViewById<Button>(R.id.btn_back)

        val msg = getIntent().getStringExtra("msg")
        tvShow.setText("上一页传来的数据：\n" + msg)

        btnBack.setOnClickListener(View.OnClickListener { v: View? -> finish() })
    }
}