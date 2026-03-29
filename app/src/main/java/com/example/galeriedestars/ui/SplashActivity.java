package com.example.galeriedestars.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.widget.ImageView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.galeriedestars.MainActivity;
import com.example.galeriedestars.R;

public class SplashActivity extends AppCompatActivity {
    ImageView logo;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logo = findViewById(R.id.logo);

        logo.animate().rotation(360f).setDuration(2000);

        logo.animate().scaleX(0.5f).scaleY(0.5f).setDuration(3000);

        logo.animate().translationYBy(1000f).setDuration(2000);

        logo.animate().alpha(0f).setDuration(6000);

        Thread t =new Thread(()->{
            try {
                Thread.sleep(5000);
                startActivity(new Intent(SplashActivity.this, ListActivity.class));
                finish();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        t.start();
    }
}
