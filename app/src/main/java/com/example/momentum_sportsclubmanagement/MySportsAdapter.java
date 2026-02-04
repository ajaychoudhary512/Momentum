package com.example.momentum_sportsclubmanagement;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MySportsAdapter extends RecyclerView.Adapter<MySportsAdapter.ViewHolder> {

    List<MySport> list;
    Context context;

    public MySportsAdapter(Context context, List<MySport> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_my_sport, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        MySport sport = list.get(position);
        holder.txtTeamName.setText(sport.getTeamName());
        holder.txtSportType.setText(sport.getSportType());

        holder.btnViewDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, SportsDetailsActivity.class);
            intent.putExtra("teamName", sport.getTeamName());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtTeamName, txtSportType;
        Button btnViewDetails;

        ViewHolder(View itemView) {
            super(itemView);
            txtTeamName = itemView.findViewById(R.id.txtTeamName);
            txtSportType = itemView.findViewById(R.id.txtSportType);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        }
    }
}


