package com.nikhil.amazingwallpapers;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.AppCompatButton;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.Toast;

import com.nikhil.amazingwallpapers.databinding.ActivityFullScreenBinding;
import com.squareup.picasso.Picasso;

import java.io.File;
import java.io.IOException;

public class FullScreenActivity extends AppCompatActivity {

    private ActivityFullScreenBinding binding;
    private String url;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityFullScreenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getSupportActionBar().hide();
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS, WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN);
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        url = getIntent().getStringExtra("url");

        Picasso.get().load(url).into(binding.img);

        binding.btnSetWallPaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                try {

                    WallpaperManager wallpaperManager = WallpaperManager.getInstance(getApplicationContext());
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) binding.img.getDrawable();
                    Bitmap bitmap = bitmapDrawable.getBitmap();
                    wallpaperManager.setBitmap(bitmap);
                    Toast.makeText(FullScreenActivity.this, "WallPaper Set Successfully !", Toast.LENGTH_SHORT).show();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });

        binding.btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                View layout = LayoutInflater.from(FullScreenActivity.this).inflate(R.layout.alert,null,false);
                AlertDialog alertDialog  = new AlertDialog.Builder(FullScreenActivity.this).create();
                alertDialog.setView(layout);
                alertDialog.show();

                EditText edtShareFileName = layout.findViewById(R.id.edtShareFileName);
                AppCompatButton btnShareWallPaper = layout.findViewById(R.id.btnShareWallPaper);

                btnShareWallPaper.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if (edtShareFileName.getText().toString().isEmpty() || edtShareFileName.getText().toString().trim().isEmpty()){
                            Toast.makeText(FullScreenActivity.this, "Please enter File name that you want to Share !", Toast.LENGTH_SHORT).show();
                        }else {
                            BitmapDrawable bitmapDrawable = (BitmapDrawable) binding.img.getDrawable();
                            Bitmap bitmap = bitmapDrawable.getBitmap();
                            String bitmapPath = MediaStore.Images.Media.insertImage(getContentResolver(),bitmap,edtShareFileName.getText().toString(),null);
                            Uri uri = Uri.parse(bitmapPath);
                            Intent intent = new Intent(Intent.ACTION_SEND);
                            intent.setType("image/*");
                            intent.putExtra(Intent.EXTRA_STREAM,uri);
                            startActivity(Intent.createChooser(intent,"Share WallPaper !"));
                        }
                    }
                });

            }
        });

        binding.btnDownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                    View layout = LayoutInflater.from(FullScreenActivity.this).inflate(R.layout.alert_dialog,null,false);
                    AlertDialog alertDialog  = new AlertDialog.Builder(FullScreenActivity.this).create();
                    alertDialog.setView(layout);
                    alertDialog.show();

                    EditText edtFileName = layout.findViewById(R.id.edtFileName);
                    AppCompatButton btnDownloadWallPaper = layout.findViewById(R.id.btnDownloadWallPaper);

                    btnDownloadWallPaper.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {

                            if(edtFileName.getText().toString().isEmpty() || edtFileName.getText().toString().trim().isEmpty()){
                                Toast.makeText(FullScreenActivity.this, "Please enter File name !", Toast.LENGTH_SHORT).show();
                            }else {
                                try {

                                    DownloadManager downloadManager = (DownloadManager) getSystemService(Context.DOWNLOAD_SERVICE);

                                    Uri uri = Uri.parse(url);

                                    DownloadManager.Request request = new DownloadManager.Request(uri);

                                    request.setAllowedNetworkTypes(DownloadManager.Request.NETWORK_MOBILE | DownloadManager.Request.NETWORK_WIFI)
                                            .setAllowedOverRoaming(false)
                                            .setTitle(edtFileName.getText().toString())
                                            .setMimeType("image/jpeg")
                                            .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                                            .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS,
                                                    File.separator+edtFileName.getText().toString()+".jpeg");


                                    downloadManager.enqueue(request);

                                    Toast.makeText(FullScreenActivity.this, "Downloading Completed !", Toast.LENGTH_SHORT).show();

                                    alertDialog.dismiss();

                                }catch (Exception e){

                                    e.printStackTrace();

                                }
                            }

                        }
                    });

            }
        });

    }
}