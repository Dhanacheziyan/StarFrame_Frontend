package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdminReviewAdapter extends RecyclerView.Adapter<AdminReviewAdapter.ReviewViewHolder> {

    private List<UploadReview> reviewList;
    private OnReviewActionListener listener;

    public interface OnReviewActionListener {
        void onApprove(int position);
        void onReject(int position);
    }

    public AdminReviewAdapter(List<UploadReview> reviewList, OnReviewActionListener listener) {
        this.reviewList = reviewList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_review, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        UploadReview review = reviewList.get(position);
        holder.titleText.setText(review.getTitle());
        holder.userInfoText.setText(review.getUserInfo());
        holder.dateText.setText(review.getDate());

        holder.approveButton.setOnClickListener(v -> {
            if (listener != null) listener.onApprove(position);
        });

        holder.rejectButton.setOnClickListener(v -> {
            if (listener != null) listener.onReject(position);
        });
    }

    @Override
    public int getItemCount() {
        return reviewList.size();
    }

    static class ReviewViewHolder extends RecyclerView.ViewHolder {
        TextView titleText, userInfoText, dateText;
        Button approveButton, rejectButton;

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);
            titleText = itemView.findViewById(R.id.review_title);
            userInfoText = itemView.findViewById(R.id.review_user_info);
            dateText = itemView.findViewById(R.id.review_date);
            approveButton = itemView.findViewById(R.id.btn_approve);
            rejectButton = itemView.findViewById(R.id.btn_reject);
        }
    }
}
