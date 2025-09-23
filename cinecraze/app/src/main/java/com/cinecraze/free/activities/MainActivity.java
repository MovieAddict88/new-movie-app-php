package com.cinecraze.free.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.cinecraze.free.R;
import com.cinecraze.free.fragments.MoviesFragment;
import com.cinecraze.free.fragments.SeriesFragment;
import com.cinecraze.free.fragments.TvFragment;
import com.gauravk.bubblenavigation.BubbleNavigationLayout;
import com.gauravk.bubblenavigation.listener.BubbleNavigationChangeListener;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BubbleNavigationLayout bubbleNavigation = findViewById(R.id.bubbleNavigation);

        // Load the default fragment
        loadFragment(new MoviesFragment());

        bubbleNavigation.setNavigationChangeListener(new BubbleNavigationChangeListener() {
            @Override
            public void onNavigationChanged(int viewId, int position) {
                Fragment fragment = null;
                if (position == 0) {
                    fragment = new MoviesFragment();
                } else if (position == 1) {
                    fragment = new SeriesFragment();
                } else if (position == 2) {
                    fragment = new TvFragment();
                }

                if (fragment != null) {
                    loadFragment(fragment);
                }
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();
    }
}
