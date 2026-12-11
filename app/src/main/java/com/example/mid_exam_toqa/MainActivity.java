package com.example.mid_exam_toqa;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.mid_exam_toqa.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle_MainActivity";
    private static final String KEY_ARTWORK_COUNT = "artwork_count";

    public static final String EXTRA_TITLE = "com.example.mid_exam_toqa.EXTRA_TITLE";
    public static final String EXTRA_ARTIST_YEAR = "com.example.mid_exam_toqa.EXTRA_ARTIST_YEAR";
    public static final String EXTRA_URL = "com.example.mid_exam_toqa.EXTRA_URL";


    private ActivityMainBinding mainBinding;
    private int artworkCount = 0;

    private int[] images;
    private String[] titles;
    private String[] artistYears;
    private String[] urls;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");

        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initArtworks();

        if (savedInstanceState != null) {
            artworkCount = savedInstanceState.getInt(KEY_ARTWORK_COUNT, 0);
            Log.d(TAG, "onCreate: Restored artworkCount = " + artworkCount);
        }

        updateGallery();

        mainBinding.btnNext.setOnClickListener(v -> {
            if (artworkCount < titles.length - 1) {
                artworkCount++;
                updateGallery();
            }
        });

        mainBinding.btnPrevious.setOnClickListener(v -> {
            if (artworkCount > 0) {
                artworkCount--;
                updateGallery();
            }
        });

        mainBinding.image1.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, Activity3.class);
            intent.putExtra(EXTRA_TITLE, titles[artworkCount]);
            intent.putExtra(EXTRA_ARTIST_YEAR, artistYears[artworkCount]);
            intent.putExtra(EXTRA_URL, urls[artworkCount]);


            startActivity(intent);
        });
    }

    private void initArtworks() {
        images = new int[]{
                R.drawable.image1,
                R.drawable.image2,
                R.drawable.image3,
                R.drawable.image4,
                R.drawable.image5,
                R.drawable.image6
        };

        titles = new String[]{
                getString(R.string.text1_0),
                getString(R.string.text2_0),
                getString(R.string.text3_0),
                getString(R.string.text4_0),
                getString(R.string.text5_0),
                getString(R.string.text6_0)
        };

        artistYears = new String[]{
                getString(R.string.text1_1),
                getString(R.string.text2_1),
                getString(R.string.text3_1),
                getString(R.string.text4_1),
                getString(R.string.text5_1),
                getString(R.string.text6_1)
        };

        urls = new String[]{
                getString(R.string.text1),
                getString(R.string.text2),
                getString(R.string.text3),
                getString(R.string.text4),
                getString(R.string.text5),
                getString(R.string.text6)
        };
    }

    private void updateGallery() {
        mainBinding.image1.setImageResource(images[artworkCount]);
        mainBinding.text10.setText(titles[artworkCount]);
        mainBinding.text11.setText(artistYears[artworkCount]);
        mainBinding.text6.setText((artworkCount + 1) + "/" + titles.length);

        int brownColor = androidx.core.content.ContextCompat.getColor(this, R.color.btn_next);
        int grayColor = androidx.core.content.ContextCompat.getColor(this, R.color.btn_pre);


        if (artworkCount > 0) {
            mainBinding.btnPrevious.setEnabled(true);
            mainBinding.btnPrevious.setBackgroundTintList(android.content.res.ColorStateList.valueOf(brownColor));
        } else {
            mainBinding.btnPrevious.setEnabled(false);
            mainBinding.btnPrevious.setBackgroundTintList(android.content.res.ColorStateList.valueOf(grayColor));
        }


        if (artworkCount < titles.length - 1) {
            mainBinding.btnNext.setEnabled(true);
            mainBinding.btnNext.setBackgroundTintList(android.content.res.ColorStateList.valueOf(brownColor));
        } else {
            mainBinding.btnNext.setEnabled(false);
            mainBinding.btnNext.setBackgroundTintList(android.content.res.ColorStateList.valueOf(grayColor));
        }
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_ARTWORK_COUNT, artworkCount);
        Log.d(TAG, "onSaveInstanceState: Saved artworkCount = " + artworkCount);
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