package com.example.lab4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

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

    EditText searchEditText;
    Button searchButton, backButton;
    ProgressBar loadingProgressBar;
    TextView resultTextView,showNoteFromAPI;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse_note); // แก้ไขชื่อไฟล์ layout ให้ตรงกัน
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        searchEditText = findViewById(R.id.search_edit_text);
        searchButton = findViewById(R.id.search_button);
        loadingProgressBar = findViewById(R.id.loading_progress_bar);
        resultTextView = findViewById(R.id.result_text_view);
        backButton = findViewById(R.id.back_button);
        showNoteFromAPI = findViewById(R.id.showNoteAPI);

        // Hide progress bar and clear result text initially
        loadingProgressBar.setVisibility(View.GONE);
        resultTextView.setText("");

        // Set click listener for search button
        searchButton.setOnClickListener(v -> {
            String studentId = searchEditText.getText().toString();
            if (studentId.isEmpty()) {
                Toast.makeText(BrowseNoteActivity.this, "โปรดกรอกรหัสนักศึกษาเพื่อค้นหา", Toast.LENGTH_SHORT).show();
                return;
            }

            // Show progress bar
            loadingProgressBar.setVisibility(View.VISIBLE);
            resultTextView.setText(""); // Clear previous results

            // Simulate a network request or heavy task on a new thread
            new Thread(() -> {
                try {
                    // Simulate a 2-second delay for loading data
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Update UI on the main thread after the delay
                runOnUiThread(() -> {
                    loadingProgressBar.setVisibility(View.GONE);
                    resultTextView.setText("ไม่พบข้อมูล");
                });
            }).start();
        });

        // Set click listener for back button
        backButton.setOnClickListener(v -> finish());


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