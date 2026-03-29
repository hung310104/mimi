package com.example.miniproject;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private NewsAdapter adapter;
    private List<News> newsList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new NewsAdapter(this, newsList);
        recyclerView.setAdapter(adapter);

        fetchNews();
    }

    private void fetchNews() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://api.example.com/") // Thay thế bằng URL thực tế
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        NewsApiService apiService = retrofit.create(NewsApiService.class);
        apiService.getNews().enqueue(new Callback<List<News>>() {
            @Override
            public void onResponse(Call<List<News>> call, Response<List<News>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    newsList.addAll(response.body());
                    adapter.notifyDataSetChanged();
                } else {
                    // Nếu lỗi API, có thể load từ Database (Offline mode)
                    loadOfflineNews();
                }
            }

            @Override
            public void onFailure(Call<List<News>> call, Throwable t) {
                // Nếu không có mạng, load từ Database
                loadOfflineNews();
                Toast.makeText(MainActivity.this, "Đang ở chế độ offline", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadOfflineNews() {
        new Thread(() -> {
            List<News> savedNews = NewsDatabase.getInstance(this).newsDao().getAllNews();
            runOnUiThread(() -> {
                newsList.clear();
                newsList.addAll(savedNews);
                adapter.notifyDataSetChanged();
            });
        }).start();
    }
}