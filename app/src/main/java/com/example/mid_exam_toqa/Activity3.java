package com.example.mid_exam_toqa;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mid_exam_toqa.databinding.Activity3Binding;

public class Activity3 extends AppCompatActivity {

    private static final String TAG = "Lifecycle_Activity3";
    private static final String KEY_TITLE = "key_title";
    private static final String KEY_ARTIST_YEAR = "key_artist_year";
    private static final String KEY_URL = "key_url";

    private Activity3Binding binding3;
    private String title;
    private String artistYear;
    private String websiteUrl;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");

        EdgeToEdge.enable(this);
        binding3 = Activity3Binding.inflate(getLayoutInflater());
        setContentView(binding3.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding3.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        if (savedInstanceState != null) {
            title = savedInstanceState.getString(KEY_TITLE);
            artistYear = savedInstanceState.getString(KEY_ARTIST_YEAR);
            websiteUrl = savedInstanceState.getString(KEY_URL);
            Log.d(TAG, "onCreate: Restored Activity3 state");
        } else {
            Intent intent = getIntent();
            title = intent.getStringExtra(MainActivity.EXTRA_TITLE);
            artistYear = intent.getStringExtra(MainActivity.EXTRA_ARTIST_YEAR);
            websiteUrl = intent.getStringExtra(MainActivity.EXTRA_URL);
        }

        String detailsText = "Title: " + (title != null ? title : "")
                + "\nArtist & Year: " + (artistYear != null ? artistYear : "");
        binding3.text6.setText(detailsText);

        binding3.btnNext.setOnClickListener(v -> {
            if (websiteUrl != null && !websiteUrl.trim().isEmpty()) {
                String cleanUrl = websiteUrl.trim();
                if (!cleanUrl.startsWith("http://") && !cleanUrl.startsWith("https://")) {
                    cleanUrl = "https://" + cleanUrl;
                }

                Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(cleanUrl));
                try {
                    startActivity(browserIntent);
                } catch (Exception e) {
                    Toast.makeText(this, "No browser available to open the link", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Link is not available", Toast.LENGTH_SHORT).show();
            }
        });

        binding3.btnPrevious.setOnClickListener(v -> finish());
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_TITLE, title);
        outState.putString(KEY_ARTIST_YEAR, artistYear);
        outState.putString(KEY_URL, websiteUrl);
        Log.d(TAG, "onSaveInstanceState");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }
}