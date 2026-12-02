package com.nikhil.amazingwallpapers;

import static com.nikhil.amazingwallpapers.RetrofitInstance.API_KEY;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

public interface ApiInterface {

    @Headers("Authorization: "+API_KEY)
    @GET("curated")
    Call<SearchModel> getImages(
        @Query("page") int page,
        @Query("per_page") int per_page
    );

    @Headers("Authorization: "+API_KEY)
    @GET("search")
    Call<SearchModel> getSearchImages(
            @Query("query") String query,
            @Query("page") int page,
            @Query("per_page") int per_page
    );

}
