package com.example.momentum_sportsclubmanagement;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TournamentAdapter
        extends RecyclerView.Adapter<TournamentAdapter.ViewHolder> {

    private final List<Tournament> list;

    public TournamentAdapter(List<Tournament> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tournament, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position) {

        Tournament t = list.get(position);

        holder.name.setText(t.getName());
        holder.info.setText(
                t.getSport() + " • " + t.getTeams() + " Teams"
        );
    }

    @Override
    public int getItemCount() {
        return list == null ? 0 : list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, info;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.txtTournamentName);
            info = itemView.findViewById(R.id.txtTournamentType);
        }
    }
}
