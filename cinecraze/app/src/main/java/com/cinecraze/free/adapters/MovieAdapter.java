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
import com.cinecraze.free.models.Movie;
import com.cinecraze.free.models.WatchlistItem;
import com.cinecraze.free.viewmodel.WatchlistViewModel;
import java.util.List;
import java.util.Set;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500";
    private Context context;
    private List<Movie> movieList;
    private Set<Integer> favoriteIds;
    private WatchlistViewModel watchlistViewModel;

    public MovieAdapter(Context context, List<Movie> movieList, Set<Integer> favoriteIds, WatchlistViewModel watchlistViewModel) {
        this.context = context;
        this.movieList = movieList;
        this.favoriteIds = favoriteIds;
        this.watchlistViewModel = watchlistViewModel;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.movie_item, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);
        holder.textViewTitle.setText(movie.getTitle());
        Glide.with(context)
                .load(IMAGE_BASE_URL + movie.getPosterPath())
                .into(holder.imageViewPoster);

        if (favoriteIds.contains(movie.getId())) {
            holder.buttonFavorite.setImageResource(R.drawable.ic_favorite_filled);
        } else {
            holder.buttonFavorite.setImageResource(R.drawable.ic_favorite_border);
        }

        holder.buttonFavorite.setOnClickListener(v -> {
            if (favoriteIds.contains(movie.getId())) {
                watchlistViewModel.deleteById(movie.getId());
            } else {
                WatchlistItem watchlistItem = new WatchlistItem();
                watchlistItem.setId(movie.getId());
                watchlistItem.setTitle(movie.getTitle());
                watchlistItem.setPosterPath(movie.getPosterPath());
                watchlistItem.setMediaType("movie");
                watchlistItem.setVoteAverage(movie.getVoteAverage());
                watchlistViewModel.insert(watchlistItem);
            }
        });
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewPoster;
        TextView textViewTitle;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewPoster = itemView.findViewById(R.id.image_view_poster);
            textViewTitle = itemView.findViewById(R.id.text_view_title);

            itemView.setOnClickListener(v -> {
                // For now, launch the player with a placeholder URL
                // In a real app, you would get the URL from the movie object
                // after fetching movie details.
                android.content.Intent intent = new android.content.Intent(v.getContext(), com.cinecraze.free.PlayerActivity.class);
                v.getContext().startActivity(intent);
            });
        }
    }
}
