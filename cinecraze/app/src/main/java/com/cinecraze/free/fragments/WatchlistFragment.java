package com.cinecraze.free.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.cinecraze.free.R;
import com.cinecraze.free.adapters.WatchlistAdapter;
import com.cinecraze.free.viewmodel.WatchlistViewModel;
import java.util.ArrayList;

public class WatchlistFragment extends Fragment {

    private RecyclerView recyclerView;
    private WatchlistAdapter adapter;
    private WatchlistViewModel viewModel;
    private TextView textViewEmpty;

    public WatchlistFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_watchlist, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.recycler_view_watchlist);
        textViewEmpty = view.findViewById(R.id.text_view_empty_watchlist);

        viewModel = new ViewModelProvider(this).get(WatchlistViewModel.class);
        adapter = new WatchlistAdapter(getContext(), new ArrayList<>(), viewModel);

        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        recyclerView.setAdapter(adapter);

        viewModel.getAllWatchlistItems().observe(getViewLifecycleOwner(), watchlistItems -> {
            if (watchlistItems == null || watchlistItems.isEmpty()) {
                textViewEmpty.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.GONE);
            } else {
                textViewEmpty.setVisibility(View.GONE);
                recyclerView.setVisibility(View.VISIBLE);
                adapter.setWatchlist(watchlistItems);
            }
        });
    }
}
