package com.example.jatrenammapride;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;

public class ScheduleActivity extends AppCompatActivity {

    TextView tvTitle;
    ListView listViewEvents;

    FirebaseFirestore db;

    ArrayList<String> events;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        tvTitle = findViewById(R.id.tvTitle);
        listViewEvents = findViewById(R.id.listViewEvents);

        db = FirebaseFirestore.getInstance();

        String village =
                getIntent().getStringExtra("village");

        tvTitle.setText(village);

        events = new ArrayList<>();

        db.collection("Events")
                .document(village)
                .get()
                .addOnSuccessListener(documentSnapshot -> {

                    if(documentSnapshot.exists()) {

                        for(int i = 1; i <= 3; i++) {

                            String event =
                                    documentSnapshot.getString(
                                            "event" + i
                                    );

                            if(event != null) {
                                events.add(event);
                            }
                        }

                        EventAdapter adapter =
                                new EventAdapter(events);

                        listViewEvents.setAdapter(adapter);
                    }
                });
    }

    class EventAdapter extends ArrayAdapter<String> {

        public EventAdapter(ArrayList<String> events) {
            super(ScheduleActivity.this, 0, events);
        }

        @NonNull
        @Override
        public View getView(int position,
                            @Nullable View convertView,
                            @NonNull ViewGroup parent) {

            View view = LayoutInflater.from(
                    ScheduleActivity.this
            ).inflate(
                    R.layout.item_schedule,
                    parent,
                    false
            );

            TextView tvEventName =
                    view.findViewById(R.id.tvEventName);

            TextView tvEventTime =
                    view.findViewById(R.id.tvEventTime);

            String fullEvent = getItem(position);

            String[] parts =
                    fullEvent.split("-");

            tvEventName.setText(parts[0].trim());

            if(parts.length > 1) {

                tvEventTime.setText(
                        parts[1].trim()
                );

            }

            return view;
        }
    }
}