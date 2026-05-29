package com.example.starframe;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;

public class FriendsAdapter extends RecyclerView.Adapter<FriendsAdapter.FriendViewHolder> {

    private List<Friend> friends;
    private Context context;
    private boolean isSelectionMode = false;
    private boolean isChatMode = false;

    public FriendsAdapter(Context context, List<Friend> friends) {
        this.context = context;
        this.friends = friends;
    }

    public void setChatMode(boolean chatMode) {
        this.isChatMode = chatMode;
        notifyDataSetChanged();
    }

    public void setSelectionMode(boolean selectionMode) {
        isSelectionMode = selectionMode;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public FriendViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_friend, parent, false);
        return new FriendViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull FriendViewHolder holder, int position) {
        Friend friend = friends.get(position);
        holder.tvName.setText(friend.getName());
        holder.tvRole.setText(friend.getRole());
        
        if (friend.getImageResId() != 0) {
            holder.ivProfile.setImageResource(friend.getImageResId());
        }

        // 1. Online indicator status dot visibility
        if (holder.viewOnlineIndicator != null) {
            if (isSelectionMode) {
                holder.viewOnlineIndicator.setVisibility(View.GONE);
            } else {
                holder.viewOnlineIndicator.setVisibility(friend.isOnline() ? View.VISIBLE : View.GONE);
            }
        }

        // 2. Status text / Last seen binding
        if (holder.tvStatus != null) {
            if (isSelectionMode) {
                holder.tvStatus.setVisibility(View.GONE);
            } else {
                if (friend.isOnline()) {
                    holder.tvStatus.setVisibility(View.VISIBLE);
                    holder.tvStatus.setText("• Active now");
                    holder.tvStatus.setTextColor(Color.parseColor("#16A34A")); // Modern Green
                } else if (friend.getLastSeenTime() != null && !friend.getLastSeenTime().isEmpty()) {
                    holder.tvStatus.setVisibility(View.VISIBLE);
                    holder.tvStatus.setText("• " + friend.getLastSeenTime());
                    holder.tvStatus.setTextColor(Color.parseColor("#64748B")); // Slate Subtext
                } else {
                    holder.tvStatus.setVisibility(View.GONE);
                }
            }
        }

        // 3. Dynamic role badge color styling
        if (holder.tvRole != null) {
            String roleLower = friend.getRole().toLowerCase();
            int bgColor, textColor;
            if (roleLower.contains("director")) {
                bgColor = Color.parseColor("#EFF6FF"); // Light Blue
                textColor = Color.parseColor("#1D4ED8"); // Blue
            } else if (roleLower.contains("cinematographer") || roleLower.contains("dop")) {
                bgColor = Color.parseColor("#FAF5FF"); // Light Purple
                textColor = Color.parseColor("#7E22CE"); // Purple
            } else if (roleLower.contains("actor")) {
                bgColor = Color.parseColor("#FFF7ED"); // Light Orange/Gold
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
            holder.tvRole.setBackgroundResource(R.drawable.bg_role_tag);
            holder.tvRole.setBackgroundTintList(ColorStateList.valueOf(bgColor));
            holder.tvRole.setTextColor(textColor);
        }

        if (isSelectionMode) {
            holder.btnWhatsapp.setVisibility(View.GONE);
            if (friend.isSelected()) {
                holder.rootLayout.setBackgroundResource(R.drawable.bg_friend_card_selected);
                holder.ivSelectionBadge.setVisibility(View.VISIBLE);
                holder.itemView.setScaleX(0.97f);
                holder.itemView.setScaleY(0.97f);
            } else {
                holder.rootLayout.setBackgroundResource(R.drawable.bg_friend_card);
                holder.ivSelectionBadge.setVisibility(View.GONE);
                holder.itemView.setScaleX(1.0f);
                holder.itemView.setScaleY(1.0f);
            }

            holder.itemView.setOnClickListener(v -> toggleSelection(friend, position));
        } else if (isChatMode) {
            if (friend.isMutual()) {
                holder.btnWhatsapp.setVisibility(View.VISIBLE);
                holder.btnWhatsapp.setImageResource(R.drawable.ic_chat);
                holder.btnWhatsapp.setBackgroundResource(R.drawable.bg_circle_blue);
                holder.btnWhatsapp.setColorFilter(Color.parseColor("#2563EB"));
                holder.btnWhatsapp.setAlpha(1.0f);
                holder.ivSelectionBadge.setVisibility(View.GONE);
                holder.rootLayout.setBackgroundResource(R.drawable.bg_friend_card);

                View.OnClickListener chatClick = v -> {
                    Intent intent = new Intent(context, ChatActivity.class);
                    intent.putExtra("friend_name", friend.getName());
                    intent.putExtra("friend_role", friend.getRole());
                    intent.putExtra("friend_image", friend.getImageResId());
                    intent.putExtra("friend_online", friend.isOnline());
                    intent.putExtra("friend_last_seen", friend.getLastSeenTime());
                    context.startActivity(intent);
                };

                holder.btnWhatsapp.setOnClickListener(chatClick);
                holder.itemView.setOnClickListener(chatClick);
            } else {
                holder.btnWhatsapp.setVisibility(View.GONE);
                holder.ivSelectionBadge.setVisibility(View.GONE);
                holder.rootLayout.setBackgroundResource(R.drawable.bg_friend_card);
                holder.itemView.setOnClickListener(null);
            }
        } else {
            holder.btnWhatsapp.setVisibility(View.VISIBLE);
            holder.btnWhatsapp.setImageResource(R.drawable.ic_whatsapp);
            holder.btnWhatsapp.setBackgroundResource(R.drawable.bg_circle_green);
            holder.btnWhatsapp.setColorFilter(Color.parseColor("#16A34A"));
            holder.btnWhatsapp.setAlpha(1.0f);
            holder.ivSelectionBadge.setVisibility(View.GONE);
            holder.rootLayout.setBackgroundResource(R.drawable.bg_friend_card);
            
            holder.btnWhatsapp.setOnClickListener(v -> {
                String url = "https://api.whatsapp.com/send?phone=" + friend.getPhoneNumber().replaceAll("[^0-9]", "");
                try {
                    Intent i = new Intent(Intent.ACTION_VIEW);
                    i.setData(Uri.parse(url));
                    context.startActivity(i);
                } catch (Exception e) {
                    Toast.makeText(context, "WhatsApp not installed", Toast.LENGTH_SHORT).show();
                }
            });
            holder.itemView.setOnClickListener(null);
        }
    }

    private void toggleSelection(Friend friend, int position) {
        friend.setSelected(!friend.isSelected());
        notifyItemChanged(position);
    }

    @Override
    public int getItemCount() {
        return friends.size();
    }

    static class FriendViewHolder extends RecyclerView.ViewHolder {
        android.view.View rootLayout;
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
