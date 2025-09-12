package com.example.lab05;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AddNoteActivity3 extends AppCompatActivity {
    Button submitButton;
    Button back;
    EditText title, textContent;
    TextView display;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        submitButton = findViewById(R.id.submitBTN);
        title = findViewById(R.id.editTextTitle);
        textContent = findViewById(R.id.editTextContnt);
        display = findViewById(R.id.DspDataTXT);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String stringOfTitle = title.getText().toString();
                String stringOfContent = textContent.getText().toString();
                Date currentDate = new Date();

                // สร้างอ็อบเจกต์ของ TextNote
                TextNote note = new TextNote();
                note.title = stringOfTitle;
                note.dateCreated = currentDate;
                note.setTextContent(stringOfContent);

                // แสดงข้อมูลโน้ตใน TextView
                display.setText(note.display());

                NoteEntity entity = NoteMapper.toEntity(note);

                Context context = v.getContext();
                Executors.newSingleThreadExecutor().execute(() ->{
                    AppDatabase.getInstance(context).noteDao().insert(entity);
                        }
                );
            }
        });
        Button button = findViewById(R.id.backBTN);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(AddNoteActivity3.this,MainActivity.class);
                startActivity(intent);
            }
        });


    }
}
