package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.BannerViewHolder> {

    private final List<HomeBanner> banners;

    public BannerAdapter(List<HomeBanner> banners) {
        this.banners = banners;
    }

    @NonNull
    @Override
    public BannerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_banner, parent, false);
        return new BannerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BannerViewHolder holder, int position) {
        HomeBanner banner = banners.get(position);
        
        holder.ivBg.setImageResource(banner.getImageResId());
        holder.tvBadge.setText(banner.getBadgeText());
        holder.tvBadge.setTextColor(banner.getBadgeTextColor());
        holder.tvTitle.setText(banner.getTitle());
        holder.tvSubtitle.setText(banner.getSubtitle());

        holder.itemView.setOnClickListener(v -> {
            android.content.Context context = v.getContext();
            if (banner.getTargetActivity() != null) {
                android.content.Intent intent = new android.content.Intent(context, banner.getTargetActivity());
                context.startActivity(intent);
                if (context instanceof android.app.Activity) {
                    ((android.app.Activity) context).overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                }
            } else if (banner.getToastMessage() != null) {
                Toast.makeText(context, banner.getToastMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return banners.size();
    }

    static class BannerViewHolder extends RecyclerView.ViewHolder {
        ImageView ivBg;
        TextView tvBadge;
        TextView tvTitle;
        TextView tvSubtitle;

        public BannerViewHolder(@NonNull View itemView) {
            super(itemView);
            ivBg = itemView.findViewById(R.id.iv_banner_bg);
            tvBadge = itemView.findViewById(R.id.tv_banner_badge);
            tvTitle = itemView.findViewById(R.id.tv_banner_title);
            tvSubtitle = itemView.findViewById(R.id.tv_banner_subtitle);
        }
    }
}
