/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AdoptionCentre;

/**
 *
 * @author lab_services_student
 */


public class Animal {
    private String name;
    private String age;
    private String breed;
    private boolean adopted;
    private int friendlinessLevel;
    private static int nextId = 1;
    private int adoptionId;

    public Animal(String name, String age, String breed, boolean adopted, int friendlinessLevel) {
        this.adoptionId = nextId++;
        this.name = name;
        this.age = age;
        this.breed = breed;
        this.adopted = adopted;
        this.friendlinessLevel = friendlinessLevel;
    }

    public int getAdoptionId() {
        return adoptionId;
    }

    public String getName() {
        return name;
    }

    public String getAge() {
        return age;
    }

    public String getBreed() {
        return breed;
    }

    public boolean isAdopted() {
        return adopted;
    }

    public int getFriendlinessLevel() {
        return friendlinessLevel;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setAdopted(boolean adopted) {
        this.adopted = adopted;
    }

    public void setFriendlinessLevel(int friendlinessLevel) {
        this.friendlinessLevel = friendlinessLevel;
    }

    @Override
    public String toString() {
        return "ID: " + adoptionId + "\n" +
               "Name: " + name + "\n" +
               "Age: " + age + "\n" +
               "Breed: " + breed + "\n" +
               "Adopted: " + (adopted ? "Yes" : "No") + "\n" +
               "Friendliness Level: " + friendlinessLevel;
    }
}
