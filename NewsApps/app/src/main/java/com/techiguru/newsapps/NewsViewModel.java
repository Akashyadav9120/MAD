package com.techiguru.newsapps;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class NewsViewModel extends ViewModel {

    // LiveData containers to hold the UI state securely
    private final MutableLiveData<List<Article>> articles = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isLoading = new MutableLiveData<>();

    // Expose read-only LiveData to the Activity/View
    public LiveData<List<Article>> getArticles() { return articles; }
    public LiveData<String> getErrorMessage() { return errorMessage; }
    public LiveData<Boolean> getIsLoading() { return isLoading; }

    // Method to fetch data from the network layer
    public void fetchTopHeadlines(String apiKey) {
        isLoading.setValue(true);

        NewsApiService apiService = RetrofitClient.getApiService();
        Call<NewsResponse> call = apiService.getTopHeadlines("us", apiKey);

        call.enqueue(new Callback<NewsResponse>() {
            @Override
            public void onResponse(Call<NewsResponse> call, Response<NewsResponse> response) {
                isLoading.setValue(false);
                if (response.isSuccessful() && response.body() != null) {
                    // Update our data state
                    articles.setValue(response.body().getArticles());
                } else {
                    errorMessage.setValue("Failed to retrieve news: " + response.message());
                }
            }

            @Override
            public void onFailure(Call<NewsResponse> call, Throwable t) {
                isLoading.setValue(false);
                errorMessage.setValue("Network Error: " + t.getLocalizedMessage());
            }
        });
    }
}