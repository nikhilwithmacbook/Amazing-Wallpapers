package com.nikhil.amazingwallpapers;

import androidx.annotation.ArrayRes;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;

import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Toast;

import com.nikhil.amazingwallpapers.databinding.ActivityMainBinding;

import java.util.ArrayList;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private int page;
    private ActivityMainBinding binding;
    private ArrayList<ImageModel> data;
    private Adapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);



        page = 1;

        data = new ArrayList<>();
        adapter = new Adapter(this,data);
        binding.recyclerView.setLayoutManager(new GridLayoutManager(this,2));
        binding.recyclerView.setAdapter(adapter);

        getImages();

        binding.nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
            @Override
            public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                if (scrollY == v.getChildAt(0).getMeasuredHeight() - v.getMeasuredHeight()){
                    ++page;
                    getImages();
                }
            }
        });

        binding.edtSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (binding.edtSearch.getText().toString().isEmpty() || binding.edtSearch.getText().toString().trim().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please enter something !", Toast.LENGTH_SHORT).show();
                }else {
                    data.clear();
                    page = 1;
                    getSearchImages(binding.edtSearch.getText().toString());
                }
            }
        });

        binding.btnGaming.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    data.clear();
                    page = 1;
                    getSearchImages("gaming");
            }
        });

        binding.btnTrending.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    data.clear();
                    page = 1;
                    getSearchImages("trending");
            }
        });

        binding.btnNature.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    data.clear();
                    page = 1;
                    getSearchImages("nature");
            }
        });

        binding.btnCar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                    data.clear();
                    page = 1;
                    getSearchImages("car");
            }
        });

    }

    private void getSearchImages(String query){
        RetrofitInstance.getApi().getSearchImages(query,page,80).enqueue(new Callback<SearchModel>() {
            @Override
            public void onResponse(Call<SearchModel> call, Response<SearchModel> response) {
                data.addAll(response.body().getPhotos());
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<SearchModel> call, Throwable t) {

            }
        });
    }

    private void getImages(){
        RetrofitInstance.getApi().getImages(page,80).enqueue(new Callback<SearchModel>() {
            @Override
            public void onResponse(Call<SearchModel> call, Response<SearchModel> response) {
                data.addAll(response.body().getPhotos());
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<SearchModel> call, Throwable t) {

            }
        });
    }


}