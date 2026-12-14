package com.example.counter;   // keep YOUR project's package line

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvCount;
    int count = 0;
    Handler handler = new Handler(Looper.getMainLooper());

    // this task adds 1 and schedules itself again after 1 second
    Runnable task = new Runnable() {
        @Override
        public void run() {
            count++;
            tvCount.setText(String.valueOf(count));
            handler.postDelayed(this, 1000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCount = findViewById(R.id.tvCount);

        findViewById(R.id.btnStart).setOnClickListener(v -> {
            handler.removeCallbacks(task);   // avoids double speed on repeated taps
            handler.postDelayed(task, 1000);
        });

        findViewById(R.id.btnStop).setOnClickListener(v -> handler.removeCallbacks(task));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(task);
    }
}