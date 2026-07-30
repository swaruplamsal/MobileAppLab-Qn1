package com.example.sampleapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE-Splash";
    private static final int SPLASH_DELAY = 2000;

    Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        Log.d(TAG, "onCreate");

        handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                SharedPreferences sp = getSharedPreferences("MyPrefs", MODE_PRIVATE);
                boolean remember = sp.getBoolean("remember", false);

                Intent i;
                if (remember) {
                    // Session saved earlier, so Login is skipped
                    i = new Intent(SplashActivity.this, HomeActivity.class);
                    i.putExtra("username", sp.getString("username", ""));
                } else {
                    i = new Intent(SplashActivity.this, LoginActivity.class);
                }

                startActivity(i);
                finish();
            }
        }, SPLASH_DELAY);
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");

        // Cancel the pending jump, otherwise rotating during the splash
        // leaves an old Runnable that starts a second activity
        handler.removeCallbacksAndMessages(null);
    }
}
