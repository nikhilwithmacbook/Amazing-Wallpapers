package com.nikhil.amazingwallpapers;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Adapter extends RecyclerView.Adapter<CustomViewHolder> {
    private Context context;
    private ArrayList<ImageModel> dataset;
    public Adapter(Context context, ArrayList<ImageModel> dataset){
        this.context = context;
        this.dataset = dataset;
    }

    @NonNull
    @Override
    public CustomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new CustomViewHolder(LayoutInflater.from(context).inflate(R.layout.item,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull CustomViewHolder holder, int position) {
        Picasso.get().load(dataset.get(holder.getAdapterPosition()).getSrc().getPortrait()).into(holder.imgWallpaper);
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(context,FullScreenActivity.class);
                intent.putExtra("url",dataset.get(holder.getAdapterPosition()).getSrc().getPortrait());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return dataset.size();
    }
}
