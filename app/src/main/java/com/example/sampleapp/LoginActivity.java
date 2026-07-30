package com.example.sampleapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private static final String TAG = "LIFECYCLE-Login";

    TextInputLayout tilUsername, tilPassword;
    TextInputEditText etUsername, etPassword;
    CheckBox cbRemember;
    TextView tvError;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        Log.d(TAG, "onCreate");

        tilUsername = findViewById(R.id.tilUsername);
        tilPassword = findViewById(R.id.tilPassword);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);
        tvError = findViewById(R.id.tvError);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                doLogin();
            }
        });
    }

    private void doLogin() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Clear the previous errors before validating again
        tilUsername.setError(null);
        tilPassword.setError(null);
        tvError.setVisibility(View.GONE);

        boolean valid = true;

        if (username.length() < 4) {
            tilUsername.setError(getString(R.string.login_error_username_short));
            valid = false;
        }

        if (password.length() < 6) {
            tilPassword.setError(getString(R.string.login_error_password_short));
            valid = false;
        }

        if (!valid) {
            tvError.setText(R.string.login_error_form);
            tvError.setVisibility(View.VISIBLE);
            return;
        }

        // "Remember me" ticked, so the session is stored in SharedPreferences
        SharedPreferences sp = getSharedPreferences("MyPrefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sp.edit();
        if (cbRemember.isChecked()) {
            editor.putBoolean("remember", true);
            editor.putString("username", username);
        } else {
            editor.clear();
        }
        editor.apply();

        // The username is passed to Home with an explicit Intent
        Intent i = new Intent(LoginActivity.this, HomeActivity.class);
        i.putExtra("username", username);
        startActivity(i);
        finish();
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
    }
}
