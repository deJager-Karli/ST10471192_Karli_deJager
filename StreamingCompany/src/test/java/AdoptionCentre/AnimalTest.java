/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package AdoptionCentre;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author lab_services_student
 */


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AnimalTest {

    private Animal testAnimal;

    @BeforeEach 
    public void setUp() {
        // Initialize the Animal object
        testAnimal = new Animal("Buddy", "Adult", "Golden Retriever", false, 7);
    }

    //Test if Animal is created correctly
    @Test
    public void testAnimalCreation() {
        assertEquals("Buddy", testAnimal.getName());
        assertEquals("Adult", testAnimal.getAge());
        assertEquals("Golden Retriever", testAnimal.getBreed());
        assertFalse(testAnimal.isAdopted());
        
        assertEquals(7, testAnimal.getFriendlinessLevel());
        assertTrue(testAnimal.getAdoptionId() > 0); //Checks if an ID was assigned
    }

    // Test setters
    @Test //Tests if all the set methods are working correctly
    public void testAnimalSetters() {
        testAnimal.setName("Max");
        testAnimal.setAge("Senior");
        testAnimal.setBreed("Labrador");
        testAnimal.setAdopted(true);
        testAnimal.setFriendlinessLevel(9);

        assertEquals("Max", testAnimal.getName());
        assertEquals("Senior", testAnimal.getAge());
        assertEquals("Labrador", testAnimal.getBreed());
        assertTrue(testAnimal.isAdopted());
        assertEquals(9, testAnimal.getFriendlinessLevel());
    }

    @Test //Tests if the ToString Method prints out correctly.
    public void testAnimalToString() {
        String animalString = testAnimal.toString();
        assertTrue(animalString.contains("Buddy"));
        assertTrue(animalString.contains("Adult"));
        assertTrue(animalString.contains("Golden Retriever"));
        assertTrue(animalString.contains("Adopted: No"));
        assertTrue(animalString.contains("Friendliness Level: 7"));
    }
}
