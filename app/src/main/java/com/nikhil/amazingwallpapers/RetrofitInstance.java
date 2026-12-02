package com.nikhil.amazingwallpapers;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitInstance {
    public static final String API_KEY = "563492ad6f917000010000018bc6c7e103ae43e9ad68d6c152ff4105";
    public static String BASE_URL = "https://api.pexels.com/v1/";
    private static Retrofit retrofit = null;
    public static ApiInterface getApi(){
        if (retrofit == null){
            retrofit = new Retrofit.Builder().baseUrl(BASE_URL).addConverterFactory(GsonConverterFactory.create()).build();
        }
        return retrofit.create(ApiInterface.class);
    }
}
