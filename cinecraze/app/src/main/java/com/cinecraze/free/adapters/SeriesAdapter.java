package com.cinecraze.free.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cinecraze.free.R;
import com.cinecraze.free.models.Series;
import com.cinecraze.free.models.WatchlistItem;
import com.cinecraze.free.viewmodel.WatchlistViewModel;
import java.util.List;
import java.util.Set;

public class SeriesAdapter extends RecyclerView.Adapter<SeriesAdapter.SeriesViewHolder> {

    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500";
    private Context context;
    private List<Series> seriesList;
    private Set<Integer> favoriteIds;
    private WatchlistViewModel watchlistViewModel;

    public SeriesAdapter(Context context, List<Series> seriesList, Set<Integer> favoriteIds, WatchlistViewModel watchlistViewModel) {
        this.context = context;
        this.seriesList = seriesList;
        this.favoriteIds = favoriteIds;
        this.watchlistViewModel = watchlistViewModel;
    }

    @NonNull
    @Override
    public SeriesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.series_item, parent, false);
        return new SeriesViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SeriesViewHolder holder, int position) {
        Series series = seriesList.get(position);
        holder.textViewTitle.setText(series.getName());
        Glide.with(context)
                .load(IMAGE_BASE_URL + series.getPosterPath())
                .into(holder.imageViewPoster);

        if (favoriteIds.contains(series.getId())) {
            holder.buttonFavorite.setImageResource(R.drawable.ic_favorite_filled);
        } else {
            holder.buttonFavorite.setImageResource(R.drawable.ic_favorite_border);
        }

        holder.buttonFavorite.setOnClickListener(v -> {
            if (favoriteIds.contains(series.getId())) {
                watchlistViewModel.deleteById(series.getId());
            } else {
                WatchlistItem watchlistItem = new WatchlistItem();
                watchlistItem.setId(series.getId());
                watchlistItem.setTitle(series.getName());
                watchlistItem.setPosterPath(series.getPosterPath());
                watchlistItem.setMediaType("series");
                watchlistItem.setVoteAverage(series.getVoteAverage());
                watchlistViewModel.insert(watchlistItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return seriesList.size();
    }

    public static class SeriesViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewPoster;
        TextView textViewTitle;

        public SeriesViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewPoster = itemView.findViewById(R.id.image_view_poster);
            textViewTitle = itemView.findViewById(R.id.text_view_title);

            itemView.setOnClickListener(v -> {
                // For now, launch the player with a placeholder URL
                android.content.Intent intent = new android.content.Intent(v.getContext(), com.cinecraze.free.PlayerActivity.class);
                v.getContext().startActivity(intent);
            });
        }
    }
}
