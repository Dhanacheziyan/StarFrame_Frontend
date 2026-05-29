package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AdminReviewActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AdminReviewAdapter adapter;
    private List<UploadReview> reviewList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_review);

        ImageButton backButton = findViewById(R.id.back_button);
        recyclerView = findViewById(R.id.review_recycler);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        // AI Assistant Button
        findViewById(R.id.btn_ai_assistant).setOnClickListener(v -> 
            startActivity(new Intent(this, AiAssistantActivity.class)));

        setupReviewList();
    }

    private void setupReviewList() {
        reviewList = new ArrayList<>();
        reviewList.add(new UploadReview("The Silent Frame", "Dhanacheziyan • Director", "Oct 25, 2023"));
        reviewList.add(new UploadReview("Echoes of the Past", "Priya Kumar • Writer", "Oct 24, 2023"));
        reviewList.add(new UploadReview("City Lights", "Amit Patel • Cinematographer", "Oct 23, 2023"));

        adapter = new AdminReviewAdapter(reviewList, new AdminReviewAdapter.OnReviewActionListener() {
            @Override
            public void onApprove(int position) {
                String title = reviewList.get(position).getTitle();
                reviewList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(AdminReviewActivity.this, title + " has been approved.", Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onReject(int position) {
                String title = reviewList.get(position).getTitle();
                reviewList.remove(position);
                adapter.notifyItemRemoved(position);
                Toast.makeText(AdminReviewActivity.this, title + " has been rejected.", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
}
