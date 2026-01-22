package com.hungrybear6856.HadramToonRun;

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

    private EditText editTextPlanned, editTextActual;
    private AppCompatButton btnCalculateDelta, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextPlanned = findViewById(R.id.editTextPlanned);
        editTextActual = findViewById(R.id.editTextActual);
        btnCalculateDelta = findViewById(R.id.btnCalculateDelta);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Focus delta will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculateDelta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDelta();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculateDelta() {
        String plannedStr = editTextPlanned.getText().toString().trim();
        String actualStr = editTextActual.getText().toString().trim();

        if (plannedStr.isEmpty() || actualStr.isEmpty()) {
            Toast.makeText(this, "Enter both planned and actual focus minutes.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int planned = Integer.parseInt(plannedStr);
            int actual = Integer.parseInt(actualStr);

            int delta = actual - planned;

            resultText = String.format("Focus delta: %d minute%s",
                    delta, Math.abs(delta) == 1 ? "" : "s");
            textResult.setText(resultText);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid minute values.", Toast.LENGTH_SHORT).show();
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("FocusDelta Result", resultText);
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
        editTextPlanned.setText("");
        editTextActual.setText("");
        resultText = "";
        textResult.setText("Focus delta will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}