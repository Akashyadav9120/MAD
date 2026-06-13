package com.example.ngoapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NGOAdapter extends RecyclerView.Adapter<NGOAdapter.ViewHolder> {

    private List<NGO> ngoList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(NGO ngo);
    }

    public NGOAdapter(List<NGO> ngoList, OnItemClickListener listener) {
        this.ngoList = ngoList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ngo, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NGO ngo = ngoList.get(position);
        holder.nameTextView.setText(ngo.getName());
        holder.descriptionTextView.setText(ngo.getDescription());
        holder.imageView.setImageResource(ngo.getImageResourceId());
        holder.itemView.setOnClickListener(v -> listener.onItemClick(ngo));
    }

    @Override
    public int getItemCount() {
        return ngoList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView nameTextView;
        TextView descriptionTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ngoImage);
            nameTextView = itemView.findViewById(R.id.ngoName);
            descriptionTextView = itemView.findViewById(R.id.ngoDescription);
        }
    }
}
