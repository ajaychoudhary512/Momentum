package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TournamentActivity extends AppCompatActivity {

    private RecyclerView rvTournaments;
    private TourAdapter adapter;
    private List<Tournaments> tournamentList;
    private Button btnCreateTournament;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tournament);

        rvTournaments = findViewById(R.id.rvTournaments);
        btnCreateTournament = findViewById(R.id.btnCreateTournament);
        // Sample data
        tournamentList = new ArrayList<>();
        tournamentList.add(new Tournaments("Summer Cup", "25 Dec 2025", "Knockout"));
        tournamentList.add(new Tournaments("Winter Championship", "10 Jan 2026", "League"));
        tournamentList.add(new Tournaments("City Tournament", "5 Feb 2026", "Knockout"));

        // Setup adapter
        adapter = new TourAdapter(this,tournamentList);
        rvTournaments.setLayoutManager(new LinearLayoutManager(this));
        rvTournaments.setAdapter(adapter);
        
        adapter.setOnItemClickListener(position -> {
            Tournaments tournament = tournamentList.get(position);
            Toast.makeText(this, "View Details: " + tournament.getName(), Toast.LENGTH_SHORT).show();
        });

        btnCreateTournament.setOnClickListener(v ->
                Toast.makeText(this, "Create Tournament Clicked", Toast.LENGTH_SHORT).show()
        );
    }
}
