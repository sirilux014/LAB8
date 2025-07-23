package com.example.lab3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executors;

public class AddNoteActivity extends AppCompatActivity {

    EditText editUsername, editStudentId, editEmail;
    EditText editTitle, editContent;
    TextView showNote;
    Button createTextNoteBtn, createChecklistNoteBtn, backToMainBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editUsername = findViewById(R.id.editUsername);
        editStudentId = findViewById(R.id.editStudentId);
        editEmail = findViewById(R.id.editEmail);
        editTitle = findViewById(R.id.editTitle);
        editContent = findViewById(R.id.editContent);
        showNote = findViewById(R.id.showNoteTextView);
        createTextNoteBtn = findViewById(R.id.createTextNoteBtn);
        createChecklistNoteBtn = findViewById(R.id.createChecklistNoteBtn);
        backToMainBtn = findViewById(R.id.backToMainBtn);

        createTextNoteBtn.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String studentId = editStudentId.getText().toString();
            String email = editEmail.getText().toString();
            String title = editTitle.getText().toString();
            String content = editContent.getText().toString();

            if (username.isEmpty() || studentId.isEmpty() || email.isEmpty() || title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Please fill in all information", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User(username, studentId, email);
            String createdDate = new Date().toString();
            TextNote textNote = new TextNote(title, createdDate, user);
            textNote.setTextContent(content);

            showNote.setText(textNote.display());
            Toast.makeText(this, "Text Note created and saving...", Toast.LENGTH_SHORT).show();

            Executors.newSingleThreadExecutor().execute(() -> {
                NoteEntity entity = NoteMapper.toEntity(textNote);
                AppDatabase.getInstance(getApplicationContext()).noteDao().insert(entity);
            });
        });

        createChecklistNoteBtn.setOnClickListener(v -> {
            String username = editUsername.getText().toString();
            String studentId = editStudentId.getText().toString();
            String email = editEmail.getText().toString();
            String title = editTitle.getText().toString();
            String content = editContent.getText().toString();

            if (username.isEmpty() || studentId.isEmpty() || email.isEmpty() || title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Please fill in all information", Toast.LENGTH_SHORT).show();
                return;
            }

            User user = new User(username, studentId, email);
            String createdDate = new Date().toString();
            List<String> items = Arrays.asList(content.split(","));
            CheckListNote checkListNote = new CheckListNote(title, createdDate, items, user);

            showNote.setText(checkListNote.display());
            Toast.makeText(this, "Checklist Note created and saving...", Toast.LENGTH_SHORT).show();

            Executors.newSingleThreadExecutor().execute(() -> {
                NoteEntity entity = NoteMapper.toEntity(checkListNote);
                AppDatabase.getInstance(getApplicationContext()).noteDao().insert(entity);
            });
        });

        backToMainBtn.setOnClickListener(v -> finish());
    }
}