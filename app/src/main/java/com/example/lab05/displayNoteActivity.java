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

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class displayNoteActivity extends AppCompatActivity {

    Button BackHome;
    Button searchButtonDsp;
    ProgressBar progressBarDsp;
    TextView noData,showNote, showNoteFromAPI;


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
            showNote = findViewById(R.id.textView2);
            showNoteFromAPI = findViewById(R.id.textView3);

        Executors.newSingleThreadExecutor().execute(() -> {
            List<NoteEntity> entities = AppDatabase.getInstance(this).noteDao().getAll();
            List<note>notes = new ArrayList<>();
            for (NoteEntity e : entities){
                notes.add(NoteMapper.fromEntity(e));
            }
             runOnUiThread(()-> {
                 StringBuilder sb = new StringBuilder();
                 for (note n : notes) {
                     sb.append(n.display()).append("\n");
                 }
                 showNote.setText(sb.toString());

             });
        });
        //load from API
        Retrofit retrofit = new  Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build() ;
        ApiService apiService = retrofit.create(ApiService.class) ;
        Call<List<TextNote>> call = apiService.getTextNote();
        call.enqueue(new Callback<List<TextNote>>() {
            @Override
            public void onResponse(Call<List<TextNote>> call, Response<List<TextNote>> response) {
                if (!response.isSuccessful()) {
                    showNoteFromAPI.setText("Error code: " + response.code());
                    return;
                }

                List<TextNote> notes = response.body();
                StringBuilder builder = new StringBuilder();
                for (TextNote n : notes) {
                    builder.append("Title: ").append(n.getTitle()).append("\n")
                            .append("Body: ").append(n.getTextContent()).append("\n\n");
                }
                showNoteFromAPI.setText(builder.toString());
            }

            @Override
            public void onFailure(Call<List<TextNote>> call, Throwable t) {
                showNoteFromAPI.setText("Failed: " + t.getMessage());
            }

        });







    }
}