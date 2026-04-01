package com.bakidu.animaldictionary;

// Animal.java
public class Animal {
    private String letter, name, species, habit, food, lifespan, imageKeyword;

    public Animal(String letter, String name, String species,
                  String habit, String food, String lifespan, String imageKeyword) {
        this.letter = letter;
        this.name = name;
        this.species = species;
        this.habit = habit;
        this.food = food;
        this.lifespan = lifespan;
        this.imageKeyword = imageKeyword;
    }

    public String getLetter()       { return letter; }
    public String getName()         { return name; }
    public String getSpecies()      { return species; }
    public String getHabit()        { return habit; }
    public String getFood()         { return food; }
    public String getLifespan()     { return lifespan; }
    public String getImageKeyword() { return imageKeyword; }
}