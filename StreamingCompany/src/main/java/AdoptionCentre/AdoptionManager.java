/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdoptionCentre;

/**
 *
 * @author lab_services_student
 */


import AdoptionCentre.Adopter;
import AdoptionCentre.Animal;
import AdoptionCentre.Cat;
import AdoptionCentre.Dog;
import java.util.ArrayList;

public class AdoptionManager {
    private ArrayList<Adopter> adopters = new ArrayList<>();

    public void addAdopter(Adopter adopter) {//adds a new adopter
        adopters.add(adopter);
    }

    public Adopter findAdopterByName(String name) { //search for an adopter using their name
        for (Adopter adopter : adopters) {
            if (adopter.getName().equalsIgnoreCase(name)) {
                return adopter;
            }
        }
        return null;
    }

    public Adopter findAdopterById(int id) { //method to search for adopter using their ID
        for (Adopter adopter : adopters) {
            if (adopter.getAdopterId() == id) {
                return adopter;
            }
        }
        return null;
    }

    public ArrayList<Animal> findMatchesForAdopter(Adopter adopter, ArrayList<Animal> animals) { //Method to fing matches  between adopters and pets
        ArrayList<Animal> matches = new ArrayList<>();

        for (Animal animal : animals) {
            if (animal.isAdopted()) continue;

            // Match animal type or accept "Any"
            if (!adopter.getPreferredAnimalType().equalsIgnoreCase("Any")) {
                if (adopter.getPreferredAnimalType().equalsIgnoreCase("Cat") && !(animal instanceof Cat)) {
                    continue;
                }
                if (adopter.getPreferredAnimalType().equalsIgnoreCase("Dog") && !(animal instanceof Dog)) {
                    continue;
                }
            }

            // Match age or accept "Any"
            if (!adopter.getPreferredAge().equals("Any") &&
                !animal.getAge().equals(adopter.getPreferredAge())) {
                continue;
            }

            // Additional matching for Cat
            if (animal instanceof Cat) {
                Cat cat = (Cat) animal;

                if (!adopter.getPreferredShedding().equalsIgnoreCase("Any") &&
                    !cat.getSheddingLevel().equalsIgnoreCase(adopter.getPreferredShedding())) {
                    continue;
                }

                if (!adopter.getPreferredIndoor().equalsIgnoreCase("Any")) {
                    boolean preferredIndoor = adopter.getPreferredIndoor().equalsIgnoreCase("Yes");
                    if (cat.isIndoorOnly() != preferredIndoor) {
                        continue;
                    }
                }

                if (!adopter.getPreferredNeutered().equalsIgnoreCase("Any")) {
                    boolean preferredNeutered = adopter.getPreferredNeutered().equalsIgnoreCase("Yes");
                    if (cat.isNeutered() != preferredNeutered) {
                        continue;
                    }
                }

                if (!adopter.getPreferredHypoallergenic().equalsIgnoreCase("Any")) {
                    boolean preferredHypo = adopter.getPreferredHypoallergenic().equalsIgnoreCase("Yes");
                    if (cat.isHypoallergenic() != preferredHypo) {
                        continue;
                    }
                }
            }

            // Additional matching for Dog
            if (animal instanceof Dog) {
                Dog dog = (Dog) animal;

                if (!adopter.getPreferredSize().equalsIgnoreCase("Any") &&
                    !dog.getSize().equalsIgnoreCase(adopter.getPreferredSize())) {
                    continue;
                }

                if (!adopter.getPreferredEnergyLevel().equalsIgnoreCase("Any") &&
                    !dog.getEnergyLevel().equalsIgnoreCase(adopter.getPreferredEnergyLevel())) {
                    continue;
                }

                if (!adopter.getPreferredNeutered().equalsIgnoreCase("Any")) {
                    boolean preferredNeutered = adopter.getPreferredNeutered().equalsIgnoreCase("Yes");
                    if (dog.isNeutered() != preferredNeutered) {
                        continue;
                    }
                }

                if (!adopter.getPreferredHypoallergenic().equalsIgnoreCase("Any")) {
                    boolean preferredHypo = adopter.getPreferredHypoallergenic().equalsIgnoreCase("Yes");
                    if (dog.isHypoallergenic() != preferredHypo) {
                        continue;
                    }
                }
            }

            matches.add(animal);
        }

        return matches;
    }
}
