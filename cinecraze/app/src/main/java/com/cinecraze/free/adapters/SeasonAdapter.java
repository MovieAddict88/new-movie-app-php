package com.cinecraze.free.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cinecraze.free.R;
import com.cinecraze.free.models.Episode;
import com.cinecraze.free.models.Season;
import java.util.List;

public class SeasonAdapter extends RecyclerView.Adapter<SeasonAdapter.ViewHolder> {

    private Context context;
    private List<Season> seasonList;
    private EpisodeAdapter.OnItemClickListener episodeClickListener;

    public SeasonAdapter(Context context, List<Season> seasonList, EpisodeAdapter.OnItemClickListener episodeClickListener) {
        this.context = context;
        this.seasonList = seasonList;
        this.episodeClickListener = episodeClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_season, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Season season = seasonList.get(position);
        holder.seasonTitle.setText("Season " + season.getSeasonNumber());

        holder.episodesRecyclerView.setLayoutManager(new LinearLayoutManager(context));
        EpisodeAdapter episodeAdapter = new EpisodeAdapter(context, season.getEpisodes());
        episodeAdapter.setOnItemClickListener(episodeClickListener);
        holder.episodesRecyclerView.setAdapter(episodeAdapter);
    }

    @Override
    public int getItemCount() {
        return seasonList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView seasonTitle;
        RecyclerView episodesRecyclerView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            seasonTitle = itemView.findViewById(R.id.season_title);
            episodesRecyclerView = itemView.findViewById(R.id.recycler_view_episodes);
        }
    }
}
