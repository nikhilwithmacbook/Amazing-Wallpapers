package com.nikhil.amazingwallpapers;

import android.view.View;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

public class CustomViewHolder extends RecyclerView.ViewHolder {

    ImageView imgWallpaper;
    CardView cardView;

    public CustomViewHolder(@NonNull View itemView) {
        super(itemView);
        imgWallpaper = itemView.findViewById(R.id.imgWallpaper);
        cardView = itemView.findViewById(R.id.card);
    }
}
