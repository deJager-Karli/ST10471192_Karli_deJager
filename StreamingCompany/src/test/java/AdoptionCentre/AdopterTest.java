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

public class AdopterTest {

    private Adopter testAdopter;

    @BeforeEach //gives the values for the different Attributes of Adopter to be used in the unit tests.
    public void setUp() {
        testAdopter = new Adopter(
                "Alice",
                "Cat",
                "Adult",
                "Light Shedding",
                "Yes",
                "Yes",
                "No",
                "Any",
                "Any"
        );
    }

    // Test if Adopter is created correctly
    @Test
    public void testAdopterCreation() {
        assertEquals("Alice", testAdopter.getName());
        assertEquals("Cat", testAdopter.getPreferredAnimalType());
        assertEquals("Adult", testAdopter.getPreferredAge());
        assertEquals("Light Shedding", testAdopter.getPreferredShedding());
        assertEquals("Yes", testAdopter.getPreferredIndoor());
        assertEquals("Yes", testAdopter.getPreferredNeutered());
        assertEquals("No", testAdopter.getPreferredHypoallergenic());
        assertEquals("Any", testAdopter.getPreferredSize());
        assertEquals("Any", testAdopter.getPreferredEnergyLevel());
        assertTrue(testAdopter.getAdopterId() > 0); // Checks if an ID was automatically assigned.
    }

    // Tests if the toString Method in Adopter prints out correctly.
    @Test
    public void testAdopterToString() {
        String adopterString = testAdopter.toString();
        assertTrue(adopterString.contains("Alice"));
        assertTrue(adopterString.contains("Cat"));
        assertTrue(adopterString.contains("Adult"));
        assertTrue(adopterString.contains("Light Shedding"));
        assertTrue(adopterString.contains("Yes"));
        assertTrue(adopterString.contains("No"));
        assertTrue(adopterString.contains("Any"));
    }
}
