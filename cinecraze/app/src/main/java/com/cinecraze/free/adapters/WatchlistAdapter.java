package com.cinecraze.free.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cinecraze.free.R;
import com.cinecraze.free.models.WatchlistItem;
import com.cinecraze.free.viewmodel.WatchlistViewModel;
import java.util.List;

public class WatchlistAdapter extends RecyclerView.Adapter<WatchlistAdapter.WatchlistViewHolder> {

    private static final String IMAGE_BASE_URL = "https://image.tmdb.org/t/p/w500";
    private Context context;
    private List<WatchlistItem> watchlist;
    private WatchlistViewModel viewModel;

    public WatchlistAdapter(Context context, List<WatchlistItem> watchlist, WatchlistViewModel viewModel) {
        this.context = context;
        this.watchlist = watchlist;
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public WatchlistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.watchlist_item, parent, false);
        return new WatchlistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WatchlistViewHolder holder, int position) {
        WatchlistItem item = watchlist.get(position);
        holder.textViewTitle.setText(item.getTitle());
        Glide.with(context)
                .load(IMAGE_BASE_URL + item.getPosterPath())
                .into(holder.imageViewPoster);

        holder.buttonDelete.setOnClickListener(v -> {
            viewModel.delete(item);
        });
    }

    @Override
    public int getItemCount() {
        return watchlist.size();
    }

    public void setWatchlist(List<WatchlistItem> watchlist) {
        this.watchlist = watchlist;
        notifyDataSetChanged();
    }

    public static class WatchlistViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewPoster;
        TextView textViewTitle;
        ImageButton buttonDelete;

        public WatchlistViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewPoster = itemView.findViewById(R.id.image_view_poster);
            textViewTitle = itemView.findViewById(R.id.text_view_title);
            buttonDelete = itemView.findViewById(R.id.button_delete);
        }
    }
}
