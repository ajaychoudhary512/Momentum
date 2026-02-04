package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SportsActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    List<MySport> list;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sports);
        recyclerView = findViewById(R.id.recyclerMySports);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        list.add(new MySport("Blue House", "Cricket"));
        list.add(new MySport("Green House", "Football"));

        recyclerView.setAdapter(new MySportsAdapter(this, list));
    }

}