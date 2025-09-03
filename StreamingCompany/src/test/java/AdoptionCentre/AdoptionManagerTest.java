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
import java.util.ArrayList;

public class AdoptionManagerTest {

    private AdoptionManager manager;
    private Adopter adopter1;
    private Adopter adopter2;
    private Cat cat1;
    private Cat cat2;
    private Dog dog1;
    private Dog dog2;

    @BeforeEach
    public void setUp() {
        manager = new AdoptionManager();

        //Creates Adopter objects and sets their attributes.
        adopter1 = new Adopter("Alice", "Cat", "Adult", "Light Shedding", "Yes", "Yes", "No", "Any", "Any");
        adopter2 = new Adopter("Bob", "Dog", "Adult", "Any", "Any", "Yes", "Yes", "Medium", "Moderate");
        manager.addAdopter(adopter1);
        manager.addAdopter(adopter2);

        //Creates Animal objects and sets their attributes.
        cat1 = new Cat("Whiskers", "Adult", "Siamese", false, 8, "Light Shedding", true, true, false);
        cat2 = new Cat("Mittens", "Kitten", "Persian", false, 6, "Heavy Shedding", false, true, true);
        dog1 = new Dog("Rex", "Adult", "Labrador", false, 7, true, true, "Moderate", "Medium");
        dog2 = new Dog("Spot", "Puppy", "Beagle", false, 5, true, false, "High", "Small");
    }

    //Test to see if finding adopters by name works.
    @Test
    public void testFindAdopterByName() {
        assertEquals(adopter1, manager.findAdopterByName("Alice"));
        assertEquals(adopter2, manager.findAdopterByName("Bob"));
        assertNull(manager.findAdopterByName("Charlie"));
    }
    //Test to see if finding adopters by ID works.
    @Test
    public void testFindAdopterById() {
        assertEquals(adopter1, manager.findAdopterById(adopter1.getAdopterId()));
        assertEquals(adopter2, manager.findAdopterById(adopter2.getAdopterId()));
        assertNull(manager.findAdopterById(999)); // Nonexistent ID
    }

    //Test if matches for adopters and animals are matched correctly
    @Test
    public void testFindMatchesForAdopter() {
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(cat1);
        animals.add(cat2);
        animals.add(dog1);
        animals.add(dog2);

        //Alice prefers Cat with Light Shedding, Adult, Indoor, Neutered, not Hypoallergenic
        ArrayList<Animal> matchesForAlice = manager.findMatchesForAdopter(adopter1, animals);
        assertTrue(matchesForAlice.contains(cat1));//Only this one should match
        assertFalse(matchesForAlice.contains(cat2));
        assertFalse(matchesForAlice.contains(dog1));
        assertFalse(matchesForAlice.contains(dog2));
        //Bob prefers Dog, Medium, Adult, Neutered, Hypoallergenic
        ArrayList<Animal> matchesForBob = manager.findMatchesForAdopter(adopter2, animals);
        assertTrue(matchesForBob.contains(dog1)); //Only this animal should match
        assertFalse(matchesForBob.contains(dog2));
        assertFalse(matchesForBob.contains(cat1));
        assertFalse(matchesForBob.contains(cat2));
    }
}
