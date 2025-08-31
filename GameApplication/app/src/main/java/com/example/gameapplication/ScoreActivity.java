package com.example.gameapplication; // Use your package name

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class ScoreActivity extends AppCompatActivity {

    private static final String TAG = "ScoreActivityLifecycle";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        Log.d(TAG, "onCreate() called");

        TextView finalScoreTextView = findViewById(R.id.finalScoreTextView);
        Button playAgainButton = findViewById(R.id.playAgainButton);

        // Get the intent that started this activity
        Intent intent = getIntent();
        // Get the score from the intent, with a default value of 0
        int finalScore = intent.getIntExtra("FINAL_SCORE", 0);

        // Display the final score
        finalScoreTextView.setText("Final Score: " + finalScore);

        playAgainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Go back to the main screen
                Intent mainIntent = new Intent(ScoreActivity.this, MainActivity.class);
                // Clears the activity stack so the user can't go "back" to the score screen
                mainIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(mainIntent);
                finish(); // Close the current score activity
            }
        });
    }

    // --- Lifecycle Logging Methods ---
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() called");
    }
}