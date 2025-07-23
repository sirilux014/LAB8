package com.example.lab3;

import java.util.List;
import retrofit2.http.GET;
import retrofit2.Call;


    public interface ApiService {
        @GET("posts")
            // Endpoint
        Call<List<TextNote>> getTextNote();
    }

