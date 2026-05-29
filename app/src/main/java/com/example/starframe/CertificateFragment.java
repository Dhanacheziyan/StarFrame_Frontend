package com.example.starframe;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class CertificateFragment extends Fragment {

    private String category;
    private SessionManager sessionManager;
    private List<VideoLesson> lessons = new ArrayList<>();

    public static CertificateFragment newInstance(String category) {
        CertificateFragment fragment = new CertificateFragment();
        Bundle args = new Bundle();
        args.putString("category", category);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            category = getArguments().getString("category");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_certificate, container, false);
        
        sessionManager = new SessionManager(getContext());
        loadLessons();

        TextView tvStatusTitle = view.findViewById(R.id.tvStatusTitle);
        TextView tvRequirementTitle = view.findViewById(R.id.tvRequirementTitle);
        TextView tvProgressPercent = view.findViewById(R.id.tvProgressPercent);
        ProgressBar progressBar = view.findViewById(R.id.certificateProgress);
        View lockOverlay = view.findViewById(R.id.lockOverlay);
        MaterialCardView lockIconContainer = view.findViewById(R.id.lockIconContainer);
        MaterialButton btnDownload = view.findViewById(R.id.btnDownload);

        int total = lessons.size();
        int completed = sessionManager.getCompletedLessonsCount(category, lessons);
        int percent = (total > 0) ? (completed * 100 / total) : 0;

        tvProgressPercent.setText(percent + "% completed");
        progressBar.setProgress(percent);

        boolean isUnlocked;
        if ("Direction".equals(category)) {
            isUnlocked = (completed == total && total > 0);
            if (tvRequirementTitle != null) {
                tvRequirementTitle.setText("Complete all 10 lesson quizzes");
            }
        } else {
            isUnlocked = (percent >= 85);
            if (tvRequirementTitle != null) {
                tvRequirementTitle.setText("Complete at least 85% of the lessons");
            }
        }

        if (isUnlocked) {
            tvStatusTitle.setText("Congratulations!");
            tvStatusTitle.setTextColor(getResources().getColor(R.color.starframe_blue));
            lockOverlay.setVisibility(View.GONE);
            lockIconContainer.setVisibility(View.GONE);
            btnDownload.setVisibility(View.VISIBLE);
        } else {
            tvStatusTitle.setText("Your badge is locked!");
            lockOverlay.setVisibility(View.VISIBLE);
            lockIconContainer.setVisibility(View.VISIBLE);
            btnDownload.setVisibility(View.GONE);
        }

        btnDownload.setOnClickListener(v -> {
            String userName = sessionManager.getUserName();
            CertificateGenerator.downloadCertificate(getContext(), userName, category);
        });

        return view;
    }

    private void loadLessons() {
        switch (category) {
            case "Direction":
                for (int i = 101; i <= 110; i++) lessons.add(new VideoLesson(i, "", "", "", "", "", null));
                break;
            case "Script Writing":
                for (int i = 201; i <= 210; i++) lessons.add(new VideoLesson(i, "", "", "", "", "", null));
                break;
            case "Editing":
                for (int i = 301; i <= 310; i++) lessons.add(new VideoLesson(i, "", "", "", "", "", null));
                break;
            default:
                for (int i = 1; i <= 10; i++) lessons.add(new VideoLesson(i, "", "", "", "", "", null));
                break;
        }
    }
}
