package com.androidstudio.mediremind;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        ImageView ivSplashLogo;
        TextView tvSplashLogoName, tvSplashSlogan;

        ivSplashLogo = findViewById(R.id.ivSplashLogo);
        tvSplashSlogan = findViewById(R.id.tvSplashSlogan);
        tvSplashLogoName = findViewById(R.id.tvSplashLogoName);

        Handler h=new Handler();
                h.postDelayed(new Runnable()
                {
                    @Override
                    public void run()
                    {
                        Intent i = new Intent
                        (SplashActivity.this, LoginActivity.class);
                        startActivity(i);
                        finish();
                    };
                }, 3000);
    }
}