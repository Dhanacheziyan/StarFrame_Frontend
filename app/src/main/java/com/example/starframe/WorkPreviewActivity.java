package com.example.starframe;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.List;
import java.util.ArrayList;

public class WorkPreviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Safe Immersive Mode
        try {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE 
                    | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION 
                    | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
            getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);
        } catch (Exception e) {
            e.printStackTrace();
        }

        setContentView(R.layout.activity_work_preview);

        // Back Button
        ImageButton btnBack = findViewById(R.id.btn_preview_back);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Setup Reels ViewPager
        ViewPager2 viewPager = findViewById(R.id.viewpager_reels);
        
        // Get Professional data which contains the projects
        Professional p = (Professional) getIntent().getSerializableExtra("professional");
        List<Project> projectList;
        
        if (p != null && p.getProjects() != null && !p.getProjects().isEmpty()) {
            projectList = p.getProjects();
        } else {
            // Fallback / Dummy Data if list is empty
            projectList = new ArrayList<>();
            projectList.add(new Project("Cinematic Masterclass", "Exclusive look into the lighting techniques used for premium shoots.", "DOP: Santhosh Sivan", R.drawable.professional, true));
            projectList.add(new Project("Musical Journey", "Behind the scenes of the latest chartbuster track composition.", "Music by ashwin", R.drawable.learning, true));
            projectList.add(new Project("Frame Aesthetics", "A collection of high-res stills from our recent feature film.", "Directed by madesh", R.drawable.friendscircle, false));
        }

        WorkPreviewAdapter adapter = new WorkPreviewAdapter(projectList);
        viewPager.setAdapter(adapter);
        
        // Start at specific project if passed
        int startIndex = getIntent().getIntExtra("start_index", 0);
        viewPager.setCurrentItem(startIndex, false);
    }
}