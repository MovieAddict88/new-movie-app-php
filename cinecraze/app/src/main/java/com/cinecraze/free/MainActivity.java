package com.cinecraze.free;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

import com.gauravk.bubblenavigation.BubbleNavigationLinearView;
import com.gauravk.bubblenavigation.listener.BubbleNavigationChangeListener;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BubbleNavigationLinearView bubbleNavigation = findViewById(R.id.bottom_navigation_view_linear);

        bubbleNavigation.setNavigationChangeListener(new BubbleNavigationChangeListener() {
            @Override
            public void onNavigationChanged(View view, int position) {
                // Handle navigation changes here
                switch (position) {
                    case 0:
                        // Home
                        break;
                    case 1:
                        // Movies
                        break;
                    case 2:
                        // Series
                        break;
                    case 3:
                        // Live TV
                        break;
                }
            }
        });
    }
}
