package com.example.myapplication;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LifeCycleDemo";
    private static final int CAMERA_REQ_CODE = 100;
    private TextView tvPermStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: 页面创建");

        EditText etInput = findViewById(R.id.et_input);
        Button btnGo = findViewById(R.id.btn_go);
        Button btnPerm = findViewById(R.id.btn_perm);
        tvPermStatus = findViewById(R.id.tv_perm_status);

        // 1. 读取本地保存的数据
        SharedPreferences sp = getSharedPreferences("demo_data", MODE_PRIVATE);
        etInput.setText(sp.getString("last_text", ""));

        // 2. 点击保存本地并跳转页面
        btnGo.setOnClickListener(v -> {
            String text = etInput.getText().toString().trim();
            if (text.isEmpty()) {
                text = "（未输入内容）";
            }
            sp.edit().putString("last_text", text).apply();

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("msg", text);
            startActivity(intent);
        });

        // 3. 点击申请相机动态权限
        btnPerm.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                tvPermStatus.setText("当前权限状态：已获得相机权限");
                Toast.makeText(this, "已经拥有相机权限", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "权限检查：已拥有相机权限");
            } else {
                ActivityCompat.requestPermissions(
                        MainActivity.this,
                        new String[]{Manifest.permission.CAMERA},
                        CAMERA_REQ_CODE
                );
            }
        });
    }

    // 4. 接收权限弹窗结果
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_REQ_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                tvPermStatus.setText("当前权限状态：用户已允许");
                Toast.makeText(this, "相机权限已允许", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "权限回调：用户允许了相机权限");
            } else {
                tvPermStatus.setText("当前权限状态：用户已拒绝");
                Toast.makeText(this, "相机权限被拒绝", Toast.LENGTH_SHORT).show();
                Log.d(TAG, "权限回调：用户拒绝了相机权限");
            }
        }
    }

    // 5. 完整生命周期日志（用于观察前后台切换）
    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart: 页面可见"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume: 进入前台可交互"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause: 失去焦点"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop: 切入后台不可见"); }
    @Override protected void onRestart() { super.onRestart(); Log.d(TAG, "onRestart: 从后台重新回到前台"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy: 页面销毁"); }
}