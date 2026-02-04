package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AvailableActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    AvailableTournamentAdapter adapter;
    List<TournamentModel> tournamentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_available);

        recyclerView = findViewById(R.id.recyclerAvailableTournaments);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tournamentList = new ArrayList<>();

        // 🔹 Temporary Dummy Data (replace with backend later)
        tournamentList.add(new TournamentModel("1", "Inter College Cup", "Football"));
        tournamentList.add(new TournamentModel("2", "State Level League", "Cricket"));
        tournamentList.add(new TournamentModel("3", "Open Championship", "Badminton"));
        tournamentList.add(new TournamentModel("4", "University Tournament", "Basketball"));

        adapter = new AvailableTournamentAdapter(this, tournamentList);
        recyclerView.setAdapter(adapter);
    }
}
