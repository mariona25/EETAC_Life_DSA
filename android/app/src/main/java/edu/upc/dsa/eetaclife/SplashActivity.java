package edu.upc.dsa.eetaclife;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DELAY = 2000; // 2 segundos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("EetacLifePrefs", MODE_PRIVATE);
            String token = prefs.getString("token", null);
            String idUser = prefs.getString("idUser", null);

            if ((token != null && !token.isEmpty()) || (idUser != null && !idUser.isEmpty())) {
                startActivity(new Intent(SplashActivity.this, InicioActivity.class));
            } else {
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
            finish();
        }, SPLASH_DELAY);
    }
}