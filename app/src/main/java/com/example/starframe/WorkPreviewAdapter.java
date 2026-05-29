package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class WorkPreviewAdapter extends RecyclerView.Adapter<WorkPreviewAdapter.ViewHolder> {

    private List<Project> projects;

    public WorkPreviewAdapter(List<Project> projects) {
        this.projects = projects;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_work_preview, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Project p = projects.get(position);
        holder.tvTitle.setText(p.getTitle());
        holder.tvDescription.setText(p.getDescription());
        holder.tvCredits.setText(p.getCredits());
        holder.ivContent.setImageResource(p.getMediaResId());

        // --- Smart Play/Pause Toggling ---
        holder.itemView.setOnClickListener(v -> {
            // Check if play indicator is currently hidden (meaning it's 'playing')
            boolean wasPlaying = holder.ivPause_indicator.getAlpha() == 0;
            
            // Selection of icon based on action
            ImageView targetIcon = wasPlaying ? holder.ivPause_indicator : holder.ivPlay_indicator;
            
            // Reset both first
            holder.ivPlay_indicator.setAlpha(0f);
            holder.ivPause_indicator.setAlpha(0f);

            // Pop animation (Instagram style)
            targetIcon.setScaleX(0.5f);
            targetIcon.setScaleY(0.5f);
            targetIcon.animate()
                    .alpha(1f)
                    .scaleX(1.2f)
                    .scaleY(1.2f)
                    .setDuration(200)
                    .withEndAction(() -> {
                        targetIcon.animate()
                                .alpha(0f)
                                .scaleX(1.5f)
                                .scaleY(1.5f)
                                .setDuration(300)
                                .start();
                    }).start();

            String status = wasPlaying ? "Paused" : "Playing...";
            android.widget.Toast.makeText(v.getContext(), status, android.widget.Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return projects.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivContent, ivPlay_indicator, ivPause_indicator;
        TextView tvTitle, tvDescription, tvCredits;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivContent = itemView.findViewById(R.id.iv_reel_content);
            ivPlay_indicator = itemView.findViewById(R.id.iv_play_indicator);
            ivPause_indicator = itemView.findViewById(R.id.iv_pause_indicator);
            tvTitle = itemView.findViewById(R.id.tv_reel_title);
            tvDescription = itemView.findViewById(R.id.tv_reel_description);
            tvCredits = itemView.findViewById(R.id.tv_reel_credits);
        }
    }
}
