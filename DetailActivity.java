package com.bakidu.animaldictionary;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Hide ActionBar as we use custom header
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        ImageView btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        String animalName = getIntent().getStringExtra("ANIMAL_NAME");
        Animal animal = null;

        if (animalName != null) {
            for (Animal a : AnimalRepository.getAnimals()) {
                if (a.getName().equals(animalName)) {
                    animal = a;
                    break;
                }
            }
        }

        if (animal != null) {
            // Hide placeholder and show content
            findViewById(R.id.tvPlaceholder).setVisibility(View.GONE);
            
            ImageView ivDetailImage = findViewById(R.id.ivDetailImage);
            TextView tvDetailName = findViewById(R.id.tvDetailName);
            TextView tvDetailSpecies = findViewById(R.id.tvDetailSpecies);
            TextView tvDetailHabit = findViewById(R.id.tvDetailHabit);
            TextView tvDetailFood = findViewById(R.id.tvDetailFood);
            TextView tvDetailLifespan = findViewById(R.id.tvDetailLifespan);

            ivDetailImage.setVisibility(View.VISIBLE);
            tvDetailName.setVisibility(View.VISIBLE);
            tvDetailSpecies.setVisibility(View.VISIBLE);
            tvDetailHabit.setVisibility(View.VISIBLE);
            tvDetailFood.setVisibility(View.VISIBLE);
            tvDetailLifespan.setVisibility(View.VISIBLE);

            tvDetailName.setText(animal.getName());
            tvDetailSpecies.setText(animal.getSpecies());
            tvDetailHabit.setText("Habit: " + animal.getHabit());
            tvDetailFood.setText("Food: " + animal.getFood());
            tvDetailLifespan.setText("Lifespan: " + animal.getLifespan());

            String imageUrl = "https://loremflickr.com/600/400/" + animal.getImageKeyword().replace(" ", ",");
            Glide.with(this)
                    .load(imageUrl)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .into(ivDetailImage);
        }
    }
}