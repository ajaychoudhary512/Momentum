package com.example.momentum_sportsclubmanagement;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DashboardAdapter
        extends RecyclerView.Adapter<DashboardAdapter.ViewHolder> {

    private Context context;
    private List<DashboardItem> list;

    public DashboardAdapter(Context context, List<DashboardItem> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_dashboard_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder, int position) {

        DashboardItem item = list.get(position);

        holder.imgBanner.setImageResource(item.getImage());
        holder.txtTitle.setText(item.getTitle());

        holder.itemView.setOnClickListener(v -> {

            Intent intent = null;
            String title = item.getTitle();

            if (title.equals("My Sports")) {
                intent = new Intent(context, SportsActivity.class);

            } else if (title.equals("My Team")) {
                intent = new Intent(context, OwnActivity.class);

            } else if (title.equals("Available Tournaments")) {
                intent = new Intent(context, AvailableActivity.class);

            } else if (title.equals("My Tournaments")) {
                intent = new Intent(context, TournamentActivity.class);
            }

            if (intent != null) {
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgBanner;
        TextView txtTitle;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgBanner = itemView.findViewById(R.id.imgBanner);
            txtTitle = itemView.findViewById(R.id.txtTitle);
        }
    }
}
