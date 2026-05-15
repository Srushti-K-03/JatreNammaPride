package com.example.jatrenammapride;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class AIChatActivity extends AppCompatActivity {

    EditText etQuestion;
    Button btnAsk;
    TextView tvResponse;

    FirebaseFirestore db;

    String villageName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aichat);

        etQuestion = findViewById(R.id.etQuestion);
        btnAsk = findViewById(R.id.btnAsk);
        tvResponse = findViewById(R.id.tvResponse);

        db = FirebaseFirestore.getInstance();

        villageName =
                getIntent().getStringExtra("village");

        btnAsk.setOnClickListener(v -> {

            String question =
                    etQuestion.getText()
                            .toString()
                            .toLowerCase();

            // NLP PREPROCESSING
            question = question.trim();

            // EVENTS / SCHEDULE INTENT
            if(question.contains("event") ||
                    question.contains("schedule") ||
                    question.contains("timing") ||
                    question.contains("rathotsava") ||
                    question.contains("music") ||
                    question.contains("dance") ||
                    question.contains("food")) {

                fetchEvents(question);

            }

            // LOST ITEM INTENT
            else if(question.contains("lost")) {

                tvResponse.setText(
                        "You can report or view lost items in the Lost & Found section."
                );

            }

            // FOUND ITEM INTENT
            else if(question.contains("found")) {

                tvResponse.setText(
                        "Found items can be viewed inside the Lost & Found module."
                );

            }

            // FOOD INTENT
            else if(question.contains("food")) {

                tvResponse.setText(
                        "Food stalls are available near the main cultural area."
                );

            }

            // PARKING INTENT
            else if(question.contains("parking")) {

                tvResponse.setText(
                        "Parking facilities are available near the main entrance."
                );

            }

            // HELP INTENT
            else if(question.contains("help")) {

                tvResponse.setText(
                        "Help desks are available near the event entrance."
                );

            }

            // DEFAULT RESPONSE
            else {

                tvResponse.setText(
                        "Sorry, I could not understand your query. Please try asking about events, food, parking, or lost items."
                );

            }

        });

    }

    // DYNAMIC FIREBASE EVENT FETCHING
    private void fetchEvents(String question) {

        db.collection("Events")
                .document(villageName)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if(documentSnapshot.exists()) {

                        String allEvents = "";

                        boolean found = false;

                        for(int i = 1; i <= 3; i++) {

                            String event =
                                    documentSnapshot.getString(
                                            "event" + i
                                    );

                            allEvents += "• " + event + "\n";

                            // EVENT NAME MATCHING

                            if(question.contains("rathotsava")
                                    && event.toLowerCase().contains("rathotsava")) {

                                tvResponse.setText(event);

                                found = true;
                            }

                            else if(question.contains("music")
                                    && event.toLowerCase().contains("music")) {

                                tvResponse.setText(event);

                                found = true;
                            }

                            else if(question.contains("dance")
                                    && event.toLowerCase().contains("dance")) {

                                tvResponse.setText(event);

                                found = true;
                            }

                            else if(question.contains("food")
                                    && event.toLowerCase().contains("food")) {

                                tvResponse.setText(event);

                                found = true;
                            }

                        }

                        // GENERAL EVENT QUERY

                        if(!found) {

                            tvResponse.setText(
                                    "Today's Events:\n\n" + allEvents
                            );

                        }

                    }

                });

    }
}