package com.example.momentum_sportsclubmanagement;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class DashboardActivity extends AppCompatActivity {

    RecyclerView dashboardRecycler;
    DashboardAdapter adapter;
    List<DashboardItem> dashboardList;
    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dash_board);

        // RecyclerView
        dashboardRecycler = findViewById(R.id.statsRecycler);
        dashboardRecycler.setLayoutManager(new LinearLayoutManager(this));

        dashboardList = new ArrayList<>();
        dashboardList.add(new DashboardItem(R.drawable.trophy, "My Sports"));
        dashboardList.add(new DashboardItem(R.drawable.myteam, "My Team"));
        dashboardList.add(new DashboardItem(R.drawable.wehave, "Available Tournaments"));
        dashboardList.add(new DashboardItem(R.drawable.open, "My Tournaments"));

        adapter = new DashboardAdapter(this, dashboardList);
        dashboardRecycler.setAdapter(adapter);

        // Bottom Navigation
        bottomNavigation = findViewById(R.id.bottomNavigation);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_dashboard) {
                return true;

            } else if (id == R.id.nav_members) {
                startActivity(new Intent(this, TournamentssActivity.class));
                return true;

            } else if (id == R.id.nav_sports) {
                startActivity(new Intent(this, ThirdActivity.class));
                return true;

            } else if (id == R.id.nav_teams) {
                startActivity(new Intent(this, TeamsActivity.class));
                return true;

            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }

            return false;
        });
    }
}
