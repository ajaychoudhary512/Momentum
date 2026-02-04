package com.example.momentum_sportsclubmanagement;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {


    ImageView imgProfile;
    TextView txtName, txtRole;


    TextView txtTeams, txtTournaments, txtMatches;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);


        imgProfile = findViewById(R.id.imgProfile);
        txtName = findViewById(R.id.txtName);
        txtRole = findViewById(R.id.txtRole);

        txtTeams = findViewById(R.id.txtTeams);
        txtTournaments = findViewById(R.id.txtTournaments);
        txtMatches = findViewById(R.id.txtMatches);


        txtName.setText("Ajay Choudhary");
        txtRole.setText("Club Admin");


        txtTeams.setText("5");
        txtTournaments.setText("3");
        txtMatches.setText("24");


        imgProfile.setImageResource(R.drawable.ic_group);
    }
}
