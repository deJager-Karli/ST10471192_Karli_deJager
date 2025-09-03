/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdoptionCentre;

/**
 *
 * @author lab_services_student
 */


public class Adopter { ///All the different Attributes of adopters
    private static int nextId = 1;
    private int adopterId;
    private String name;
    private String preferredAnimalType; 
    private String preferredAge;
    private String preferredShedding;
    private String preferredIndoor;
    private String preferredNeutered;
    private String preferredHypoallergenic;
    private String preferredSize;
    private String preferredEnergyLevel;

    public Adopter(String name, String preferredAnimalType, String preferredAge, String preferredShedding, //The constructor for the Adopter Class
                   String preferredIndoor, String preferredNeutered, String preferredHypoallergenic,
                   String preferredSize, String preferredEnergyLevel) {
        this.adopterId = nextId++;
        this.name = name;
        this.preferredAnimalType = preferredAnimalType;
        this.preferredAge = preferredAge;
        this.preferredShedding = preferredShedding;
        this.preferredIndoor = preferredIndoor;
        this.preferredNeutered = preferredNeutered;
        this.preferredHypoallergenic = preferredHypoallergenic;
        this.preferredSize = preferredSize;
        this.preferredEnergyLevel = preferredEnergyLevel;
    }

    public int getAdopterId() { //getter for the adopters ID
        return adopterId;
    }

    public String getName() { //Getter for the adopters name
        return name;
    }

    public String getPreferredAnimalType() { //Getter for the Preffered Animal Type the adopter chose
        return preferredAnimalType;
    }

    public String getPreferredAge() { //getter for the preffered age the adopter wants
        return preferredAge;
    }

    public String getPreferredShedding() { //getter for the prefered shedding level the adopter wants
        return preferredShedding;
    }

    public String getPreferredIndoor() { //getterfor if the adopter prefers an inside or outside pet
        return preferredIndoor;
    }

    public String getPreferredNeutered() { //getter for the prefrences on if the animal is neutered or not.
        return preferredNeutered;
    }

    public String getPreferredHypoallergenic() { //getter for if the adopter wants a hypoalergenic pet.
        return preferredHypoallergenic;
    }

    public String getPreferredSize() { //gets the size the adopter prefers.
        return preferredSize;
    }

    public String getPreferredEnergyLevel() { //gets the energy level the adopter prefers
        return preferredEnergyLevel;
    }

    @Override
    public String toString() { //Prints out the adopter info.
        return "Adopter ID: " + adopterId + "\n" +
               "Name: " + name + "\n" +
               "Preferred Animal: " + preferredAnimalType + "\n" +
               "Preferred Age: " + preferredAge + "\n" +
               "Preferred Shedding: " + preferredShedding + "\n" +
               "Preferred Indoor Only: " + preferredIndoor + "\n" +
               "Preferred Neutered: " + preferredNeutered + "\n" +
               "Preferred Hypoallergenic: " + preferredHypoallergenic + "\n" +
               "Preferred Size: " + preferredSize + "\n" +
               "Preferred Energy Level: " + preferredEnergyLevel;
    }
}

