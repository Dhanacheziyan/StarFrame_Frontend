package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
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
    private EditText etSearch;
    private TextView chipAll, chipPremium, chipFree, chipBanned;
    private List<AdminUser> filteredList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_user_management);

        initializeViews();
        setupUserList();
        setupRecentUsers();
        setupSearch();
        setupChips();
    }

    private void initializeViews() {
        recyclerView = findViewById(R.id.user_list_recycler);
        etSearch = findViewById(R.id.et_search);
        chipAll = findViewById(R.id.chip_all);
        chipPremium = findViewById(R.id.chip_premium);
        chipFree = findViewById(R.id.chip_free);
        chipBanned = findViewById(R.id.chip_banned);

        findViewById(R.id.back_button).setOnClickListener(v -> onBackPressed());
        findViewById(R.id.filter_button).setOnClickListener(v -> 
            Toast.makeText(this, "Advanced filters coming soon", Toast.LENGTH_SHORT).show());
    }

    private void setupSearch() {
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterUsers(s.toString());
            }
            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });
    }

    private void filterUsers(String query) {
        filteredList = new ArrayList<>();
        for (AdminUser user : userList) {
            if (user.getName().toLowerCase().contains(query.toLowerCase()) || 
                user.getEmail().toLowerCase().contains(query.toLowerCase())) {
                filteredList.add(user);
            }
        }
        adapter.updateList(filteredList);
    }

    private void setupChips() {
        View.OnClickListener chipListener = v -> {
            resetChips();
            v.setBackgroundResource(R.drawable.active_lang_gradient);
            ((TextView) v).setTextColor(android.graphics.Color.WHITE);
            Toast.makeText(this, "Filtering by: " + ((TextView) v).getText(), Toast.LENGTH_SHORT).show();
        };

        chipAll.setOnClickListener(chipListener);
        chipPremium.setOnClickListener(chipListener);
        chipFree.setOnClickListener(chipListener);
        chipBanned.setOnClickListener(chipListener);
    }

    private void resetChips() {
        int inactiveBg = android.graphics.Color.parseColor("#1AFFFFFF");
        int inactiveText = android.graphics.Color.parseColor("#94A3B8");
        
        TextView[] chips = {chipAll, chipPremium, chipFree, chipBanned};
        for (TextView chip : chips) {
            chip.setBackgroundColor(inactiveBg);
            chip.setTextColor(inactiveText);
        }
    }

    private void setupRecentUsers() {
        RecyclerView recentRecycler = findViewById(R.id.recycler_new_users);
        recentRecycler.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        AdminUserAdapter recentAdapter = new AdminUserAdapter(userList.subList(0, Math.min(3, userList.size())), null);
        recentRecycler.setAdapter(recentAdapter);
    }

    private void setupUserList() {
        userList = new ArrayList<>();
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

        // AI Assistant Button
        findViewById(R.id.btn_ai_assistant).setOnClickListener(v -> 
            startActivity(new Intent(this, AiAssistantActivity.class)));

        // Navigation
        findViewById(R.id.nav_home).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminDashboardActivity.class)));
        findViewById(R.id.nav_reports).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminReportsActivity.class)));
        findViewById(R.id.nav_settings).setOnClickListener(v -> 
            startActivity(new Intent(this, AdminSettingsActivity.class)));
    }
}
