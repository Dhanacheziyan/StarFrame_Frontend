package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;

public class FollowRequestAdapter extends RecyclerView.Adapter<FollowRequestAdapter.ViewHolder> {

    private List<FollowRequest> requests;

    public FollowRequestAdapter(List<FollowRequest> requests) {
        this.requests = requests;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_follow_request, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        FollowRequest request = requests.get(position);
        holder.tvName.setText(request.getName());
        holder.ivProfile.setImageResource(request.getImageRes() != 0 ? request.getImageRes() : R.drawable.ic_person);

        holder.btnAccept.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                // Sync status with SharedPreferences: Following (2), increment followers count
                android.content.SharedPreferences prefs = v.getContext().getSharedPreferences("StarFramePrefs", android.content.Context.MODE_PRIVATE);
                int currentFollowers = prefs.getInt("followers_count_" + request.getName(), 2450);
                
                prefs.edit()
                     .putInt("follow_status_" + request.getName(), 2)
                     .putInt("followers_count_" + request.getName(), currentFollowers + 1)
                     .apply();

                Toast.makeText(v.getContext(), "Accepted request from " + request.getName() + ". Added to followers!", Toast.LENGTH_SHORT).show();
                
                requests.remove(currentPos);
                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, requests.size());
            }
        });

        holder.btnCancel.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                Toast.makeText(v.getContext(), "Cancelled request from " + request.getName(), Toast.LENGTH_SHORT).show();
                requests.remove(currentPos);
                notifyItemRemoved(currentPos);
                notifyItemRangeChanged(currentPos, requests.size());
            }
        });

        holder.itemView.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                FollowRequest req = requests.get(currentPos);
                
                // Read followers count / status from preferences
                android.content.SharedPreferences prefs = v.getContext().getSharedPreferences("StarFramePrefs", android.content.Context.MODE_PRIVATE);
                int status = prefs.getInt("follow_status_" + req.getName(), 1); // 1: Requested
                int count = prefs.getInt("followers_count_" + req.getName(), 2450);

                Professional p = new Professional(
                        req.getName(),
                        "Director", // Default role
                        4.8f,
                        42,
                        req.getImageRes(),
                        true,
                        true,
                        false,
                        6,
                        count
                );
                p.setFollowStatus(status);

                android.content.Intent intent = new android.content.Intent(v.getContext(), ProfessionalProfileActivity.class);
                intent.putExtra("professional", p);
                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return requests.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ShapeableImageView ivProfile;
        TextView tvName;
        AppCompatButton btnAccept;
        ImageView btnCancel;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            ivProfile = itemView.findViewById(R.id.iv_request_profile);
            tvName = itemView.findViewById(R.id.tv_request_name);
            btnAccept = itemView.findViewById(R.id.btn_accept_request);
            btnCancel = itemView.findViewById(R.id.btn_cancel_request);
        }
    }
}
