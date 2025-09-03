/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package AdoptionCentre;

import org.junit.jupiter.api.Test;


/**
 *
 * @author lab_services_student
 */


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CatTest {

    private Cat testCat;

    @BeforeEach
    public void setUp() {
        // Initialize a Cat object
        testCat = new Cat("Whiskers", "Kitten", "Siamese", false, 8,
                          "Light Shedding", true, true, false);
    }

    // Test if Cat is created correctly
    @Test
    public void testCatCreation() {
        assertEquals("Whiskers", testCat.getName());
        assertEquals("Kitten", testCat.getAge());
        assertEquals("Siamese", testCat.getBreed());
        assertFalse(testCat.isAdopted());
        assertEquals(8, testCat.getFriendlinessLevel());
        assertEquals("Light Shedding", testCat.getSheddingLevel());
        assertTrue(testCat.isIndoorOnly());
        assertTrue(testCat.isNeutered());
        assertFalse(testCat.isHypoallergenic());
    }

    // Test the setters in the Cat class
    @Test
    public void testCatSetters() {
        testCat.setName("Mittens");
        testCat.setAge("Adult");
        testCat.setBreed("Persian");
        testCat.setAdopted(true);
        testCat.setFriendlinessLevel(9);
        
        testCat.setSheddingLevel("Moderate Shedding");
        testCat.setIndoorOnly(false);
        testCat.setNeutered(false);
        testCat.setHypoallergenic(true);

        assertEquals("Mittens", testCat.getName());
        assertEquals("Adult", testCat.getAge());
        
        assertEquals("Persian", testCat.getBreed());
        assertTrue(testCat.isAdopted());
        assertEquals(9, testCat.getFriendlinessLevel());
        assertEquals("Moderate Shedding", testCat.getSheddingLevel());
        assertFalse(testCat.isIndoorOnly());
        assertFalse(testCat.isNeutered());
        
        assertTrue(testCat.isHypoallergenic());
    }

    // Test if the toString in the Cat class prints out correctly
    @Test
    public void testCatToString() {
        String catString = testCat.toString();
        assertTrue(catString.contains("Whiskers"));
        assertTrue(catString.contains("Kitten"));
        assertTrue(catString.contains("Siamese"));
        
        assertTrue(catString.contains("Light Shedding"));
        
        assertTrue(catString.contains("Indoor Only: Yes"));
        
        assertTrue(catString.contains("Neutered: Yes"));
        assertTrue(catString.contains("Hypoallergenic: No"));
        
    }
}

