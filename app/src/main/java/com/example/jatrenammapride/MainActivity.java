package com.example.jatrenammapride;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerVillage;
    Button btnContinue;

    String[] villages = {
            "Mysuru Dasara",
            "Kambala Festival",
            "Yellamma Jatre",
            "Hampi Utsav",
            "Banashankari Jatre",
            "Karaga Festival"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerVillage = findViewById(R.id.spinnerVillage);
        btnContinue = findViewById(R.id.btnContinue);

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_dropdown_item,
                        villages
                );

        spinnerVillage.setAdapter(adapter);

        btnContinue.setOnClickListener(v -> {

            String selectedVillage =
                    spinnerVillage.getSelectedItem().toString();

            Intent intent =
                    new Intent(MainActivity.this,
                            DashboardActivity.class);

            intent.putExtra("village", selectedVillage);

            startActivity(intent);
        });
    }
}