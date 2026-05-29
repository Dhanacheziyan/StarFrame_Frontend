package com.example.starframe;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class FriendsCircleActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_CREATE_GROUP = 1001;
    private RecyclerView rvFriends;
    private LinearLayout emptyState;
    private TabLayout friendsTabs;
    private MaterialButton btnCreateGroup;
    private FriendsAdapter friendsAdapter;
    private FriendsAdapter mutualAdapter;
    private GroupsAdapter groupsAdapter;
    private List<Friend> friendList;
    private List<Friend> mutualList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_friends_circle);
        
        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        // Apply Window Insets for dynamic top padding
        View headerContainer = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            headerContainer.setPadding(headerContainer.getPaddingLeft(), statusInsets.top, headerContainer.getPaddingRight(), headerContainer.getPaddingBottom());
            return insets;
        });

        ImageButton btnBack = findViewById(R.id.back_button);
        rvFriends = findViewById(R.id.rv_friends);
        emptyState = findViewById(R.id.empty_state);
        friendsTabs = findViewById(R.id.friends_tabs);
        btnCreateGroup = findViewById(R.id.btn_create_group);

        btnBack.setOnClickListener(v -> finish());

        rvFriends.setLayoutManager(new LinearLayoutManager(this));
        
        // Load Following and Mutual lists instantly (no contacts)
        friendList = generateFollowingList();
        friendsAdapter = new FriendsAdapter(this, friendList);
        friendsAdapter.setChatMode(true); // Chat bubble is shown if mutual in Following list

        mutualList = generateMutualList();
        mutualAdapter = new FriendsAdapter(this, mutualList);
        mutualAdapter.setChatMode(true); // Chat bubble shown for all in Mutual Follows list

        rvFriends.setAdapter(friendsAdapter);

        groupsAdapter = new GroupsAdapter(GroupManager.getInstance().getGroups(), group -> {
            Intent intent = new Intent(FriendsCircleActivity.this, ChatActivity.class);
            intent.putExtra("is_group", true);
            intent.putExtra("group_name", group.getGroupName());
            intent.putExtra("friend_name", group.getGroupName());
            intent.putExtra("friend_role", "Group Chat (" + group.getMembers().size() + " members)");
            intent.putExtra("friend_image", R.drawable.starframe_logo);
            intent.putExtra("friend_online", true);
            startActivity(intent);
        });
        
        android.widget.EditText etSearch = findViewById(R.id.et_search_friends);
        etSearch.addTextChangedListener(new android.text.TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterLists(s.toString());
            }

            @Override
            public void afterTextChanged(android.text.Editable s) {}
        });

        checkEmptyState();

        friendsTabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) {
                    btnCreateGroup.setVisibility(View.GONE);
                    rvFriends.setAdapter(friendsAdapter);
                } else if (position == 1) {
                    btnCreateGroup.setVisibility(View.GONE);
                    rvFriends.setAdapter(mutualAdapter);
                } else {
                    btnCreateGroup.setVisibility(View.VISIBLE);
                    rvFriends.setAdapter(groupsAdapter);
                }
                checkEmptyState();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        btnCreateGroup.setOnClickListener(v -> {
            Intent intent = new Intent(FriendsCircleActivity.this, CreateGroupActivity.class);
            startActivityForResult(intent, REQUEST_CODE_CREATE_GROUP);
        });

        // Bottom Navigation handling
        com.google.android.material.bottomnavigation.BottomNavigationView bottomNavigation = findViewById(R.id.bottom_navigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(FriendsCircleActivity.this, HomeActivity.class));
                return true;
            } else if (itemId == R.id.nav_learning) {
                startActivity(new Intent(FriendsCircleActivity.this, LearningActivity.class));
                return true;
            } else if (itemId == R.id.nav_professionals) {
                startActivity(new Intent(FriendsCircleActivity.this, ProfessionalsActivity.class));
                return true;
            } else if (itemId == R.id.nav_talents) {
                startActivity(new Intent(FriendsCircleActivity.this, MyTalentsActivity.class));
                return true;
            } else if (itemId == R.id.nav_settings) {
                startActivity(new Intent(FriendsCircleActivity.this, SettingsActivity.class));
                return true;
            }
            return false;
        });
    }

    private void openLinkedWhatsAppGroup(String link) {
        try {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(link));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Could not open WhatsApp link.", Toast.LENGTH_SHORT).show();
        }
    }

    private void openWhatsAppHelper(Group group) {
        StringBuilder message = new StringBuilder("StarFrame Network: Creating '" + group.getGroupName() + "'\n\nMembers:\n");
        for (Friend friend : group.getMembers()) {
            message.append("• ").append(friend.getName()).append(" (").append(friend.getPhoneNumber()).append(")\n");
        }
        message.append("\nCopy these numbers to create the WhatsApp group!");

        try {
            String url = "https://api.whatsapp.com/send?text=" + Uri.encode(message.toString());
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse(url));
            intent.setPackage("com.whatsapp");
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "WhatsApp not installed.", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_CREATE_GROUP && resultCode == RESULT_OK) {
            groupsAdapter.notifyDataSetChanged();
            if (friendsTabs.getSelectedTabPosition() == 2) {
                checkEmptyState();
            }
        }
    }

    private List<Friend> generateFollowingList() {
        List<Friend> list = new ArrayList<>();
        list.add(new Friend("vijay", "0987654321", "Director", R.drawable.professional, true, true, ""));
        list.add(new Friend("krishna", "0987654322", "Actor", R.drawable.img_cast, true, false, "10:15 AM"));
        list.add(new Friend("dhanush", "0987654323", "DOP (Cinematographer)", R.drawable.img_dop, true, true, ""));
        list.add(new Friend("madesh", "0987654324", "Director", R.drawable.curator, true, false, "yesterday at 9:30 PM"));
        list.add(new Friend("cheziyan", "0987654325", "Junior Editor", R.drawable.curator, true, true, ""));
        list.add(new Friend("ashwin", "0987654326", "Music Director", R.drawable.img_sound, false, false, "today at 8:00 AM"));
        list.add(new Friend("pranav", "0987654327", "Cinematographer", R.drawable.professional, false, true, ""));
        list.add(new Friend("narendran", "0987654328", "Editor", R.drawable.curator, false, false, "yesterday at 11:45 PM"));
        return list;
    }

    private List<Friend> generateMutualList() {
        List<Friend> list = new ArrayList<>();
        list.add(new Friend("vijay", "0987654321", "Director", R.drawable.professional, true, true, ""));
        list.add(new Friend("krishna", "0987654322", "Actor", R.drawable.img_cast, true, false, "10:15 AM"));
        list.add(new Friend("dhanush", "0987654323", "DOP (Cinematographer)", R.drawable.img_dop, true, true, ""));
        list.add(new Friend("madesh", "0987654324", "Director", R.drawable.curator, true, false, "yesterday at 9:30 PM"));
        list.add(new Friend("cheziyan", "0987654325", "Junior Editor", R.drawable.curator, true, true, ""));
        return list;
    }

    private void filterLists(String query) {
        List<Friend> filteredFollowing = new ArrayList<>();
        for (Friend f : friendList) {
            if (f.getName().toLowerCase().contains(query.toLowerCase()) || 
                f.getRole().toLowerCase().contains(query.toLowerCase())) {
                filteredFollowing.add(f);
            }
        }
        friendsAdapter = new FriendsAdapter(this, filteredFollowing);
        friendsAdapter.setChatMode(true);
        
        List<Friend> filteredMutual = new ArrayList<>();
        for (Friend f : mutualList) {
            if (f.getName().toLowerCase().contains(query.toLowerCase()) || 
                f.getRole().toLowerCase().contains(query.toLowerCase())) {
                filteredMutual.add(f);
            }
        }
        mutualAdapter = new FriendsAdapter(this, filteredMutual);
        mutualAdapter.setChatMode(true);

        int selectedTab = friendsTabs.getSelectedTabPosition();
        if (selectedTab == 0) {
            rvFriends.setAdapter(friendsAdapter);
        } else if (selectedTab == 1) {
            rvFriends.setAdapter(mutualAdapter);
        }
        
        boolean isEmpty = false;
        if (selectedTab == 0) {
            isEmpty = filteredFollowing.isEmpty();
        } else if (selectedTab == 1) {
            isEmpty = filteredMutual.isEmpty();
        } else {
            isEmpty = GroupManager.getInstance().getGroups().isEmpty();
        }
        
        if (isEmpty) {
            rvFriends.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            rvFriends.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
        }
    }

    private void checkEmptyState() {
        boolean isEmpty;
        int pos = friendsTabs.getSelectedTabPosition();
        if (pos == 0) {
            isEmpty = friendList == null || friendList.isEmpty();
        } else if (pos == 1) {
            isEmpty = mutualList == null || mutualList.isEmpty();
        } else {
            isEmpty = GroupManager.getInstance().getGroups().isEmpty();
        }

        if (isEmpty) {
            rvFriends.setVisibility(View.GONE);
            emptyState.setVisibility(View.VISIBLE);
        } else {
            rvFriends.setVisibility(View.VISIBLE);
            emptyState.setVisibility(View.GONE);
        }
    }
}
