package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class TeamsActivity extends AppCompatActivity {

    private TeamAdapter teamAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_teams);

        RecyclerView recyclerView = findViewById(R.id.recyclerTeams);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        teamAdapter = new TeamAdapter();
        recyclerView.setAdapter(teamAdapter);

        // TEMP DATA (replace with backend API)
        List<Team> teams = Arrays.asList(
                new Team("Blue House", "Cricket", "Coach Singh", 2, 11, 0, 0),
                new Team("Green House", "Football", "Coach Kumar", 2, 11, 0, 0)
        );

        teamAdapter.setTeams(teams);
    }
}
