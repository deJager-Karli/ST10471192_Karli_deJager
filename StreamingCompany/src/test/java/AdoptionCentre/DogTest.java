/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */


/**
 *
 * @author lab_services_student
 */
package AdoptionCentre;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DogTest {

    private Dog testDog;

    @BeforeEach
    public void setUp() {
        // Initialize a new Dog object
        testDog = new Dog("Rex", "Puppy", "Labrador", false, 7,
                          true, false, "High", "Large");
    }

    // Test if Dog was created correctly
    @Test
    public void testDogCreation() {
        assertEquals("Rex", testDog.getName());
        assertEquals("Puppy", testDog.getAge());
        assertEquals("Labrador", testDog.getBreed());
        assertFalse(testDog.isAdopted());
        assertEquals(7, testDog.getFriendlinessLevel());
        assertTrue(testDog.isNeutered());
        assertFalse(testDog.isHypoallergenic());
        assertEquals("High", testDog.getEnergyLevel());
        assertEquals("Large", testDog.getSize());
    }

    // Test setters in the Dog class
    @Test
    public void testDogSetters() {
        testDog.setName("Max");
        testDog.setAge("Adult");
        testDog.setBreed("Golden Retriever");
        testDog.setAdopted(true);
        testDog.setFriendlinessLevel(9);
        testDog.setNeutered(false);
        testDog.setHypoallergenic(true);
        testDog.setEnergyLevel("Moderate");
        testDog.setSize("Medium");

        assertEquals("Max", testDog.getName());
        assertEquals("Adult", testDog.getAge());
        assertEquals("Golden Retriever", testDog.getBreed());
        assertTrue(testDog.isAdopted());
        assertEquals(9, testDog.getFriendlinessLevel());
        assertFalse(testDog.isNeutered());
        assertTrue(testDog.isHypoallergenic());
        assertEquals("Moderate", testDog.getEnergyLevel());
        assertEquals("Medium", testDog.getSize());
    }

    // Test if toString prints out correctly.
    @Test
    public void testDogToString() {
        String dogString = testDog.toString();
        assertTrue(dogString.contains("Rex"));
        assertTrue(dogString.contains("Puppy"));
        assertTrue(dogString.contains("Labrador"));
        assertTrue(dogString.contains("High"));
        assertTrue(dogString.contains("Large"));
    }
}


