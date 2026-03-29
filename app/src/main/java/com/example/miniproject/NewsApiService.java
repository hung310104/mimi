package com.example.miniproject;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface NewsApiService {
    @GET("news_endpoint") // Giả sử endpoint là news_endpoint
    Call<List<News>> getNews();
}