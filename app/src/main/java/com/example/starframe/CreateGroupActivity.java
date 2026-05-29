package com.example.starframe;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class CreateGroupActivity extends AppCompatActivity {

    private RecyclerView rvFriendsSelection;
    private MaterialButton btnCreate;
    private List<Friend> friends = new ArrayList<>();
    private CreateGroupAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_group);

        // Edge-to-edge
        getWindow().getDecorView().setSystemUiVisibility(
                android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);

        // Apply Window Insets for dynamic top padding
        android.view.View headerContainer = findViewById(R.id.header_container);
        androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            androidx.core.graphics.Insets statusInsets = insets.getInsets(androidx.core.view.WindowInsetsCompat.Type.statusBars());
            headerContainer.setPadding(headerContainer.getPaddingLeft(), statusInsets.top, headerContainer.getPaddingRight(), headerContainer.getPaddingBottom());
            return insets;
        });

        ImageButton btnBack = findViewById(R.id.back_button);
        rvFriendsSelection = findViewById(R.id.rvFriendsSelection);
        btnCreate = findViewById(R.id.btnCreate);

        btnBack.setOnClickListener(v -> finish());

        rvFriendsSelection.setLayoutManager(new LinearLayoutManager(this));

        // Load only mutual followers (who are inside this app) to select for the group crew
        friends.clear();
        for (Friend f : generateFollowingList()) {
            if (f.isMutual()) {
                friends.add(f);
            }
        }
        adapter = new CreateGroupAdapter(this, friends);
        rvFriendsSelection.setAdapter(adapter);

        btnCreate.setOnClickListener(v -> {
            if (adapter == null) return;

            String groupName = adapter.getGroupName();

            if (groupName.isEmpty()) {
                Toast.makeText(this, "Please enter a group name", Toast.LENGTH_SHORT).show();
                return;
            }

            List<Friend> selectedFriends = new ArrayList<>();
            for (Friend f : friends) {
                if (f.isSelected()) {
                    selectedFriends.add(f);
                }
            }

            if (selectedFriends.isEmpty()) {
                Toast.makeText(this, "Please select at least one crew member", Toast.LENGTH_SHORT).show();
                return;
            }

            Group newGroup = new Group(groupName, selectedFriends);
            GroupManager.getInstance().addGroup(newGroup);

            Toast.makeText(this, "Group '" + groupName + "' created!", Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        });
    }

    private List<Friend> generateFollowingList() {
        List<Friend> list = new ArrayList<>();
        list.add(new Friend("vijay", "0987654321", "Director", R.drawable.professional, true));
        list.add(new Friend("krishna", "0987654322", "Actor", R.drawable.img_cast, true));
        list.add(new Friend("dhanush", "0987654323", "DOP (Cinematographer)", R.drawable.img_dop, true));
        list.add(new Friend("madesh", "0987654324", "Director", R.drawable.curator, true));
        list.add(new Friend("cheziyan", "0987654325", "Junior Editor", R.drawable.curator, true));
        list.add(new Friend("ashwin", "0987654326", "Music Director", R.drawable.img_sound, false));
        list.add(new Friend("pranav", "0987654327", "Cinematographer", R.drawable.professional, false));
        list.add(new Friend("narendran", "0987654328", "Editor", R.drawable.curator, false));
        return list;
    }
}
