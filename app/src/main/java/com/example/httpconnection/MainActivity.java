package com.example.httpconnection;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.method.ScrollingMovementMethod;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MainActivity extends AppCompatActivity {
    TextView tvText;
    Button btnLoad;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvText = findViewById(R.id.tv_text);
        btnLoad = findViewById(R.id.btn_load);

        // Cho phép TextView cuộn nếu nội dung dài
        tvText.setMovementMethod(new ScrollingMovementMethod());

        ExecutorService executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnLoad.setOnClickListener(v -> {
            tvText.setText("Đang tải dữ liệu...");
            
            executor.execute(() -> {
                try {
                    URL url = new URL("https://jsonplaceholder.typicode.com/users");
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.setRequestMethod("GET");
                    conn.setConnectTimeout(5000);
                    conn.setReadTimeout(5000);

                    int responseCode = conn.getResponseCode();

                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        String line;
                        StringBuilder result = new StringBuilder();

                        while ((line = reader.readLine()) != null) {
                            result.append(line).append("\n");
                        }
                        reader.close();

                        handler.post(() -> {
                            tvText.setText(result.toString());
                        });
                    } else {
                        handler.post(() -> tvText.setText("Lỗi kết nối: " + responseCode));
                    }
                    conn.disconnect();
                } catch (Exception e) {
                    e.printStackTrace();
                    handler.post(() -> tvText.setText("Lỗi: " + e.getMessage()));
                }
            });
        });
    }
}
