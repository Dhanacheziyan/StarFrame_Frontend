package com.example.starframe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class SkillFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cinematic_skill, container, false);
        
        LinearLayout layout = view.findViewById(R.id.skillLevelsLayout);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View card = layout.getChildAt(i);
            card.setOnClickListener(v -> {
                // Deselect all
                for (int j = 0; j < layout.getChildCount(); j++) {
                    layout.getChildAt(j).setBackgroundResource(R.drawable.bg_glass_card);
                }
                // Select clicked
                v.setBackgroundResource(R.drawable.bg_glass_card_selected);
            });
        }

        view.findViewById(R.id.btnNext).setOnClickListener(v -> {
            if (getActivity() instanceof CinematicOnboardingActivity) {
                ((CinematicOnboardingActivity) getActivity()).nextStep();
            }
        });
        
        return view;
    }
}
