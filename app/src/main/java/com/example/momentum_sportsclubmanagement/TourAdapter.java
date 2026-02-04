package com.example.momentum_sportsclubmanagement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.appcompat.widget.AppCompatButton;
import java.util.List;

public class TourAdapter extends RecyclerView.Adapter<TourAdapter.ViewHolder> {

    private final Context context;
    private final List<Tournaments> tournamentList;
    private OnItemClickListener listener;

    // Click listener interface
    public interface OnItemClickListener {
        void onViewDetailsClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    // Constructor
    public TourAdapter(Context context, List<Tournaments> tournamentList) {
        this.context = context;
        this.tournamentList = tournamentList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tournament, parent, false);
        return new ViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Tournaments tournament = tournamentList.get(position);
        holder.bind(tournament);
    }

    @Override
    public int getItemCount() {
        return tournamentList.size();
    }

    // ViewHolder
    public static class ViewHolder extends RecyclerView.ViewHolder {

        private final TextView tvTitle;
        private final TextView tvDate;
        private final TextView tvType;
        private final AppCompatButton btnViewDetails;

        public ViewHolder(@NonNull View itemView, OnItemClickListener listener) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.txtTournamentName);
            tvDate = itemView.findViewById(R.id.tvTournamentDate);
            tvType = itemView.findViewById(R.id.txtSportType);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);

            // Safe click listener
            if (btnViewDetails != null) {
                btnViewDetails.setOnClickListener(v -> {
                    if (listener != null) {
                        int position = getAdapterPosition();
                        if (position != RecyclerView.NO_POSITION) {
                            listener.onViewDetailsClick(position);
                        }
                    }
                });
            }
        }

        // Bind data
        public void bind(Tournaments tournament) {
                if (tournament == null) return;

                if (tvTitle != null)
                    tvTitle.setText(
                            tournament.getName() != null ? tournament.getName() : "Unnamed Tournament"
                    );

                if (tvDate != null)
                    tvDate.setText(
                            tournament.getDate() != null ? tournament.getDate() : "Date not set"
                    );

                if (tvType != null)
                    tvType.setText(
                            tournament.getType() != null ? tournament.getType() : "Type not set"
                    );
            }

        }
}
