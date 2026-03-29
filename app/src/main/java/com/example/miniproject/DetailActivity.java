package com.example.miniproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import java.util.concurrent.Executors;

public class DetailActivity extends AppCompatActivity {
    private ImageView imageView;
    private TextView titleView, descriptionView, contentView;
    private Button btnSave;
    private News news;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        imageView = findViewById(R.id.detail_image);
        titleView = findViewById(R.id.detail_title);
        descriptionView = findViewById(R.id.detail_description);
        contentView = findViewById(R.id.detail_content);
        btnSave = findViewById(R.id.btn_save);

        news = (News) getIntent().getSerializableExtra("news");

        if (news != null) {
            titleView.setText(news.getTitle());
            descriptionView.setText(news.getDescription());
            contentView.setText(news.getContent());
            Glide.with(this).load(news.getImageUrl()).into(imageView);
        }

        btnSave.setOnClickListener(v -> {
            Executors.newSingleThreadExecutor().execute(() -> {
                NewsDatabase.getInstance(this).newsDao().insert(news);
                runOnUiThread(() -> Toast.makeText(this, "Đã lưu tin!", Toast.LENGTH_SHORT).show());
            });
        });
    }
}