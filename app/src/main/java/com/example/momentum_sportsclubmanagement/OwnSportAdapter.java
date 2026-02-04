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

public class OwnSportAdapter extends RecyclerView.Adapter<OwnSportAdapter.ViewHolder> {

    private final Context context;
    private final List<OwnSport> sportList;

    public OwnSportAdapter(Context context, List<OwnSport> sportList) {
        this.context = context;
        this.sportList = sportList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_own_sport, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.bind(sportList.get(position));
    }

    @Override
    public int getItemCount() {
        return sportList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtSportName, txtSportCategory, txtTeamsCount;
        AppCompatButton btnViewSport;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtSportName = itemView.findViewById(R.id.txtSportName);
            txtSportCategory = itemView.findViewById(R.id.txtSportCategory);
            txtTeamsCount = itemView.findViewById(R.id.txtTeamsCount);
            btnViewSport = itemView.findViewById(R.id.btnViewSport);
        }

        void bind(OwnSport sport) {
            if (sport == null) return;

            txtSportName.setText(
                    sport.getName() != null ? sport.getName() : "Sport"
            );

            txtSportCategory.setText(
                    sport.getCategory() != null ? sport.getCategory() : "Category"
            );

            txtTeamsCount.setText("Teams: " + sport.getTeamsCount());
        }
    }
}
