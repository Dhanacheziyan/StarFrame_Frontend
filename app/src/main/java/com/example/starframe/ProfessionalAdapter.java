package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProfessionalAdapter extends RecyclerView.Adapter<ProfessionalAdapter.ViewHolder> {

    private List<Professional> professionals;
    private boolean isHorizontal;

    public ProfessionalAdapter(List<Professional> professionals, boolean isHorizontal) {
        this.professionals = professionals;
        this.isHorizontal = isHorizontal;
    }

    public void setProfessionals(List<Professional> newList) {
        this.professionals = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isHorizontal ? R.layout.item_professional_horizontal : R.layout.item_professional_vertical;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Professional p = professionals.get(position);
        holder.tvName.setText(p.getName());
        holder.tvRole.setText(p.getRole());
        
        if (holder.ivVerified != null) {
            holder.ivVerified.setVisibility(p.isVerified() ? View.VISIBLE : View.GONE);
        }

        if (p.getImageResId() != 0) {
            holder.ivProfile.setImageResource(p.getImageResId());
        } else {
            holder.ivProfile.setImageResource(R.drawable.ic_person);
        }

        // --- Follow Button Logic ---
        if (holder.btnAction != null) {
            // Sync follow status and count from SharedPreferences
            android.content.SharedPreferences prefs = holder.itemView.getContext().getSharedPreferences("StarFramePrefs", android.content.Context.MODE_PRIVATE);
            int savedStatus = prefs.getInt("follow_status_" + p.getName(), p.getFollowStatus());
            int savedCount = prefs.getInt("followers_count_" + p.getName(), p.getFollowersCount());
            p.setFollowStatus(savedStatus);
            p.setFollowersCount(savedCount);

            updateFollowButton(holder, p);

            holder.btnAction.setOnClickListener(v -> {
                if (p.getFollowStatus() == 0) { // If Not Following
                    if (p.isPrivate()) {
                        p.setFollowStatus(1); // Set to Requested
                        android.widget.Toast.makeText(v.getContext(), "Request sent to " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
                    } else {
                        p.setFollowStatus(2); // Set to Following instantly for Public
                        p.setFollowersCount(p.getFollowersCount() + 1);
                        android.widget.Toast.makeText(v.getContext(), "Following " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
                    }
                    // Save to SharedPreferences
                    prefs.edit()
                         .putInt("follow_status_" + p.getName(), p.getFollowStatus())
                         .putInt("followers_count_" + p.getName(), p.getFollowersCount())
                         .apply();
                    updateFollowButton(holder, p);
                } else {
                    if (p.getFollowStatus() == 2) {
                        p.setFollowersCount(Math.max(0, p.getFollowersCount() - 1));
                    }
                    p.setFollowStatus(0);
                    // Save to SharedPreferences
                    prefs.edit()
                         .putInt("follow_status_" + p.getName(), p.getFollowStatus())
                         .putInt("followers_count_" + p.getName(), p.getFollowersCount())
                         .apply();
                    updateFollowButton(holder, p);
                    android.widget.Toast.makeText(v.getContext(), "Request cancelled/Unfollowed " + p.getName(), android.widget.Toast.LENGTH_SHORT).show();
                }
            });
        }
        
        // Item click logic for "Works" access
        holder.itemView.setOnClickListener(v -> {
            // OPEN PORTFOLIO
            android.content.Intent intent = new android.content.Intent(v.getContext(), ProfessionalProfileActivity.class);
            intent.putExtra("professional", p);
            v.getContext().startActivity(intent);
        });
    }

    private void updateFollowButton(ViewHolder holder, Professional p) {
        if (holder.btnAction == null) return;

        switch (p.getFollowStatus()) {
            case 0: // None
                holder.btnAction.setText("Follow");
                holder.btnAction.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF3B82F6)); // Blue
                holder.btnAction.setTextColor(android.graphics.Color.WHITE);
                break;
            case 1: // Requested
                holder.btnAction.setText("Requested");
                holder.btnAction.setBackgroundTintList(android.content.res.ColorStateList.valueOf(0xFF94A3B8)); // Slate/Gray
                holder.btnAction.setTextColor(android.graphics.Color.WHITE);
                break;
            case 2: // Following
                holder.btnAction.setText("Following");
                holder.btnAction.setBackgroundTintList(android.content.res.ColorStateList.valueOf(android.graphics.Color.TRANSPARENT));
                holder.btnAction.setStrokeColor(android.content.res.ColorStateList.valueOf(0xFF10B981)); // Green Border
                holder.btnAction.setStrokeWidth(2);
                holder.btnAction.setTextColor(0xFF10B981);
                break;
        }
    }

    @Override
    public int getItemCount() {
        return professionals.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView ivProfile, ivVerified;
        TextView tvName, tvRole;
        com.google.android.material.button.MaterialButton btnAction;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProfile = itemView.findViewById(R.id.iv_profile);
            ivVerified = itemView.findViewById(R.id.iv_verified);
            tvName = itemView.findViewById(R.id.tv_name);
            tvRole = itemView.findViewById(R.id.tv_role);
            btnAction = itemView.findViewById(R.id.btn_action);
        }
    }
}
