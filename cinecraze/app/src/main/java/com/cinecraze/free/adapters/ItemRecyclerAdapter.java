package com.cinecraze.free.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.content.Intent;
import android.widget.ImageButton;

import com.bumptech.glide.Glide;
import com.cinecraze.free.App;
import com.cinecraze.free.PlayerActivity;
import com.cinecraze.free.R;
import com.cinecraze.free.models.Entry;
import com.cinecraze.free.models.InteractionRequest;
import com.cinecraze.free.network.ApiClient;
import com.cinecraze.free.network.ApiService;
import com.cinecraze.free.room.UserDatabase;
import com.cinecraze.free.room.WatchlistItem;

import java.util.List;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ItemRecyclerAdapter extends RecyclerView.Adapter<ItemRecyclerAdapter.ItemViewHolder> {

    private Context context;
    private List<Entry> entryList;

    public ItemRecyclerAdapter(Context context, List<Entry> entryList) {
        this.context = context;
        this.entryList = entryList;
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ItemViewHolder(LayoutInflater.from(context).inflate(R.layout.cat_recycler_row_item, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {
        Entry entry = entryList.get(position);
        Glide.with(context).load(entry.getPoster()).into(holder.itemImage);

        holder.watchLaterButton.setOnClickListener(v -> {
            addToWatchlist(entry);
        });

        holder.itemImage.setOnClickListener(v -> {
            if (entry.getServers() != null && !entry.getServers().isEmpty()) {
                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.VIDEO_URL, entry.getServers().get(0).getUrl());
                context.startActivity(intent);
            }
        });
    }

    private void addToWatchlist(Entry entry) {
        // Add to local database
        UserDatabase database = UserDatabase.getDatabase(context.getApplicationContext());
        WatchlistItem watchlistItem = new WatchlistItem(entry.getId(), entry.getType());
        App.databaseWriteExecutor.execute(() -> {
            database.watchlistDao().addToWatchlist(watchlistItem);
        });

        // Add to backend
        ApiService apiService = ApiClient.getClient().create(ApiService.class);
        InteractionRequest request = new InteractionRequest("like", entry.getId(), entry.getType());
        apiService.likeContent(request).enqueue(new Callback<Void>() {
            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {
                // Handle success
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {
                // Handle failure
            }
        });
    }

    @Override
    public int getItemCount() {
        return entryList.size();
    }

    public static final class ItemViewHolder extends RecyclerView.ViewHolder {
        ImageView itemImage;
        ImageButton watchLaterButton;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.item_image);
            watchLaterButton = itemView.findViewById(R.id.watch_later_button);
        }
    }
}
