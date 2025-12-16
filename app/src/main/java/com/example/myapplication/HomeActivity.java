package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button checkFoodBtn;
    LinearLayout historySection, alertsSection;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        checkFoodBtn = findViewById(R.id.checkFoodBtn);
        historySection = findViewById(R.id.historySection);
        alertsSection  = findViewById(R.id.alertsSection);

        checkFoodBtn.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, CheckFoodActivity.class));
        });

        historySection.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, HistoryActivity.class));
        });

        alertsSection.setOnClickListener(v -> {
            startActivity(new Intent(HomeActivity.this, AlertsActivity.class));
        });
    }
}

