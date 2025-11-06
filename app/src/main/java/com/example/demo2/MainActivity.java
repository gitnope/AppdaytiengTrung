package com.example.demo2;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "AppPrefs";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    private static final String KEY_USER_EMAIL = "userEmail";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        // Kiểm tra xem người dùng đã đăng nhập chưa
        if (!isLoggedIn()) {
            // Nếu chưa, chuyển đến LoginActivity
            goToLogin();
            return; // Dừng thực thi onCreate
        }

        // Nếu đã đăng nhập, hiển thị layout của trang home
        setContentView(R.layout.activity_main);

        TextView textViewWelcome = findViewById(R.id.textViewWelcome);
        Button buttonLogout = findViewById(R.id.buttonLogout);

        // Lấy email người dùng và hiển thị chào mừng
        String userEmail = sharedPreferences.getString(KEY_USER_EMAIL, "bạn");
        textViewWelcome.setText("Chào mừng, " + userEmail + "!");

        // Xử lý sự kiện đăng xuất
        buttonLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Xóa dữ liệu đăng nhập
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.remove(KEY_IS_LOGGED_IN);
                editor.remove(KEY_USER_EMAIL);
                editor.apply();

                // Chuyển về trang đăng nhập
                goToLogin();
            }
        });

        // (Bạn có thể thêm sự kiện click cho các nút bài học ở đây)
        Button buttonLesson1 = findViewById(R.id.buttonLesson1);
        buttonLesson1.setOnClickListener(v -> {
            Toast.makeText(this, "Mở bài 1...", Toast.LENGTH_SHORT).show();
            // (Chuyển đến một Activity bài học mới)
        });
    }

    private boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    private void goToLogin() {
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        startActivity(intent);
        finish(); // Đóng MainActivity để người dùng không thể quay lại bằng nút back
    }
}