package com.cinecraze.free.activities;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

import com.cinecraze.free.R;
import com.cinecraze.free.adapters.ViewPagerAdapter;
import com.gauravk.bubblenavigation.BubbleNavigationLinearView;
import com.gauravk.bubblenavigation.listener.BubbleNavigationChangeListener;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BubbleNavigationLinearView bubbleNavigation;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        toolbar = findViewById(R.id.toolbar);
        viewPager = findViewById(R.id.view_pager);
        bubbleNavigation = findViewById(R.id.bubble_navigation);

        // Setup Toolbar
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Movies"); // Set initial title

        // Setup ViewPager
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(adapter);
        viewPager.setOffscreenPageLimit(3); // Keep all fragments in memory

        // Link BubbleNavigation with ViewPager
        bubbleNavigation.setNavigationChangeListener((view, position) -> {
            viewPager.setCurrentItem(position, true);
            updateToolbarTitle(position);
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                bubbleNavigation.setCurrentActiveItem(position);
                updateToolbarTitle(position);
            }
        });
    }

    private void updateToolbarTitle(int position) {
        switch (position) {
            case 0:
                getSupportActionBar().setTitle("Movies");
                break;
            case 1:
                getSupportActionBar().setTitle("Series");
                break;
            case 2:
                getSupportActionBar().setTitle("Live TV");
                break;
        }
    }
}
