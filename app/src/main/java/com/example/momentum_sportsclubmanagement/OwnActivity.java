package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class OwnActivity extends AppCompatActivity {

    private RecyclerView rvSports;
    private OwnSportAdapter adapter;
    private List<OwnSport> sportList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_own);

        rvSports = findViewById(R.id.rvSports);

        sportList = new ArrayList<>();

        // Dummy data (replace with backend later)
        sportList.add(new OwnSport("Cricket", "Outdoor", 8));
        sportList.add(new OwnSport("Badminton", "Indoor", 6));

        adapter = new OwnSportAdapter(this, sportList);
        rvSports.setLayoutManager(new LinearLayoutManager(this));
        rvSports.setAdapter(adapter);
    }
}
