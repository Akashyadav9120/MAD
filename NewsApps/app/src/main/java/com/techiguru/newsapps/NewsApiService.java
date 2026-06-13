package com.techiguru.newsapps;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface NewsApiService {

    // This defines the endpoint: https://newsapi.org/v2/top-headlines
    @GET("top-headlines")
    Call<NewaResponse> getTopHeadlines(
            @Query("country") String country,
            @Query("apiKey") String apiKey
    );
}