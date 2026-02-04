package com.example.momentum_sportsclubmanagement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SportAdapter extends RecyclerView.Adapter<SportAdapter.SportViewHolder> {

    Context context;
    List<Sports> sportList;

    public SportAdapter(Context context, List<Sports> sportList) {
        this.context = context;
        this.sportList = sportList;
    }

    @NonNull
    @Override
    public SportViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.sport_item, parent, false);
        return new SportViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SportViewHolder holder, int position) {

        Sports sport = sportList.get(position);

        holder.sportTitle.setText(sport.title);
        holder.sportType.setText(sport.type);
        holder.sportDesc.setText(sport.desc);
        holder.statusBadge.setText(sport.status);

        holder.membersCount.setText(String.valueOf(sport.members));
        holder.teamsCount.setText(String.valueOf(sport.teams));
        holder.eventsCount.setText(String.valueOf(sport.events));

        holder.sportImage.setImageResource(sport.imageRes);
    }

    @Override
    public int getItemCount() {
        return sportList.size();
    }

    public static class SportViewHolder extends RecyclerView.ViewHolder {

        ImageView sportImage;
        TextView sportTitle, sportType, sportDesc, statusBadge;
        TextView membersCount, teamsCount, eventsCount;
        AppCompatButton viewDetailsBtn, joinSportBtn;

        public SportViewHolder(@NonNull View itemView) {
            super(itemView);

            sportImage = itemView.findViewById(R.id.sportImage);
            sportTitle = itemView.findViewById(R.id.sportTitle);
            sportType = itemView.findViewById(R.id.sportType);
            sportDesc = itemView.findViewById(R.id.sportDesc);
            statusBadge = itemView.findViewById(R.id.statusBadge);

            membersCount = itemView.findViewById(R.id.membersCount);
            teamsCount = itemView.findViewById(R.id.teamsCount);
            eventsCount = itemView.findViewById(R.id.eventsCount);

            viewDetailsBtn = itemView.findViewById(R.id.viewDetailsBtn);
            joinSportBtn = itemView.findViewById(R.id.joinSportBtn);
        }
    }
}
