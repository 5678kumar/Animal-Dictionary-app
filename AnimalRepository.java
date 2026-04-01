package com.bakidu.animaldictionary;

// AnimalRepository.java
import java.util.Arrays;
import java.util.List;

public class AnimalRepository {

    public static List<Animal> getAnimals() {
        return Arrays.asList(
                new Animal("A","Alligator","Alligator mississippiensis","Diurnal","Carnivore – fish, birds, mammals","35–50 years","alligator"),
                new Animal("B","Brown Bear","Ursus arctos","Crepuscular","Omnivore – berries, fish, insects","20–25 years","brown bear"),
                new Animal("C","Cheetah","Acinonyx jubatus","Diurnal","Carnivore – gazelle, hare","10–12 years","cheetah"),
                new Animal("D","Dolphin","Delphinus delphis","Diurnal","Carnivore – fish, squid","20–30 years","dolphin"),
                new Animal("E","Elephant","Loxodonta africana","Diurnal","Herbivore – grasses, leaves, bark","60–70 years","elephant"),
                new Animal("F","Flamingo","Phoenicopterus roseus","Diurnal","Omnivore – algae, crustaceans","25–30 years","flamingo"),
                new Animal("G","Gorilla","Gorilla beringei","Diurnal","Herbivore – fruits, leaves, stems","35–40 years","gorilla"),
                new Animal("H","Humpback Whale","Megaptera novaeangliae","Diurnal","Carnivore – krill, small fish","45–100 years","whale"),
                new Animal("I","Impala","Aepyceros melampus","Crepuscular","Herbivore – grasses, leaves","12–15 years","impala"),
                new Animal("J","Jaguar","Panthera onca","Nocturnal","Carnivore – deer, capybara, fish","12–15 years","jaguar"),
                new Animal("K","Koala","Phascolarctos cinereus","Nocturnal","Herbivore – eucalyptus leaves","13–18 years","koala"),
                new Animal("L","Lion","Panthera leo","Crepuscular","Carnivore – zebra, wildebeest","10–14 years","lion"),
                new Animal("M","Manta Ray","Mobula birostris","Diurnal","Carnivore – plankton, krill","40–50 years","manta ray"),
                new Animal("N","Narwhal","Monodon monoceros","Diurnal","Carnivore – squid, fish, shrimp","50 years","narwhal"),
                new Animal("O","Orangutan","Pongo pygmaeus","Diurnal","Omnivore – fruits, bark, insects","35–45 years","orangutan"),
                new Animal("P","Polar Bear","Ursus maritimus","Diurnal","Carnivore – seals, fish","20–25 years","polar bear"),
                new Animal("Q","Quokka","Setonix brachyurus","Nocturnal","Herbivore – leaves, grass, roots","10 years","quokka"),
                new Animal("R","Red Fox","Vulpes vulpes","Crepuscular","Omnivore – rodents, berries, birds","2–5 years","red fox"),
                new Animal("S","Snow Leopard","Panthera uncia","Crepuscular","Carnivore – ibex, deer, bharal","15–18 years","snow leopard"),
                new Animal("T","Tiger","Panthera tigris","Nocturnal","Carnivore – deer, wild boar","10–15 years","tiger"),
                new Animal("U","Uakari","Cacajao calvus","Diurnal","Omnivore – seeds, fruits, insects","15–20 years","uakari monkey"),
                new Animal("V","Vampire Bat","Desmodus rotundus","Nocturnal","Carnivore – blood of mammals","9–12 years","bat"),
                new Animal("W","Wolf","Canis lupus","Social","Carnivore – elk, deer, rabbits","6–8 years","wolf"),
                new Animal("X","X-ray Tetra","Pristella maxillaris","Social","Omnivore – insects, worms","5 years","tetra fish aquarium"),
                new Animal("Y","Yak","Bos grunniens","Diurnal","Herbivore – grasses, mosses, lichens","20–25 years","yak"),
                new Animal("Z","Zebra","Equus quagga","Diurnal","Herbivore – grasses, leaves, bark","20–25 years","zebra")
        );
    }
}