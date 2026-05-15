package com.example.jatrenammapride;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    TextView tvVillage;

    LinearLayout btnSchedule,
            btnLost,
            btnAI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        tvVillage = findViewById(R.id.tvVillage);

        btnSchedule = findViewById(R.id.btnSchedule);
        btnLost = findViewById(R.id.btnLost);
        btnAI = findViewById(R.id.btnAI);

        String village =
                getIntent().getStringExtra("village");

        tvVillage.setText(village);

        // OPEN SCHEDULE
        btnSchedule.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            ScheduleActivity.class
                    );

            intent.putExtra(
                    "village",
                    village
            );

            startActivity(intent);

        });

        // OPEN LOST & FOUND
        btnLost.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            LostFoundActivity.class
                    );

            intent.putExtra(
                    "village",
                    village
            );

            startActivity(intent);

        });

        // OPEN AI ASSISTANT
        btnAI.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            DashboardActivity.this,
                            AIChatActivity.class
                    );

            intent.putExtra(
                    "village",
                    village
            );

            startActivity(intent);

        });

    }
}