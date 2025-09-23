package com.cinecraze.free.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.cinecraze.free.DetailActivity;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ContentAdapter;
import com.cinecraze.free.db.AppDatabase;
import com.cinecraze.free.models.Entry;
import java.util.ArrayList;

public class WatchlistFragment extends Fragment implements ContentAdapter.OnItemClickListener {

    private RecyclerView recyclerView;
    private ContentAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_watchlist, container, false);

        recyclerView = view.findViewById(R.id.recycler_view_watchlist);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        adapter = new ContentAdapter(getContext(), new ArrayList<>());
        adapter.setOnItemClickListener(this);
        recyclerView.setAdapter(adapter);

        observeWatchlist();

        return view;
    }

    private void observeWatchlist() {
        AppDatabase database = AppDatabase.getDatabase(getContext());
        database.watchlistDao().getAllWatchlistItems().observe(getViewLifecycleOwner(), entries -> {
            adapter.updateData(entries);
        });
    }

    @Override
    public void onItemClick(Entry entry) {
        Intent intent = new Intent(getActivity(), DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_CONTENT, entry);
        startActivity(intent);
    }
}
