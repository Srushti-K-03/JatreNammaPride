package com.example.jatrenammapride;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class LostFoundActivity extends AppCompatActivity {

    LinearLayout btnLostItem,
            btnFoundItem,
            btnViewLost,
            btnViewFound;

    Button btnSubmit;

    EditText etItem, etDescription;

    TextView tvVillage;

    String reportType = "";

    FirebaseFirestore db;

    String villageName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lost_found);

        tvVillage = findViewById(R.id.tvVillage);

        btnLostItem = findViewById(R.id.btnLostItem);
        btnFoundItem = findViewById(R.id.btnFoundItem);

        btnViewLost = findViewById(R.id.btnViewLost);
        btnViewFound = findViewById(R.id.btnViewFound);

        btnSubmit = findViewById(R.id.btnSubmit);

        etItem = findViewById(R.id.etItem);
        etDescription = findViewById(R.id.etDescription);

        db = FirebaseFirestore.getInstance();

        villageName =
                getIntent().getStringExtra("village");

        tvVillage.setText(villageName);

        // REPORT LOST
        btnLostItem.setOnClickListener(v -> {

            reportType = "Lost";

            showForm();

        });

        // REPORT FOUND
        btnFoundItem.setOnClickListener(v -> {

            reportType = "Found";

            showForm();

        });

        // SAVE ITEM
        btnSubmit.setOnClickListener(v -> {

            String item =
                    etItem.getText().toString().trim();

            String description =
                    etDescription.getText().toString().trim();

            if(item.isEmpty() || description.isEmpty()) {

                Toast.makeText(
                        LostFoundActivity.this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Map<String, Object> data =
                    new HashMap<>();

            data.put("item", item);

            data.put("description", description);

            data.put("village", villageName);

            String collectionName;

            if(reportType.equals("Lost")) {

                collectionName = "LostItems";

            }

            else {

                collectionName = "FoundItems";

            }

            db.collection(collectionName)
                    .add(data)
                    .addOnSuccessListener(documentReference -> {

                        Toast.makeText(
                                LostFoundActivity.this,
                                reportType +
                                        " Item Saved Successfully",
                                Toast.LENGTH_SHORT
                        ).show();

                        etItem.setText("");
                        etDescription.setText("");

                    });

        });

        // VIEW LOST ITEMS
        btnViewLost.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LostFoundActivity.this,
                            ViewItemsActivity.class
                    );

            intent.putExtra(
                    "village",
                    villageName
            );

            intent.putExtra(
                    "type",
                    "LostItems"
            );

            startActivity(intent);

        });

        // VIEW FOUND ITEMS
        btnViewFound.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            LostFoundActivity.this,
                            ViewItemsActivity.class
                    );

            intent.putExtra(
                    "village",
                    villageName
            );

            intent.putExtra(
                    "type",
                    "FoundItems"
            );

            startActivity(intent);

        });

    }

    private void showForm() {

        etItem.setVisibility(View.VISIBLE);

        etDescription.setVisibility(View.VISIBLE);

        btnSubmit.setVisibility(View.VISIBLE);

    }
}