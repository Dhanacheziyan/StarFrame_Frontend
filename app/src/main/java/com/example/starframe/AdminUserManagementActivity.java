package com.example.starframe;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdminUserManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AdminUserAdapter adapter;
    private List<AdminUser> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_user_management);

        ImageButton backButton = findViewById(R.id.back_button);
        recyclerView = findViewById(R.id.user_list_recycler);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        setupUserList();
    }

    private void setupUserList() {
        userList = new ArrayList<>();
        // Mock data for Admin User Management
        userList.add(new AdminUser("Rahul Sharma", "rahul@example.com", "Multiple copyright strikes on videos.", true));
        userList.add(new AdminUser("Priya Kumar", "priya@example.com", null, false));
        userList.add(new AdminUser("Amit Patel", "amit.p@example.com", "Inappropriate bio description.", true));
        userList.add(new AdminUser("Sneha Reddy", "sneha.r@example.com", null, false));
        userList.add(new AdminUser("Vijay Kumar", "vijay.k@example.com", "Spamming in hire section.", true));

        adapter = new AdminUserAdapter(userList, new AdminUserAdapter.OnUserDeleteListener() {
            @Override
            public void onDelete(int position) {
                String userName = userList.get(position).getName();
                userList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(AdminUserManagementActivity.this, "Account " + userName + " removed.", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
