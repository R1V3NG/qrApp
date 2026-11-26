package com.example.qrapp;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_TITLE = "title";
    public static final String EXTRA_IMAGE = "image";
    public static final String EXTRA_TEXT = "text";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        ImageView imageView = findViewById(R.id.imageResult);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvText = findViewById(R.id.tvText);

        int titleRes = getIntent().getIntExtra(EXTRA_TITLE, 0);
        int imageRes = getIntent().getIntExtra(EXTRA_IMAGE, 0);
        int textRes = getIntent().getIntExtra(EXTRA_TEXT, 0);

        if (titleRes != 0) {
            tvTitle.setText(titleRes);
        }
        if (imageRes != 0) {
            imageView.setImageResource(imageRes);
        }
        if (textRes != 0) {
            tvText.setText(textRes);
        }

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}
