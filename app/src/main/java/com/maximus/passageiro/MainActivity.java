package com.maximus.passageiro;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextScoreA, editTextScoreB;
    private AppCompatButton btnCompare, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textScoreCompareResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextScoreA = findViewById(R.id.editTextScoreA);
        editTextScoreB = findViewById(R.id.editTextScoreB);
        btnCompare = findViewById(R.id.btnCompareScore);
        btnCopy = findViewById(R.id.btnCopyScoreCompare);
        btnShare = findViewById(R.id.btnShareScoreCompare);
        btnReset = findViewById(R.id.btnResetScoreCompare);
        resultCard = findViewById(R.id.resultCardScoreCompare);
        textScoreCompareResult = findViewById(R.id.textScoreCompareResult);

        resultCard.setVisibility(View.VISIBLE);
        textScoreCompareResult.setText("Winner result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCompare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                compareScores();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void compareScores() {
        String scoreAStr = editTextScoreA.getText().toString().trim();
        String scoreBStr = editTextScoreB.getText().toString().trim();

        if (scoreAStr.isEmpty() || scoreBStr.isEmpty()) {
            Toast.makeText(this, "Enter both scores.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double scoreA = Double.parseDouble(scoreAStr);
            double scoreB = Double.parseDouble(scoreBStr);

            if (scoreA > scoreB) {
                resultText = "Winner: Score A (" + String.format("%.2f", scoreA) + " > " + String.format("%.2f", scoreB) + ")";
            } else if (scoreB > scoreA) {
                resultText = "Winner: Score B (" + String.format("%.2f", scoreB) + " > " + String.format("%.2f", scoreA) + ")";
            } else {
                resultText = "It's a tie! Both scores are " + String.format("%.2f", scoreA);
            }
            resultText += "\nA: " + String.format("%.2f", scoreA) + " | B: " + String.format("%.2f", scoreB);
            textScoreCompareResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("ScoreCompare Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextScoreA.setText("");
        editTextScoreB.setText("");
        resultText = "";
        textScoreCompareResult.setText("Winner result will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}