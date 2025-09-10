package com.example.lab05;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class displayNoteActivity extends AppCompatActivity {

    Button BackHome;
    Button searchButtonDsp;
    ProgressBar progressBarDsp;
    TextView noData;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_display_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        BackHome = findViewById(R.id.buttonBack);
        BackHome.setOnClickListener(v -> {
            Intent BackHomeDsp = new Intent(displayNoteActivity.this,MainActivity.class);
            startActivity(BackHomeDsp);

        });

        progressBarDsp = findViewById(R.id.progressBar2);
        progressBarDsp.setVisibility(View.GONE);

        searchButtonDsp = findViewById(R.id.SearchBTN);
        searchButtonDsp.setOnClickListener(v -> {
            progressBarDsp.setVisibility(View.VISIBLE);
            new Thread(() -> {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                runOnUiThread(() -> {
                    progressBarDsp.setVisibility(View.GONE);
                    System.out.println("Cl1ck");
                    noData = findViewById(R.id.searchBar);
                    noData.setText("No data!");
                });
            }).start();
        });



    }
}