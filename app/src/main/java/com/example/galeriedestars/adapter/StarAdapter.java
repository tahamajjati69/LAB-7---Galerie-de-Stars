package com.example.galeriedestars.adapter;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.galeriedestars.R;
import com.example.galeriedestars.beans.Star;
import com.example.galeriedestars.service.StarService;

import java.util.ArrayList;
import java.util.List;
import java.util.zip.Inflater;

import de.hdodenhof.circleimageview.CircleImageView;

public class StarAdapter extends RecyclerView.Adapter<StarAdapter.StarViewHolder> implements Filterable {

    private List<Star> stars;          // original list
    private List<Star> starsFiltre;    // filtered list
    private Context context;
    private NewFilter mfilter;

    public StarAdapter(Context context, List<Star> stars){
        this.context = context;
        this.stars = stars;
        this.starsFiltre = new ArrayList<>(stars); // initially show all
        mfilter = new NewFilter(); // initialize filter here
    }

    @NonNull
    @Override
    public StarViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.star_item,parent,false);
        final StarViewHolder holder = new StarViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull StarViewHolder holder, int position) {
        Star s = starsFiltre.get(position); // use filtered list
        holder.name.setText(s.getName());
        holder.rating.setRating(s.getRating());
        Glide.with(context).load(s.getImg()).into(holder.img);

        holder.itemView.setOnClickListener(v -> {

            View popup = LayoutInflater.from(context)
                    .inflate(R.layout.star_edit_item, null, false);

            ImageView img = popup.findViewById(R.id.img);
            RatingBar bar = popup.findViewById(R.id.ratingBar);
            TextView idss = popup.findViewById(R.id.idss);

            Glide.with(context)
                    .load(s.getImg())
                    .placeholder(R.drawable.star) // default image
                    .override(200, 200)
                    .into(img);
            bar.setRating(s.getRating());
            idss.setText(String.valueOf(s.getId()));

            new AlertDialog.Builder(context)
                    .setTitle("Notez :")
                    .setView(popup)
                    .setPositiveButton("Valider", (dialog, which) -> {
                        s.setRating(bar.getRating());
                        StarService.getInstance().update(s);
                        notifyDataSetChanged();
                    })
                    .setNegativeButton("Annuler", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return starsFiltre.size(); // filtered count
    }

    @Override
    public Filter getFilter() {
        return mfilter;
    }

    static class StarViewHolder extends RecyclerView.ViewHolder{
        CircleImageView img;
        TextView name;
        RatingBar rating;

        StarViewHolder(View itemView){
            super(itemView);
            img = itemView.findViewById(R.id.img_start);
            name = itemView.findViewById(R.id.tv_name);
            rating = itemView.findViewById(R.id.rating);
        }
    }

    // Inner filter class
    private class NewFilter extends Filter {

        @Override
        protected FilterResults performFiltering(CharSequence constraint) {
            List<Star> filtered = new ArrayList<>();
            if (constraint == null || constraint.length() == 0){
                filtered.addAll(stars);
            } else {
                String pattern = constraint.toString().toLowerCase().trim();
                for (Star s : stars){
                    if (s.getName().toLowerCase().contains(pattern)){ // use contains for more flexible search
                        filtered.add(s);
                    }
                }
            }

            FilterResults results = new FilterResults();
            results.values = filtered;
            return results;
        }

        @Override
        protected void publishResults(CharSequence constraint, FilterResults results) {
            starsFiltre.clear();
            starsFiltre.addAll((List<Star>) results.values);
            notifyDataSetChanged();
        }
    }
}
