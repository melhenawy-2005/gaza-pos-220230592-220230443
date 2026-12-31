package com.example.gazapos.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import com.example.gazapos.MainActivity;
import com.example.gazapos.databinding.ActivitySplashBinding;

public class SplashActivity extends BaseActivity {

    private static final long SPLASH_DELAY = 2000;

    private final Handler handler = new Handler(Looper.getMainLooper());

    private final Runnable openNext = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySplashBinding binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

    @Override
    protected void onStart() {
        super.onStart();
        handler.postDelayed(openNext, SPLASH_DELAY);
    }

    @Override
    protected void onStop() {
        super.onStop();
        handler.removeCallbacks(openNext);
    }
}