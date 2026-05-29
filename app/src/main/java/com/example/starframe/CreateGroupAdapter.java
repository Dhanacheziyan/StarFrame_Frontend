package com.example.starframe;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;

public class CreateGroupAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_FRIEND = 1;

    private List<Friend> friends;
    private Context context;
    private EditText etGroupName;

    public CreateGroupAdapter(Context context, List<Friend> friends) {
        this.context = context;
        this.friends = friends;
    }

    @Override
    public int getItemViewType(int position) {
        return position == 0 ? TYPE_HEADER : TYPE_FRIEND;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == TYPE_HEADER) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_create_group_header, parent, false);
            return new HeaderViewHolder(view);
        } else {
            View view = LayoutInflater.from(context).inflate(R.layout.item_friend, parent, false);
            return new FriendViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        if (holder instanceof HeaderViewHolder) {
            HeaderViewHolder h = (HeaderViewHolder) holder;
            this.etGroupName = h.etGroupName;
        } else {
            FriendViewHolder h = (FriendViewHolder) holder;
            Friend friend = friends.get(position - 1); // -1 because of header

            h.tvName.setText(friend.getName());
            h.tvRole.setText(friend.getRole());
            
            if (friend.getImageResId() != 0) {
                h.ivProfile.setImageResource(friend.getImageResId());
            }

            if (h.tvRole != null) {
                String roleLower = friend.getRole().toLowerCase();
                int bgColor, textColor;
                if (roleLower.contains("director")) {
                    bgColor = Color.parseColor("#EFF6FF"); // Light Blue
                    textColor = Color.parseColor("#1D4ED8"); // Blue
                } else if (roleLower.contains("cinematographer") || roleLower.contains("dop")) {
                    bgColor = Color.parseColor("#FAF5FF"); // Light Purple
                    textColor = Color.parseColor("#7E22CE"); // Purple
                } else if (roleLower.contains("actor")) {
                    bgColor = Color.parseColor("#FFF7ED"); // Light Orange
                    textColor = Color.parseColor("#C2410C"); // Orange
                } else if (roleLower.contains("screenwriter") || roleLower.contains("writer")) {
                    bgColor = Color.parseColor("#ECFDF5"); // Light Emerald
                    textColor = Color.parseColor("#047857"); // Emerald
                } else if (roleLower.contains("editor")) {
                    bgColor = Color.parseColor("#FFF1F2"); // Light Rose
                    textColor = Color.parseColor("#BE123C"); // Rose
                } else if (roleLower.contains("music")) {
                    bgColor = Color.parseColor("#F0FDFA"); // Light Cyan
                    textColor = Color.parseColor("#0F766E"); // Cyan
                } else {
                    bgColor = Color.parseColor("#F1F5F9"); // Light Slate
                    textColor = Color.parseColor("#475569"); // Slate
                }
                h.tvRole.setBackgroundResource(R.drawable.bg_role_tag);
                h.tvRole.setBackgroundTintList(ColorStateList.valueOf(bgColor));
                h.tvRole.setTextColor(textColor);
            }

            h.btnWhatsapp.setVisibility(View.GONE); // Hide WhatsApp in selection mode

            // Explicitly hide online indicator and status in group creation selection mode
            if (h.viewOnlineIndicator != null) {
                h.viewOnlineIndicator.setVisibility(View.GONE);
            }
            if (h.tvStatus != null) {
                h.tvStatus.setVisibility(View.GONE);
            }

            if (friend.isSelected()) {
                h.rootLayout.setBackgroundResource(R.drawable.bg_friend_card_selected);
                h.ivSelectionBadge.setVisibility(View.VISIBLE);
                h.itemView.setScaleX(0.97f);
                h.itemView.setScaleY(0.97f);
            } else {
                h.rootLayout.setBackgroundResource(R.drawable.bg_friend_card);
                h.ivSelectionBadge.setVisibility(View.GONE);
                h.itemView.setScaleX(1.0f);
                h.itemView.setScaleY(1.0f);
            }

            h.itemView.setOnClickListener(v -> {
                friend.setSelected(!friend.isSelected());
                notifyItemChanged(position);
            });
        }
    }

    @Override
    public int getItemCount() {
        return friends.size() + 1; // +1 for header
    }

    public String getGroupName() {
        return etGroupName != null ? etGroupName.getText().toString().trim() : "";
    }

    static class HeaderViewHolder extends RecyclerView.ViewHolder {
        EditText etGroupName;

        public HeaderViewHolder(@NonNull View itemView) {
            super(itemView);
            etGroupName = itemView.findViewById(R.id.etGroupName);
        }
    }

    static class FriendViewHolder extends RecyclerView.ViewHolder {
        View rootLayout;
        ShapeableImageView ivProfile;
        android.widget.ImageView ivSelectionBadge;
        android.view.View viewOnlineIndicator;
        TextView tvName, tvRole, tvStatus;
        ImageButton btnWhatsapp;

        public FriendViewHolder(@NonNull View itemView) {
            super(itemView);
            rootLayout = itemView.findViewById(R.id.root_layout);
            ivProfile = itemView.findViewById(R.id.ivFriendProfile);
            ivSelectionBadge = itemView.findViewById(R.id.ivSelectionBadge);
            viewOnlineIndicator = itemView.findViewById(R.id.viewOnlineIndicator);
            tvName = itemView.findViewById(R.id.tvFriendName);
            tvRole = itemView.findViewById(R.id.tvFriendRole);
            tvStatus = itemView.findViewById(R.id.tvFriendStatus);
            btnWhatsapp = itemView.findViewById(R.id.btnWhatsappFriend);
        }
    }
}
