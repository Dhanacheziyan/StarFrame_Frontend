package com.example.starframe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class InterestFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cinematic_interests, container, false);
        
        GridLayout grid = view.findViewById(R.id.interestsGrid);
        String[] interests = {"Acting", "Direction", "Editing", "VFX", "Music", "Cinematography"};
        int[] icons = {R.drawable.ic_star, R.drawable.ic_direction, R.drawable.ic_editing, R.drawable.ic_camera, R.drawable.ic_play, R.drawable.ic_cinematography};

        for (int i = 0; i < interests.length; i++) {
            View card = inflater.inflate(R.layout.item_interest_card, grid, false);
            ((TextView) card.findViewById(R.id.interestName)).setText(interests[i]);
            ((ImageView) card.findViewById(R.id.interestIcon)).setImageResource(icons[i]);
            
            card.setOnClickListener(v -> {
                v.setSelected(!v.isSelected());
                if (v.isSelected()) {
                    v.setBackgroundResource(R.drawable.bg_glass_card_selected);
                } else {
                    v.setBackgroundResource(R.drawable.bg_glass_card);
                }
            });
            
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            card.setLayoutParams(params);
            
            grid.addView(card);
        }

        view.findViewById(R.id.btnNext).setOnClickListener(v -> {
            if (getActivity() instanceof CinematicOnboardingActivity) {
                ((CinematicOnboardingActivity) getActivity()).nextStep();
            }
        });
        
        return view;
    }
}
