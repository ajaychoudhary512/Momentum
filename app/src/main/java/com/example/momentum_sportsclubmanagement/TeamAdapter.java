package com.example.momentum_sportsclubmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {

    private List<Team> teams = new ArrayList<>();

    public void setTeams(List<Team> teamList) {
        teams.clear();
        teams.addAll(teamList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teams.get(position);

        holder.txtTeamName.setText(team.getName());
        holder.txtSport.setText(team.getSport());

        holder.btnJoin.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        "Joined " + team.getName(),
                        Toast.LENGTH_SHORT).show()
        );
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    static class TeamViewHolder extends RecyclerView.ViewHolder {

        ImageView imgLogo;
        TextView txtTeamName, txtSport;
        Button btnJoin;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);

            imgLogo = itemView.findViewById(R.id.imgLogo);
            txtTeamName = itemView.findViewById(R.id.txtTeamName);
            txtSport = itemView.findViewById(R.id.txtSport);
            btnJoin = itemView.findViewById(R.id.btnJoinTeam);
        }
    }
}
