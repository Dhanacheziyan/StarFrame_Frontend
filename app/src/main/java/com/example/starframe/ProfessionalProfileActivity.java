package com.example.starframe;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class ProfessionalProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        setContentView(R.layout.activity_professional_profile);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        
        // --- Back Arrow Fix ---
        findViewById(R.id.btn_profile_back).setOnClickListener(v -> finish());

        // Get Data
        Professional p = (Professional) getIntent().getSerializableExtra("professional");
        if (p != null) {
            // Populate Dummy Projects for Reels if empty
            if (p.getProjects().isEmpty()) {
                p.addProject(new Project(p.getName() + " - Cinematic Reel", "A cinematic exploration of light and shadow.", "Credits: " + p.getName(), R.drawable.learning, true));
                p.addProject(new Project(p.getName() + " - Visual Story Video", "Captured with ultra-wide lenses for maximum depth.", "Directed by: " + p.getName(), R.drawable.professional, true));
                p.addProject(new Project(p.getName() + " - Frame Stills Portfolio", "A collection of high-res stills from our recent shoot.", "Credits: " + p.getName(), R.drawable.friendscircle, false));
                p.addProject(new Project(p.getName() + " - Landscape Shoot", "Scenic landscape photography stills.", "Photographer: " + p.getName(), R.drawable.cinema_banner_2, false));
                p.addProject(new Project(p.getName() + " - Screenplay Pitch Draft", "Full screenplay script outline and pitch deck.", "Writer: " + p.getName(), R.drawable.cinema_banner_3, false));
                p.addProject(new Project(p.getName() + " - Storyboard Document", "Scene-by-scene storyboard sketch annotations.", "Designer: " + p.getName(), R.drawable.cinema_banner_1, false));
            }

            TextView tvName = findViewById(R.id.tv_profile_name);
            TextView tvRole = findViewById(R.id.tv_profile_role);
            ImageView ivProfile = findViewById(R.id.iv_cover_profile);
            TextView tvWorks = findViewById(R.id.tv_works_count);
            TextView tvFollowers = findViewById(R.id.tv_followers_count);

            tvName.setText(p.getName());
            tvRole.setText(p.getRole());
            tvWorks.setText(String.valueOf(p.getWorksCount()));
            tvFollowers.setText(formatCount(p.getFollowersCount()));
            
            if (p.getImageResId() != 0) {
                ivProfile.setImageResource(p.getImageResId());
            }

            // Initially load Videos tab
            populateWorksGrid(p, "VIDEOS");

            // --- Tab Switching Logic ---
            TextView tabVideos = findViewById(R.id.tab_videos);
            TextView tabPhotos = findViewById(R.id.tab_photos);
            TextView tabOthers = findViewById(R.id.tab_others);

            View.OnClickListener tabListener = v -> {
                // Reset all tabs
                resetTab(tabVideos);
                resetTab(tabPhotos);
                resetTab(tabOthers);
                
                // Highlight selected tab
                highlightTab((TextView) v);
                
                String tabText = ((TextView) v).getText().toString();
                populateWorksGrid(p, tabText);
            };

            tabVideos.setOnClickListener(tabListener);
            tabPhotos.setOnClickListener(tabListener);
            tabOthers.setOnClickListener(tabListener);

            // --- Follow Button Actions (Single Click -> Follow, Double Click -> Unfollow) ---
            androidx.appcompat.widget.AppCompatButton btnEditProfile = findViewById(R.id.btn_edit_profile);
            if (btnEditProfile != null) {
                if (p != null) {
                    // Sync followStatus and followersCount from SharedPreferences
                    android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
                    int savedStatus = prefs.getInt("follow_status_" + p.getName(), p.getFollowStatus());
                    int savedCount = prefs.getInt("followers_count_" + p.getName(), p.getFollowersCount());
                    p.setFollowStatus(savedStatus);
                    p.setFollowersCount(savedCount);

                    tvFollowers.setText(formatCount(p.getFollowersCount()));
                    updateProfileFollowButtonState(btnEditProfile, p);
                    checkPrivacyAndSetupVisibility(p);

                    btnEditProfile.setOnClickListener(v -> {
                        if (p.getFollowStatus() == 0) {
                            onFollowAction(btnEditProfile, p);
                        } else {
                            onUnfollowAction(btnEditProfile, p);
                        }
                    });
                } else {
                    btnEditProfile.setOnClickListener(v -> {
                        startActivity(new android.content.Intent(this, ProfileSettingsActivity.class));
                    });
                }
            }

            // --- Hire Action ---
            findViewById(R.id.btn_hire_pro).setOnClickListener(v -> {
                showHireBottomSheet(p);
            });

            // --- Mail Action ---
            findViewById(R.id.btn_mail_contact).setOnClickListener(v -> {
                android.content.Intent emailIntent = new android.content.Intent(android.content.Intent.ACTION_SENDTO);
                emailIntent.setData(android.net.Uri.parse("mailto:"));
                emailIntent.putExtra(android.content.Intent.EXTRA_EMAIL, new String[]{getOriginalEmail(p)});
                emailIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Inquiry from StarFrame User");
                try {
                    startActivity(android.content.Intent.createChooser(emailIntent, "Send Email..."));
                } catch (android.content.ActivityNotFoundException ex) {
                    android.widget.Toast.makeText(this, "No email apps installed.", android.widget.Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    private boolean isVideoProject(Project project) {
        return project.isVideo();
    }

    private boolean isPhotoProject(Project project) {
        if (project.isVideo()) return false;
        String title = project.getTitle().toLowerCase();
        return !title.contains("pitch") && !title.contains("screenplay") && !title.contains("storyboard") && !title.contains("pdf") && !title.contains("draft");
    }

    private boolean isOtherProject(Project project) {
        if (project.isVideo()) return false;
        String title = project.getTitle().toLowerCase();
        return title.contains("pitch") || title.contains("screenplay") || title.contains("storyboard") || title.contains("pdf") || title.contains("draft");
    }

    private void populateWorksGrid(Professional p, String tabName) {
        android.widget.GridLayout gridWorks = findViewById(R.id.grid_works);
        gridWorks.removeAllViews();

        java.util.List<Project> filteredProjects = new java.util.ArrayList<>();
        for (Project proj : p.getProjects()) {
            if (tabName.equals("VIDEOS") && isVideoProject(proj)) {
                filteredProjects.add(proj);
            } else if (tabName.equals("PHOTOS") && isPhotoProject(proj)) {
                filteredProjects.add(proj);
            } else if (tabName.equals("OTHERS") && isOtherProject(proj)) {
                filteredProjects.add(proj);
            }
        }

        // Now dynamically add CardViews for each filtered project
        for (int i = 0; i < filteredProjects.size(); i++) {
            final Project proj = filteredProjects.get(i);
            final int originalIndex = p.getProjects().indexOf(proj);

            // Create MaterialCardView
            com.google.android.material.card.MaterialCardView cardView = new com.google.android.material.card.MaterialCardView(this);
            
            // Layout params
            android.widget.GridLayout.LayoutParams params = new android.widget.GridLayout.LayoutParams();
            params.width = 0;
            params.height = (int) (200 * getResources().getDisplayMetrics().density);
            params.columnSpec = android.widget.GridLayout.spec(android.widget.GridLayout.UNDEFINED, 1f);
            params.setMargins(
                (int) (6 * getResources().getDisplayMetrics().density),
                (int) (6 * getResources().getDisplayMetrics().density),
                (int) (6 * getResources().getDisplayMetrics().density),
                (int) (6 * getResources().getDisplayMetrics().density)
            );
            cardView.setLayoutParams(params);
            cardView.setRadius(16 * getResources().getDisplayMetrics().density);
            cardView.setCardElevation(0);
            cardView.setStrokeWidth(0);

            // Create ImageView
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new android.view.ViewGroup.LayoutParams(
                android.view.ViewGroup.LayoutParams.MATCH_PARENT,
                android.view.ViewGroup.LayoutParams.MATCH_PARENT
            ));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageResource(proj.getMediaResId());

            cardView.addView(imageView);

            // Overlay play button if it's a video
            if (proj.isVideo()) {
                ImageView playIcon = new ImageView(this);
                int iconSize = (int) (36 * getResources().getDisplayMetrics().density);
                android.widget.FrameLayout.LayoutParams playParams = new android.widget.FrameLayout.LayoutParams(iconSize, iconSize);
                playParams.gravity = android.view.Gravity.CENTER;
                playIcon.setLayoutParams(playParams);
                playIcon.setImageResource(R.drawable.ic_play);
                playIcon.setImageTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.WHITE));
                cardView.addView(playIcon);
            }

            // Set OnClickListener
            cardView.setOnClickListener(v -> {
                android.content.Intent previewIntent = new android.content.Intent(this, WorkPreviewActivity.class);
                previewIntent.putExtra("professional", p);
                previewIntent.putExtra("start_index", originalIndex);
                startActivity(previewIntent);
            });

            gridWorks.addView(cardView);
        }
    }

    private void showHireBottomSheet(Professional p) {
        com.google.android.material.bottomsheet.BottomSheetDialog dialog = 
                new com.google.android.material.bottomsheet.BottomSheetDialog(this);
        View sheetView = getLayoutInflater().inflate(R.layout.dialog_hire_pro, null);
        dialog.setContentView(sheetView);

        ImageView ivProfile = sheetView.findViewById(R.id.iv_hire_profile);
        TextView tvName = sheetView.findViewById(R.id.tv_hire_name);
        TextView tvRole = sheetView.findViewById(R.id.tv_hire_role);
        android.widget.EditText etBrief = sheetView.findViewById(R.id.et_hire_brief);
        View btnSend = sheetView.findViewById(R.id.btn_dialog_send_proposal);

        tvName.setText(p.getName());
        tvRole.setText(p.getRole());

        if (p.getImageResId() != 0) {
            ivProfile.setImageResource(p.getImageResId());
        }

        btnSend.setOnClickListener(btn -> {
            String message = etBrief.getText().toString().trim();
            
            if (message.isEmpty()) {
                android.widget.Toast.makeText(this, "Please enter a message", android.widget.Toast.LENGTH_SHORT).show();
                return;
            }

            // Create Intent to send email to the professional's email address
            String emailAddress = getOriginalEmail(p);
            android.content.Intent emailIntent = new android.content.Intent(android.content.Intent.ACTION_SENDTO);
            emailIntent.setData(android.net.Uri.parse("mailto:"));
            emailIntent.putExtra(android.content.Intent.EXTRA_EMAIL, new String[]{emailAddress});
            emailIntent.putExtra(android.content.Intent.EXTRA_SUBJECT, "Hiring Proposal from StarFrame: " + p.getRole());
            emailIntent.putExtra(android.content.Intent.EXTRA_TEXT, message);

            try {
                startActivity(android.content.Intent.createChooser(emailIntent, "Send Hire Email..."));
                dialog.dismiss();
            } catch (android.content.ActivityNotFoundException ex) {
                android.widget.Toast.makeText(this, "No email apps installed.", android.widget.Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    private void highlightTab(TextView tab) {
        tab.setBackgroundResource(R.drawable.insta_pink_gradient);
        tab.setBackgroundTintList(null); // Clear previous tint to show gradient
        tab.setTextColor(android.graphics.Color.WHITE);
        tab.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
    }

    private void resetTab(TextView tab) {
        tab.setBackgroundResource(R.drawable.tag_background);
        tab.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#F1F5F9")));
        tab.setTextColor(android.graphics.Color.parseColor("#64748B"));
        tab.setTypeface(android.graphics.Typeface.DEFAULT);
    }

    private String formatCount(int count) {
        if (count < 1000) return String.valueOf(count);
        if (count < 1000000) return String.format("%.1fk", count / 1000.0);
        return String.format("%.1fM", count / 1000000.0);
    }

    private void updateProfileFollowButtonState(androidx.appcompat.widget.AppCompatButton followBtn, Professional p) {
        if (p.getFollowStatus() == 2) {
            followBtn.setText("Following");
            followBtn.setBackgroundResource(R.drawable.tag_background);
            followBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#F1F5F9")));
            followBtn.setTextColor(android.graphics.Color.parseColor("#1E293B"));
        } else if (p.getFollowStatus() == 1) {
            followBtn.setText("Requested");
            followBtn.setBackgroundResource(R.drawable.tag_background);
            followBtn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.parseColor("#94A3B8")));
            followBtn.setTextColor(android.graphics.Color.WHITE);
        } else {
            followBtn.setText("Follow");
            followBtn.setBackgroundResource(R.drawable.primary_button_blue);
            followBtn.setBackgroundTintList(null); // Clear tint to show blue gradient
            followBtn.setTextColor(android.graphics.Color.WHITE);
        }
    }

    private void onFollowAction(androidx.appcompat.widget.AppCompatButton btn, Professional p) {
        if (p.getFollowStatus() == 0) {
            if (p.isPrivate()) {
                p.setFollowStatus(1); // Set to Requested
                android.widget.Toast.makeText(this, "Request sent to " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
            } else {
                p.setFollowStatus(2); // Set to Following
                p.setFollowersCount(p.getFollowersCount() + 1);
                android.widget.Toast.makeText(this, "Following " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
            }
            
            // Save to SharedPreferences
            android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
            prefs.edit()
                 .putInt("follow_status_" + p.getName(), p.getFollowStatus())
                 .putInt("followers_count_" + p.getName(), p.getFollowersCount())
                 .apply();
            
            TextView tvFollowers = findViewById(R.id.tv_followers_count);
            if (tvFollowers != null) {
                tvFollowers.setText(formatCount(p.getFollowersCount()));
            }
            updateProfileFollowButtonState(btn, p);
            checkPrivacyAndSetupVisibility(p);
        }
    }

    private void onUnfollowAction(androidx.appcompat.widget.AppCompatButton btn, Professional p) {
        if (p.getFollowStatus() == 1 || p.getFollowStatus() == 2) {
            if (p.getFollowStatus() == 2) {
                p.setFollowersCount(Math.max(0, p.getFollowersCount() - 1));
            }
            p.setFollowStatus(0); // Set to None
            
            // Save to SharedPreferences
            android.content.SharedPreferences prefs = getSharedPreferences("StarFramePrefs", MODE_PRIVATE);
            prefs.edit()
                 .putInt("follow_status_" + p.getName(), 0)
                 .putInt("followers_count_" + p.getName(), p.getFollowersCount())
                 .apply();

            TextView tvFollowers = findViewById(R.id.tv_followers_count);
            if (tvFollowers != null) {
                tvFollowers.setText(formatCount(p.getFollowersCount()));
            }
            updateProfileFollowButtonState(btn, p);
            checkPrivacyAndSetupVisibility(p);
            android.widget.Toast.makeText(this, "Request cancelled/Unfollowed " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    private void checkPrivacyAndSetupVisibility(Professional p) {
        View layoutTabs = findViewById(R.id.layout_tabs_categories);
        View gridWorks = findViewById(R.id.grid_works);
        View tvPrivateNotice = findViewById(R.id.tv_private_notice);

        if (layoutTabs != null && gridWorks != null && tvPrivateNotice != null) {
            boolean hideWorks = p.isPrivate() && p.getFollowStatus() != 2;
            if (hideWorks) {
                layoutTabs.setVisibility(View.GONE);
                gridWorks.setVisibility(View.GONE);
                tvPrivateNotice.setVisibility(View.VISIBLE);
            } else {
                layoutTabs.setVisibility(View.VISIBLE);
                gridWorks.setVisibility(View.VISIBLE);
                tvPrivateNotice.setVisibility(View.GONE);
            }
        }
    }

    private String getOriginalEmail(Professional p) {
        String n = p.getName().toLowerCase().trim();
        if (n.equals("cheziyan")) {
            return "dhanacheziyan@gmail.com";
        }
        return n.replace(" ", "") + "@gmail.com";
    }
}
