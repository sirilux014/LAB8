package com.example.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button addNoteButton, aboutNoteButton, browseButton;
    ImageView logo;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addNoteButton = findViewById(R.id.button);
//        aboutNoteButton = findViewById(R.id.button);
        browseButton = findViewById(R.id.button2);
        progressBar = findViewById(R.id.progressBar);
        logo = findViewById(R.id.imageView);

        progressBar.setVisibility(View.GONE);
        logo.setImageResource(R.drawable.download);

        addNoteButton.setOnClickListener(v -> {
            Intent addNoteIntent = new Intent(MainActivity.this, AddNoteActivity.class);
            startActivity(addNoteIntent);
        });

//        aboutNoteButton.setOnClickListener(v -> {
//            Intent aboutIntent = new Intent(MainActivity.this, AboutActivity.class);
//            startActivity(aboutIntent);
//        });

        // Event Listener สำหรับปุ่ม Browse ที่ใช้ Multitasking
        browseButton.setOnClickListener(v -> {
            progressBar.setVisibility(View.VISIBLE);
            new Thread(() -> {
                try {
                    Thread.sleep(2000); // Simulate a delay for data loading
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Intent browseNoteIntent = new Intent(getApplicationContext(), BrowseNoteActivity.class);
                    startActivity(browseNoteIntent);
                });
            }).start();
        });
    }
}