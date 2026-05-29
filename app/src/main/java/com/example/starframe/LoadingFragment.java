package com.example.starframe;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class LoadingFragment extends Fragment {

    private int progress = 0;
    private Handler handler = new Handler();
    private TextView percentageText;
    private ImageView aiOrb;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cinematic_loading, container, false);
        percentageText = view.findViewById(R.id.loadingPercentage);
        aiOrb = view.findViewById(R.id.aiOrb);

        startPulseAnimation();
        simulateLoading();
        
        return view;
    }

    private void startPulseAnimation() {
        ScaleAnimation pulse = new ScaleAnimation(0.9f, 1.1f, 0.9f, 1.1f, 
                Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f);
        pulse.setDuration(1000);
        pulse.setRepeatMode(Animation.REVERSE);
        pulse.setRepeatCount(Animation.INFINITE);
        aiOrb.startAnimation(pulse);
    }

    private void simulateLoading() {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (progress <= 100) {
                    percentageText.setText(progress + "%");
                    progress += 1;
                    handler.postDelayed(this, 65);
                } else {
                    if (getActivity() instanceof CinematicOnboardingActivity) {
                        CinematicOnboardingActivity activity = (CinematicOnboardingActivity) getActivity();
                        // Check if we are actually on the loading screen (index 2)
                        if (activity.getViewPager().getCurrentItem() == 2) {
                            activity.nextStep();
                        } else {
                            // If we finished loading but aren't visible yet, wait and try again
                            handler.postDelayed(this, 200);
                        }
                    }
                }
            }
        }, 100);
    }
}
