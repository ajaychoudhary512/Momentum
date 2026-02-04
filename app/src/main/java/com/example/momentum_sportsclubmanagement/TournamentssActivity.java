package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TournamentssActivity extends AppCompatActivity {

    RecyclerView recyclerTournament;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tournamentss);

        recyclerTournament = findViewById(R.id.recyclerTournament);
        recyclerTournament.setLayoutManager(new LinearLayoutManager(this));

        // Dummy data (replace later with backend)
        List<Tournament> list = new ArrayList<>();
        list.add(new Tournament("Inter School Cup", "Cricket", 16));
        list.add(new Tournament("Champions League", "Football", 12));
        list.add(new Tournament("Summer League", "Basketball", 8));

        TournamentAdapter adapter = new TournamentAdapter(list);
        recyclerTournament.setAdapter(adapter);
    }
}
