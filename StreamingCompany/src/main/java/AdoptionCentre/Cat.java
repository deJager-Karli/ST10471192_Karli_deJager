/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdoptionCentre;

import AdoptionCentre.Animal;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */




public class Cat extends Animal { //inheritance
    private String sheddingLevel;
    private boolean indoorOnly;
    private boolean isNeutered;
    private boolean hypoallergenic;

    public Cat(String name, String age, String breed, boolean adopted, int friendlinessLevel,
               String sheddingLevel, boolean indoorOnly, boolean isNeutered, boolean hypoallergenic) { //constructor
        super(name, age, breed, adopted, friendlinessLevel);
        this.sheddingLevel = sheddingLevel;
        this.indoorOnly = indoorOnly;
        this.isNeutered = isNeutered;
        this.hypoallergenic = hypoallergenic;
    }

    public String getSheddingLevel() { //returns the shedding level
        return sheddingLevel;
    }

    public boolean isIndoorOnly() { //returns if the cat is indoor or outdoor only
        return indoorOnly;
    }

    public boolean isNeutered() { //returns if the cat is neutered or not
        return isNeutered;
    }

    public boolean isHypoallergenic() { //returns if the cat is hypoallergenic or not
        return hypoallergenic;
    }

    public void setSheddingLevel(String sheddingLevel) { //sets the cats shedding level
        this.sheddingLevel = sheddingLevel;
    }

    public void setIndoorOnly(boolean indoorOnly) { //sets if the cat is indoor only or not
        this.indoorOnly = indoorOnly;
    }

    public void setNeutered(boolean neutered) { //sets if the cat is neutered or not.
        this.isNeutered = neutered;
    }

    public void setHypoallergenic(boolean hypoallergenic) { //sets if the cat is hypoallergenic tonight.
        this.hypoallergenic = hypoallergenic;
    }

    @Override
    public String toString() { //prints out the details for the cat
        return super.toString() + "\n" +
               "Shedding Level: " + sheddingLevel + "\n" +
               "Indoor Only: " + (indoorOnly ? "Yes" : "No") + "\n" +
               "Neutered: " + (isNeutered ? "Yes" : "No") + "\n" +
               "Hypoallergenic: " + (hypoallergenic ? "Yes" : "No");
    }
}

