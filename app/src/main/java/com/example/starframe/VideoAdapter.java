package com.example.starframe;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private List<VideoLesson> videoList;
    private String category;
    private OnVideoClickListener listener;

    public interface OnVideoClickListener {
        void onVideoClick(VideoLesson video);
    }

    public VideoAdapter(List<VideoLesson> videoList, String category, OnVideoClickListener listener) {
        this.videoList = videoList;
        this.category = category;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_video_lesson, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        VideoLesson video = videoList.get(position);
        holder.tvTitle.setText(video.getTitle());

        // Dynamically assign a premium background image based on category and position
        int imageResId = R.drawable.learning; // Default
        int cycle = position % 5;
        if ("Direction".equals(category)) {
            int[] directionBgs = {R.drawable.img_art, R.drawable.the_stage_is_yours, R.drawable.cinema_banner_1, R.drawable.learning, R.drawable.mytalent};
            imageResId = directionBgs[cycle];
        } else if ("Script Writing".equals(category)) {
            int[] scriptBgs = {R.drawable.img_script, R.drawable.cinema_banner_2, R.drawable.learning, R.drawable.mytalent, R.drawable.img_cast};
            imageResId = scriptBgs[cycle];
        } else if ("Cinematography".equals(category)) {
            int[] cineBgs = {R.drawable.img_dop, R.drawable.cinema_banner_3, R.drawable.cinema_banner_1, R.drawable.learning, R.drawable.professional};
            imageResId = cineBgs[cycle];
        } else if ("Editing".equals(category)) {
            int[] editBgs = {R.drawable.img_sound, R.drawable.cinema_banner_3, R.drawable.learning, R.drawable.mytalent, R.drawable.professional};
            imageResId = editBgs[cycle];
        }

        if (holder.ivLessonBg != null) {
            holder.ivLessonBg.setImageResource(imageResId);
        }

        holder.itemView.setOnClickListener(v -> listener.onVideoClick(video));
    }

    @Override
    public int getItemCount() {
        return videoList.size();
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {
        com.google.android.material.card.MaterialCardView cardViewRoot;
        TextView tvTitle;
        ImageView ivLessonBg;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            cardViewRoot = itemView.findViewById(R.id.card_view_root);
            tvTitle = itemView.findViewById(R.id.tvVideoTitle);
            ivLessonBg = itemView.findViewById(R.id.ivLessonBg);
        }
    }
}
