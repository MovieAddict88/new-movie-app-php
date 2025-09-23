package com.cinecraze.free.adapters;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.cinecraze.free.fragments.HomeFragment;
import com.cinecraze.free.fragments.LiveTvFragment;
import com.cinecraze.free.fragments.MoviesFragment;
import com.cinecraze.free.fragments.SeriesFragment;

public class ViewPagerAdapter extends FragmentPagerAdapter {

    public ViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new HomeFragment();
            case 1:
                return new MoviesFragment();
            case 2:
                return new SeriesFragment();
            case 3:
                return new LiveTvFragment();
        }
        return new HomeFragment(); // Default
    }

    @Override
    public int getCount() {
        return 4;
    }
}
