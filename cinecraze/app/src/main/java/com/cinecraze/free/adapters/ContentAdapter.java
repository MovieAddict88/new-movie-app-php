package com.cinecraze.free.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.cinecraze.free.R;
import com.cinecraze.free.models.ContentEntry;
import java.util.List;

public class ContentAdapter extends RecyclerView.Adapter<ContentAdapter.ViewHolder> {

    private final Context context;
    private final List<ContentEntry> contentList;

    public ContentAdapter(Context context, List<ContentEntry> contentList) {
        this.context = context;
        this.contentList = contentList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item_content, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ContentEntry content = contentList.get(position);

        // Use Glide to load the poster image
        Glide.with(context)
                .load(content.getPoster())
                .placeholder(R.color.purple_200) // A placeholder color
                .error(R.drawable.ic_logo) // An error image
                .into(holder.posterImageView);
    }

    @Override
    public int getItemCount() {
        return contentList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView posterImageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            posterImageView = itemView.findViewById(R.id.item_poster);
        }
    }
}
