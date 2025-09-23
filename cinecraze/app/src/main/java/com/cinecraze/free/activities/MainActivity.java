package com.cinecraze.free.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.cinecraze.free.R;
import com.cinecraze.free.adapter.ViewPagerAdapter;
import com.gauravk.bubblenavigation.BubbleNavigationLinearView;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private BubbleNavigationLinearView bubbleNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        bubbleNavigation = findViewById(R.id.bubble_navigation);

        ViewPagerAdapter adapter = new ViewPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(adapter);

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                bubbleNavigation.setCurrentActiveItem(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });

        bubbleNavigation.setNavigationChangeListener((view, position) -> {
            viewPager.setCurrentItem(position, true);
        });
    }
}
