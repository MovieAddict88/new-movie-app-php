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
import com.cinecraze.free.models.LiveTv;
import java.util.List;

public class LiveTvAdapter extends RecyclerView.Adapter<LiveTvAdapter.LiveTvViewHolder> {

    private Context context;
    private List<LiveTv> liveTvList;

    public LiveTvAdapter(Context context, List<LiveTv> liveTvList) {
        this.context = context;
        this.liveTvList = liveTvList;
    }

    @NonNull
    @Override
    public LiveTvViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.livetv_item, parent, false);
        return new LiveTvViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LiveTvViewHolder holder, int position) {
        LiveTv liveTv = liveTvList.get(position);
        holder.textViewName.setText(liveTv.getName());
        Glide.with(context)
                .load(liveTv.getLogoUrl())
                .into(holder.imageViewLogo);
    }

    @Override
    public int getItemCount() {
        return liveTvList.size();
    }

    public static class LiveTvViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewLogo;
        TextView textViewName;

        public LiveTvViewHolder(@NonNull View itemView, Context context, List<LiveTv> liveTvList) {
            super(itemView);
            imageViewLogo = itemView.findViewById(R.id.image_view_logo);
            textViewName = itemView.findViewById(R.id.text_view_name);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    LiveTv liveTv = liveTvList.get(position);
                    String videoUrl = liveTv.getStreamUrl();
                    android.content.Intent intent = new android.content.Intent(context, com.cinecraze.free.PlayerActivity.class);
                    if (videoUrl != null && !videoUrl.isEmpty()) {
                        intent.putExtra(com.cinecraze.free.PlayerActivity.EXTRA_VIDEO_URL, videoUrl);
                    }
                    context.startActivity(intent);
                }
            });
        }
    }

    @NonNull
    @Override
    public LiveTvViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.livetv_item, parent, false);
        return new LiveTvViewHolder(view, context, liveTvList);
    }
}
