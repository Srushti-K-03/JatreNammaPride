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
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class ViewItemsActivity extends AppCompatActivity {

    TextView tvTitle;
    ListView listView;

    FirebaseFirestore db;

    ArrayList<String> itemsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_items);

        tvTitle = findViewById(R.id.tvTitle);
        listView = findViewById(R.id.listView);

        db = FirebaseFirestore.getInstance();

        itemsList = new ArrayList<>();

        String village =
                getIntent().getStringExtra("village");

        String type =
                getIntent().getStringExtra("type");

        if(type.equals("LostItems")) {

            tvTitle.setText("Lost Items");

        }

        else {

            tvTitle.setText("Found Items");

        }

        db.collection(type)
                .whereEqualTo("village", village)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    for(QueryDocumentSnapshot document :
                            queryDocumentSnapshots) {

                        String item =
                                document.getString("item");

                        String desc =
                                document.getString("description");

                        itemsList.add(item + "\n" + desc);

                    }

                    ItemAdapter adapter =
                            new ItemAdapter(itemsList);

                    listView.setAdapter(adapter);

                });

    }

    class ItemAdapter extends ArrayAdapter<String> {

        public ItemAdapter(ArrayList<String> items) {

            super(
                    ViewItemsActivity.this,
                    0,
                    items
            );
        }

        @NonNull
        @Override
        public View getView(int position,
                            @Nullable View convertView,
                            @NonNull ViewGroup parent) {

            View view = LayoutInflater.from(
                    ViewItemsActivity.this
            ).inflate(
                    R.layout.item_lost_found,
                    parent,
                    false
            );

            TextView tvItemName =
                    view.findViewById(R.id.tvItemName);

            TextView tvItemDesc =
                    view.findViewById(R.id.tvItemDesc);

            String fullText =
                    getItem(position);

            String[] parts =
                    fullText.split("\n");

            tvItemName.setText(parts[0]);

            if(parts.length > 1) {

                tvItemDesc.setText(parts[1]);

            }

            return view;
        }
    }
}