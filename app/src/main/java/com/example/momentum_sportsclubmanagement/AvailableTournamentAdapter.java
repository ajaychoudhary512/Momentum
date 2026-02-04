
package com.example.momentum_sportsclubmanagement;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AvailableTournamentAdapter
        extends RecyclerView.Adapter<AvailableTournamentAdapter.ViewHolder> {

    private Context context;
    private List<TournamentModel> tournamentList;

    public AvailableTournamentAdapter(Context context, List<TournamentModel> tournamentList) {
        this.context = context;
        this.tournamentList = tournamentList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_available_tournament, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        TournamentModel model = tournamentList.get(position);

        holder.txtTournamentName.setText(model.getTournamentName());
        holder.txtSportType.setText(model.getSportType());

        holder.btnViewDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, TournammentDetailsActivity.class);
            intent.putExtra("TOURNAMENT_ID", model.getId());
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tournamentList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgTournament;
        TextView txtTournamentName, txtSportType;
        Button btnViewDetails;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgTournament = itemView.findViewById(R.id.imgTournament);
            txtTournamentName = itemView.findViewById(R.id.txtTournamentName);
            txtSportType = itemView.findViewById(R.id.txtSportType);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
        }
    }
}
