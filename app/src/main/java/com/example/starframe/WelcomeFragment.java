package com.example.starframe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class WelcomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cinematic_welcome, container, false);
        
        view.findViewById(R.id.btnNext).setOnClickListener(v -> {
            if (getActivity() instanceof CinematicOnboardingActivity) {
                ((CinematicOnboardingActivity) getActivity()).nextStep();
            }
        });
        
        return view;
    }
}
