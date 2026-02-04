package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ThirdActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    SportAdapter adapter;
    ArrayList<Sports> sportList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_third);

        recyclerView = findViewById(R.id.sportsRecyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        sportList = new ArrayList<>();

        // ADDING 4 SPORTS
        sportList.add(new Sports(
                "Cricket", "Outdoor",
                "Bat-and-ball outdoor sport.",
                "Active",
                R.drawable.cricket, 4, 1, 2
        ));

        sportList.add(new Sports(
                "Football", "Outdoor",
                "Team sport played with a spherical ball.",
                "Active",
                R.drawable.football, 11, 2, 3
        ));

        sportList.add(new Sports(
                "Volleyball", "Outdoor",
                "Two teams separated by a net.",
                "Inactive",
                R.drawable.volleyball, 6, 1, 1
        ));

        sportList.add(new Sports(
                "Badminton", "Indoor",
                "Fast-paced racquet sport.",
                "Active",
                R.drawable.badminton, 2, 1, 1
        ));

        adapter = new SportAdapter(this, sportList);
        recyclerView.setAdapter(adapter);
    }
}
