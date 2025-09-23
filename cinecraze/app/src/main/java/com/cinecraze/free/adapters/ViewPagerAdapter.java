package com.cinecraze.free.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.cinecraze.free.fragments.LiveTVFragment;
import com.cinecraze.free.fragments.MoviesFragment;
import com.cinecraze.free.fragments.SeriesFragment;
import com.cinecraze.free.fragments.WatchlistFragment;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return new MoviesFragment();
            case 1:
                return new SeriesFragment();
            case 2:
                return new LiveTVFragment();
            case 3:
                return new WatchlistFragment();
            default:
                return new MoviesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 4;
    }
}
