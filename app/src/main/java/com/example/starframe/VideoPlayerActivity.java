package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class VideoPlayerActivity extends AppCompatActivity {

    private VideoLesson lesson;
    private WebView webView;
    private MaterialButton btnEnglish, btnTamil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_player);

        lesson = getIntent().getParcelableExtra("video_lesson");

        webView = findViewById(R.id.webView);
        TextView tvTitle = findViewById(R.id.tvVideoTitle);
        TextView tvDescription = findViewById(R.id.tvDescription);
        ImageButton btnBack = findViewById(R.id.btn_back);
        Button btnStartQuiz = findViewById(R.id.btnStartQuiz);
        btnEnglish = findViewById(R.id.btnEnglish);
        btnTamil = findViewById(R.id.btnTamil);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        if (lesson != null) {
            tvTitle.setText(lesson.getTitle());
            if (lesson.getDescription() != null && !lesson.getDescription().isEmpty()) {
                tvDescription.setText(lesson.getDescription());
            }

            // Save progress: Category, Title, ID, and a mock progress (e.g., 45%)
            String category = getIntent().getStringExtra("category");
            LearningProgressManager.saveProgress(this, category, lesson.getTitle(), lesson.getId(), 45);

            setupWebView();
            // Start with English by default
            selectLanguage("english");

            btnEnglish.setOnClickListener(v -> selectLanguage("english"));
            
            if (lesson.getTamilVideoId() != null && !lesson.getTamilVideoId().isEmpty()) {
                btnTamil.setVisibility(View.VISIBLE);
                btnTamil.setOnClickListener(v -> selectLanguage("tamil"));
            } else {
                btnTamil.setVisibility(View.GONE);
            }
        }

        btnStartQuiz.setOnClickListener(v -> {
            startQuiz();
        });
    }

    private void selectLanguage(String lang) {
        String videoId = lang.equals("english") ? lesson.getVideoId() : lesson.getTamilVideoId();
        highlightButton(btnEnglish, lang.equals("english"));
        highlightButton(btnTamil, lang.equals("tamil"));
        
        // Reset preview state for the new language
        showVideoPreview(videoId);
    }

    private void showVideoPreview(String videoId) {
        if (videoId == null || videoId.isEmpty()) return;



        ImageView ivThumbnail = findViewById(R.id.ivThumbnail);
        View vOverlay = findViewById(R.id.vThumbnailOverlay);
        ImageView btnPlay = findViewById(R.id.btnPlayVideo);

        ivThumbnail.setVisibility(View.VISIBLE);
        vOverlay.setVisibility(View.VISIBLE);
        btnPlay.setVisibility(View.VISIBLE);
        webView.setVisibility(View.INVISIBLE); // Keep invisible until play is clicked

        // Load Thumbnail in background
        new Thread(() -> {
            try {
                java.net.URL url = new java.net.URL("https://img.youtube.com/vi/" + videoId + "/hqdefault.jpg");
                android.graphics.Bitmap bmp = android.graphics.BitmapFactory.decodeStream(url.openConnection().getInputStream());
                runOnUiThread(() -> ivThumbnail.setImageBitmap(bmp));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        btnPlay.setOnClickListener(v -> {
            ivThumbnail.setVisibility(View.GONE);
            vOverlay.setVisibility(View.GONE);
            btnPlay.setVisibility(View.GONE);
            webView.setVisibility(View.VISIBLE);
            loadYoutubeVideo(videoId);
        });
    }

    private void highlightButton(MaterialButton button, boolean active) {
        if (active) {
            button.setBackgroundResource(R.drawable.active_lang_gradient);
            button.setBackgroundTintList(null); // Important for custom background on MaterialButton
            button.setTextColor(androidx.core.content.ContextCompat.getColor(this, android.R.color.white));
            button.setStrokeWidth(0);
        } else {
            button.setBackgroundResource(0);
            button.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.TRANSPARENT));
            button.setBackgroundColor(androidx.core.content.ContextCompat.getColor(this, android.R.color.transparent));
            button.setTextColor(androidx.core.content.ContextCompat.getColor(this, R.color.charcoal_dark));
            button.setStrokeColorResource(R.color.starframe_blue);
            button.setStrokeWidth(2);
        }
    }

    private void setupWebView() {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);

        webView.setWebChromeClient(new WebChromeClient());
    }

    private void loadYoutubeVideo(String videoId) {
        if (videoId == null || videoId.isEmpty()) return;

        // Use the most stable embed URL with autoplay and no modest branding
        String embedUrl = "https://www.youtube.com/embed/" + videoId + 
            "?autoplay=1&rel=0&modestbranding=1&fs=1&controls=1&autohide=1&iv_load_policy=3&enablejsapi=1&playsinline=1";
        
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        
        // Use a standard mobile User Agent for stable embed
        webSettings.setUserAgentString("Mozilla/5.0 (Linux; Android 10; K) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Mobile Safari/537.36");

        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                // Aggressively hide everything EXCEPT the video player itself
                view.loadUrl("javascript:(function() { " +
                        "var style = document.createElement('style');" +
                        "style.innerHTML = 'body { background: #000 !important; } " +
                        ".ytp-chrome-top, .ytp-title-link, .ytp-pause-overlay, #header, .mobile-topbar-header, " +
                        ".ytp-show-cards-title, .ytp-cards-button, .ytp-ce-element, .ytp-gradient-top { display: none !important; }';" +
                        "document.head.appendChild(style);" +
                        "})()");
            }
        });

        webView.setWebChromeClient(new WebChromeClient() {
            private View mCustomView;
            private CustomViewCallback mCustomViewCallback;

            @Override
            public void onShowCustomView(View view, CustomViewCallback callback) {
                if (mCustomView != null) {
                    onHideCustomView();
                    return;
                }
                mCustomView = view;
                mCustomViewCallback = callback;

                findViewById(R.id.main_player_root).setVisibility(View.GONE);

                getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
                    View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
                    View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
                    View.SYSTEM_UI_FLAG_FULLSCREEN |
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                );

                setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE);

                android.view.ViewGroup decor = (android.view.ViewGroup) getWindow().getDecorView();
                decor.addView(mCustomView, new android.view.ViewGroup.LayoutParams(
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT, 
                    android.view.ViewGroup.LayoutParams.MATCH_PARENT));
            }

            @Override
            public void onHideCustomView() {
                if (mCustomView == null) return;

                android.view.ViewGroup decor = (android.view.ViewGroup) getWindow().getDecorView();
                decor.removeView(mCustomView);
                mCustomView = null;
                mCustomViewCallback.onCustomViewHidden();

                findViewById(R.id.main_player_root).setVisibility(View.VISIBLE);

                setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
            }
        });

        webView.loadUrl(embedUrl);
    }

    @Override
    public void onBackPressed() {
        // If webView is in full screen, exit full screen instead of finishing activity
        if (webView.getWebChromeClient() != null) {
            // We need a way to trigger onHideCustomView, usually it's handled by the client
            // but we can manually trigger if needed. For now, normal finish is fine unless in custom view.
        }
        super.onBackPressed();
    }

    private void startQuiz() {
        Intent intent = new Intent(VideoPlayerActivity.this, QuizActivity.class);
        intent.putExtra("video_lesson", lesson);
        intent.putExtra("category", getIntent().getStringExtra("category"));
        startActivity(intent);
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
        webView.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        webView.onResume();
    }

    @Override
    public void onConfigurationChanged(android.content.res.Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        // Do nothing here, manifest configChanges handles it
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        webView.destroy();
    }
}
