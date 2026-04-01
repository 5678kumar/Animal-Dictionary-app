package com.bakidu.animaldictionary;

// AnimalAdapter.java
import android.content.Context;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.*;

public class AnimalAdapter extends RecyclerView.Adapter<AnimalAdapter.ViewHolder> {

    public interface OnAnimalClickListener {
        void onAnimalClick(Animal animal);
    }

    private List<Animal> filteredList;
    private final List<Animal> fullList;
    private final Context context;
    private final OnAnimalClickListener listener;

    public AnimalAdapter(Context context, List<Animal> animals, OnAnimalClickListener listener) {
        this.context = context;
        this.fullList = new ArrayList<>(animals);
        this.filteredList = new ArrayList<>(animals);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_animal, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Animal animal = filteredList.get(position);

        holder.tvLetter.setText(animal.getLetter());
        holder.tvName.setText(animal.getName());
        holder.tvSpecies.setText(animal.getSpecies());
        holder.tvHabit.setText(animal.getHabit());

        // Using loremflickr as source.unsplash.com is deprecated
        String imageUrl = "https://loremflickr.com/200/200/" + animal.getImageKeyword().replace(" ", ",");
        
        Glide.with(context)
             .load(imageUrl)
             .placeholder(android.R.drawable.ic_menu_gallery)
             .error(android.R.drawable.ic_menu_report_image)
             .into(holder.ivAnimal);

        holder.itemView.setOnClickListener(v -> listener.onAnimalClick(animal));
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public void filter(String query) {
        filteredList.clear();
        if (query == null || query.trim().isEmpty()) {
            filteredList.addAll(fullList);
        } else {
            String q = query.toLowerCase();
            for (Animal a : fullList) {
                if (a.getName().toLowerCase().contains(q) ||
                    a.getHabit().toLowerCase().contains(q) ||
                    a.getFood().toLowerCase().contains(q)) {
                    filteredList.add(a);
                }
            }
        }
        notifyDataSetChanged();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvLetter, tvName, tvSpecies, tvHabit;
        ImageView ivAnimal;

        ViewHolder(View itemView) {
            super(itemView);
            tvLetter  = itemView.findViewById(R.id.tvLetter);
            tvName    = itemView.findViewById(R.id.tvName);
            tvSpecies = itemView.findViewById(R.id.tvSpecies);
            tvHabit   = itemView.findViewById(R.id.tvHabit);
            ivAnimal  = itemView.findViewById(R.id.ivAnimal);
        }
    }
}