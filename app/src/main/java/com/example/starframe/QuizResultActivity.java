package com.example.starframe;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 10);

        TextView tvStatus = findViewById(R.id.tvResultStatus);
        TextView tvScore = findViewById(R.id.tvScoreValue);
        Button btnFinish = findViewById(R.id.btnFinish);

        tvScore.setText(score + "/" + total);

        if (score >= (total / 2)) {
            tvStatus.setText("CONGRATULATIONS!");
            int lessonId = getIntent().getIntExtra("lesson_id", -1);
            if (lessonId != -1) {
                SessionManager sessionManager = new SessionManager(this);
                sessionManager.markLessonCompleted(lessonId);
            }
        } else {
            tvStatus.setText("KEEP TRYING!");
        }

        btnFinish.setOnClickListener(v -> {
            Intent intent = new Intent(QuizResultActivity.this, VideoListActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("category", getIntent().getStringExtra("category"));
            startActivity(intent);
            finish();
        });
    }
}
