package com.example.starframe;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class AdminUserAdapter extends RecyclerView.Adapter<AdminUserAdapter.UserViewHolder> {

    private List<AdminUser> userList;
    private OnUserDeleteListener deleteListener;

    public interface OnUserDeleteListener {
        void onDelete(int position);
    }

    public AdminUserAdapter(List<AdminUser> userList, OnUserDeleteListener deleteListener) {
        this.userList = userList;
        this.deleteListener = deleteListener;
    }

    public void updateList(List<AdminUser> newList) {
        this.userList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_admin_user, parent, false);
        return new UserViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
        AdminUser user = userList.get(position);
        holder.nameText.setText(user.getName());
        holder.emailText.setText(user.getEmail());

        if (user.hasReport()) {
            holder.reportContainer.setVisibility(View.VISIBLE);
            holder.reportText.setText(user.getReportIssue());
        } else {
            holder.reportContainer.setVisibility(View.GONE);
        }

        holder.deleteButton.setOnClickListener(v -> {
            if (deleteListener != null) {
                deleteListener.onDelete(position);
            }
        });
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    static class UserViewHolder extends RecyclerView.ViewHolder {
        TextView nameText, emailText, reportText;
        LinearLayout reportContainer;
        TextView deleteButton; // Updated to TextView to match item_admin_user.xml

        public UserViewHolder(@NonNull View itemView) {
            super(itemView);
            nameText = itemView.findViewById(R.id.user_name);
            emailText = itemView.findViewById(R.id.user_email);
            reportText = itemView.findViewById(R.id.report_text);
            reportContainer = itemView.findViewById(R.id.report_container);
            deleteButton = itemView.findViewById(R.id.btn_remove_user);
        }
    }
}
