package com.example.starframe;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QuizAdapter extends RecyclerView.Adapter<QuizAdapter.QuizViewHolder> {

    private final List<QuizQuestion> questions;
    private final Map<Integer, Integer> selectedAnswers = new HashMap<>();
    private final Map<Integer, Boolean> isRevealed = new HashMap<>();

    public QuizAdapter(List<QuizQuestion> questions) {
        this.questions = questions;
    }

    @NonNull
    @Override
    public QuizViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz_question, parent, false);
        return new QuizViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuizViewHolder holder, int position) {
        QuizQuestion question = questions.get(position);
        holder.tvNumber.setText("Question " + String.format("%02d", position + 1));
        holder.tvText.setText(question.getQuestion());
        
        List<String> options = question.getOptions();
        holder.rb1.setText(options.get(0));
        holder.rb2.setText(options.get(1));
        holder.rb3.setText(options.get(2));
        holder.rb4.setText(options.get(3));

        // Reset state
        resetOptionUI(holder.rb1);
        resetOptionUI(holder.rb2);
        resetOptionUI(holder.rb3);
        resetOptionUI(holder.rb4);

        holder.rgOptions.setOnCheckedChangeListener(null);
        holder.rgOptions.clearCheck();
        
        boolean revealed = isRevealed.getOrDefault(position, false);
        int selectedIndex = selectedAnswers.getOrDefault(position, -1);

        if (revealed) {
            disableOptions(holder);
            showFeedback(holder, position, selectedIndex);
        } else {
            enableOptions(holder);
        }

        if (selectedIndex != -1) {
            if (selectedIndex == 0) holder.rb1.setChecked(true);
            else if (selectedIndex == 1) holder.rb2.setChecked(true);
            else if (selectedIndex == 2) holder.rb3.setChecked(true);
            else if (selectedIndex == 3) holder.rb4.setChecked(true);
        }

        holder.rb1.setOnClickListener(v -> handleOptionClick(holder, position, 0));
        holder.rb2.setOnClickListener(v -> handleOptionClick(holder, position, 1));
        holder.rb3.setOnClickListener(v -> handleOptionClick(holder, position, 2));
        holder.rb4.setOnClickListener(v -> handleOptionClick(holder, position, 3));
    }

    private void handleOptionClick(QuizViewHolder holder, int position, int selectedIndex) {
        if (isRevealed.getOrDefault(position, false)) return;

        selectedAnswers.put(position, selectedIndex);
        isRevealed.put(position, true);
        
        disableOptions(holder);
        showFeedback(holder, position, selectedIndex);
    }

    private void showFeedback(QuizViewHolder holder, int position, int selectedIndex) {
        int correctIndex = questions.get(position).getCorrectAnswerIndex();
        
        RadioButton[] buttons = {holder.rb1, holder.rb2, holder.rb3, holder.rb4};
        
        for (int i = 0; i < buttons.length; i++) {
            if (i == correctIndex) {
                // Correct answer always gets green background and tick
                buttons[i].setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E8F5E9"))); // Light Green
                buttons[i].setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_quiz_correct, 0);
            } else if (i == selectedIndex) {
                // Wrongly selected answer gets red background and X
                buttons[i].setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#FFEBEE"))); // Light Red
                buttons[i].setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_quiz_wrong, 0);
            }
        }
    }

    private void resetOptionUI(RadioButton rb) {
        rb.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#F8F9FA")));
        rb.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    private void disableOptions(QuizViewHolder holder) {
        holder.rb1.setEnabled(false);
        holder.rb2.setEnabled(false);
        holder.rb3.setEnabled(false);
        holder.rb4.setEnabled(false);
    }

    private void enableOptions(QuizViewHolder holder) {
        holder.rb1.setEnabled(true);
        holder.rb2.setEnabled(true);
        holder.rb3.setEnabled(true);
        holder.rb4.setEnabled(true);
    }

    @Override
    public int getItemCount() {
        return questions.size();
    }

    public Map<Integer, Integer> getSelectedAnswers() {
        return selectedAnswers;
    }

    public boolean isAllAnswered() {
        return selectedAnswers.size() == questions.size();
    }

    public int getScore() {
        int score = 0;
        for (Map.Entry<Integer, Integer> entry : selectedAnswers.entrySet()) {
            if (entry.getValue() == questions.get(entry.getKey()).getCorrectAnswerIndex()) {
                score++;
            }
        }
        return score;
    }

    static class QuizViewHolder extends RecyclerView.ViewHolder {
        TextView tvNumber, tvText;
        RadioGroup rgOptions;
        RadioButton rb1, rb2, rb3, rb4;

        public QuizViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNumber = itemView.findViewById(R.id.tvQuestionNumber);
            tvText = itemView.findViewById(R.id.tvQuestionText);
            rgOptions = itemView.findViewById(R.id.rgOptions);
            rb1 = itemView.findViewById(R.id.rbOption1);
            rb2 = itemView.findViewById(R.id.rbOption2);
            rb3 = itemView.findViewById(R.id.rbOption3);
            rb4 = itemView.findViewById(R.id.rbOption4);
        }
    }
}
