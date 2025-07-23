package com.example.lab3;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.BreakIterator;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class BrowseNoteActivity extends AppCompatActivity {

    EditText searchInput;
    Button searchButton;
    ProgressBar searchProgressBar;
    TextView searchResultTextView, showNoteFromAPI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        searchInput = findViewById(R.id.searchInput);
        searchButton = findViewById(R.id.searchButton);
        searchProgressBar = findViewById(R.id.searchProgressBar);
        searchResultTextView = findViewById(R.id.searchResultTextView);
        showNoteFromAPI = findViewById(R.id.showAPI);

        searchProgressBar.setVisibility(View.GONE);
        searchResultTextView.setVisibility(View.GONE);

        // Event Listener สำหรับปุ่มค้นหาที่ใช้ Multitasking
        searchButton.setOnClickListener(v -> {
                    searchProgressBar.setVisibility(View.VISIBLE);
                    searchResultTextView.setVisibility(View.GONE);

                    new Thread(() -> {
                        try {
                            Thread.sleep(2000); // Simulate a delay for data search
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }

                        // Update UI on the main thread
                        new Handler(Looper.getMainLooper()).post(() -> {
                            searchProgressBar.setVisibility(View.GONE);
                            searchResultTextView.setText("ไม่พบข้อมูล");
                            searchResultTextView.setVisibility(View.VISIBLE);
                        });
                    }).start();





            });
        //load from API
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        Call<List<TextNote>> call = apiService.getTextNote();

        call.enqueue(new Callback<List<TextNote>>() {
            @Override
            public void onResponse(Call<List<TextNote>> call, Response<List<TextNote>> response) {
                if (!response.isSuccessful()) {
                    showNoteFromAPI.setText("Error Code: " + response.code());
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

