package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LifeCycleDemo";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: 页面创建");

        EditText etInput = findViewById(R.id.et_input);
        Button btnGo = findViewById(R.id.btn_go);

        // 读取本地保存的数据
        SharedPreferences sp = getSharedPreferences("demo_data", MODE_PRIVATE);
        etInput.setText(sp.getString("last_text", ""));

        btnGo.setOnClickListener(v -> {
            String text = etInput.getText().toString();
            // 保存到本地
            sp.edit().putString("last_text", text).apply();
            // 页面跳转并传值
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("msg", text);
            startActivity(intent);
        });
    }

    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume: 进入前台"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause: 失去焦点"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop: 切入后台"); }
    @Override protected void onRestart() { super.onRestart(); Log.d(TAG, "onRestart: 重新回到前台"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy: 页面销毁"); }
}