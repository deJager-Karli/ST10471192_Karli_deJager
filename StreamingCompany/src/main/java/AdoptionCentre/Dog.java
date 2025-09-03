/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdoptionCentre;

import AdoptionCentre.Animal;

/**
 *
 * @author lab_services_student
 */




public class Dog extends Animal {
    private boolean isNeutered;
    private boolean hypoallergenic;
    private String energyLevel;
    private String size;

    public Dog(String name, String age, String breed, boolean adopted, int friendlinessLevel,
               boolean isNeutered, boolean hypoallergenic, String energyLevel, String size) { //constructor
        super(name, age, breed, adopted, friendlinessLevel);
        this.isNeutered = isNeutered;
        this.hypoallergenic = hypoallergenic;
        this.energyLevel = energyLevel;
        this.size = size;
    }

    public boolean isNeutered() { //returns if the cat is neutered or not
        return isNeutered;
    }

    public boolean isHypoallergenic() { //returns if dog is hypoallergenic or not
        return hypoallergenic;
    }

    public String getEnergyLevel() { //returns the dogs energy level
        return energyLevel;
    }

    public String getSize() { //returns the size of the dog
        return size;
    }

    public void setNeutered(boolean neutered) { //sets if the dog is neutered or not
        this.isNeutered = neutered;
    }

    public void setHypoallergenic(boolean hypoallergenic) { //sets if the dog is hypoallergenic or not
        this.hypoallergenic = hypoallergenic;
    }

    public void setEnergyLevel(String energyLevel) { //sets the energy level of the dog
        this.energyLevel = energyLevel;
    }

    public void setSize(String size) { //sets the size of the dog
        this.size = size;
    }

    @Override
    public String toString() { //prints out the details of the dog
        return super.toString() + "\n" +
               "Size: " + size + "\n" +
               "Energy Level: " + energyLevel + "\n" +
               "Neutered: " + (isNeutered ? "Yes" : "No") + "\n" +
               "Hypoallergenic: " + (hypoallergenic ? "Yes" : "No");
    }
}
