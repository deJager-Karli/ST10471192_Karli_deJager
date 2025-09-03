/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package AdoptionCentre;

/**
 *
 * @author lab_services_student
 */


import AdoptionCentre.Adopter;
import AdoptionCentre.AdoptionManager;
import AdoptionCentre.Animal;
import AdoptionCentre.Cat;
import AdoptionCentre.Dog;
import java.util.ArrayList;
import java.util.Scanner;

public class AdoptionCentre {
    public static void main(String[] args) {
        AdoptionManager manager = new AdoptionManager();
        Scanner input = new Scanner(System.in);

        ArrayList<Animal> animals = new ArrayList<>(); //declaring my different array lists
        ArrayList<Adopter> adopters = new ArrayList<>();

        while (true) {
            System.out.println("\nWelcome to the Adoption Centre. Please Choose an Option.\n" //Prints out the menu options
                    + "1. Add a New Animal.\n"
                    + "2. Search for an Animal by Name or ID.\n"
                    + "3. Add new Adopter.\n"
                    + "4. Search for an Adopter by Name.\n"
                    + "5. Search for suitable matches for an Adopter.\n"
                    + "6. View All Animals.\n"
                    + "7. Print Report\n"
                    + "8. Exit the Application.");

            String choice = input.nextLine(); //captures the choice the user makes

            switch (choice) {
                case "1": //if the user asks to add a new animal
                    System.out.println("******************************");
                    System.out.println("What type of animal would you like to add?\n1. Cat\n2. Dog"); //what type of animal is it
                    String animalType = input.nextLine();

                    if (animalType.equals("1")) { //if the user chooses 1. Cat
                        System.out.println("What is the cat's name?"); 
                        String name = input.nextLine();

                        System.out.println("How much does the cat shed?\n1. Light shedding\n2. Moderate shedding\n3. Heavy shedding");
                        String shedOption = input.nextLine();
                        String sheddingLevel = switch (shedOption) {
                            case "1" -> "Light Shedding";
                            case "2" -> "Moderate Shedding";
                            case "3" -> "Heavy Shedding";
                            default -> "Unknown";
                        };

                        System.out.println("What is the cat's Breed?");
                        String breed = input.nextLine();

                        System.out.println("What is the Cat's Age?\n1. Kitten\n2. Adult\n3. Senior");
                        String ageOption = input.nextLine();
                        String age = switch (ageOption) {
                            case "1" -> "Kitten";
                            case "2" -> "Adult";
                            case "3" -> "Senior";
                            default -> "Unknown";
                        };

                        System.out.println("Is the cat Neutered? y/n");
                        boolean neutered = input.nextLine().equalsIgnoreCase("y");

                        System.out.println("Is the cat Indoor Only? y/n");
                        boolean indoorOnly = input.nextLine().equalsIgnoreCase("y");

                        System.out.println("Is the cat Hypoallergenic? y/n");
                        boolean hypoallergenic = input.nextLine().equalsIgnoreCase("y");

                        System.out.println("What is the cat's friendliness Level? 1-10 with 10 being extremely friendly.");
                        int friendlinessLevel = Integer.parseInt(input.nextLine());

                        System.out.println("Has this animal been adopted? y/n");
                        boolean adopted = input.nextLine().equalsIgnoreCase("y");

                        Cat newCat = new Cat(name, age, breed, adopted, friendlinessLevel,
                                sheddingLevel, indoorOnly, neutered, hypoallergenic);
                        animals.add(newCat);
                        System.out.println("Cat added successfully!");

                    } else if (animalType.equals("2")) { //if the user chooses to add 2. Dog
                        System.out.println("What is the dog's name?");
                        String name = input.nextLine();

                        System.out.println("What is the dog's Size?\n1. Small\n2. Medium\n3. Large\n4. Extra Large");
                        String sizeOption = input.nextLine();
                        String size = switch (sizeOption) { //the different options for size
                            case "1" -> "Small";
                            case "2" -> "Medium";
                            case "3" -> "Large";
                            case "4" -> "Extra Large";
                            default -> "Unknown";
                        };

                        System.out.println("What is the dog's Breed?");
                        String breed = input.nextLine();

                        System.out.println("What is the dog's Age?\n1. Puppy\n2. Adult\n3. Senior");
                        String ageOption = input.nextLine();
                        String age = switch (ageOption) { //the different options for the age of the dog
                            case "1" -> "Puppy";
                            case "2" -> "Adult";
                            case "3" -> "Senior";
                            default -> "Unknown";
                        };

                        System.out.println("Is the dog Neutered? y/n");
                        boolean neutered = input.nextLine().equalsIgnoreCase("y");

                        System.out.println("Is the dog Hypoallergenic? y/n");
                        boolean hypoallergenic = input.nextLine().equalsIgnoreCase("y");

                        System.out.println("What is the dog's energy level?\n1. Low\n2. Moderate\n3. High");
                        String energyOption = input.nextLine();
                        String energyLevel = switch (energyOption) { //different energy level options
                            case "1" -> "Low";
                            case "2" -> "Moderate";
                            case "3" -> "High";
                            default -> "Unknown";
                        };

                        System.out.println("What is the dog's friendliness Level? 1-10 with 10 being extremely friendly.");
                        int friendlinessLevel = Integer.parseInt(input.nextLine());

                        System.out.println("Has this animal been adopted? y/n");
                        boolean adopted = input.nextLine().equalsIgnoreCase("y");

                        Dog newDog = new Dog(name, age, breed, adopted, friendlinessLevel,
                                neutered, hypoallergenic, energyLevel, size);
                        animals.add(newDog);
                        System.out.println("Dog added successfully!");
System.out.println("******************************");
                    } else {
                        System.out.println("Invalid animal type selected.");
                        System.out.println("******************************");
                    }
                    break;

                case "2": //if user chooses to search for an animal
                    System.out.println("******************************");
    System.out.println("Search animal by:\n1. Name\n2. ID");
    String searchOption = input.nextLine();
    Animal foundAnimal = null;

    if (searchOption.equals("1")) { //if they choose to search fot an animal by their name
        System.out.println("Enter animal name to search:");
        String searchName = input.nextLine();
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(searchName)) {
                foundAnimal = a;
                break;
            }
        }
    } else if (searchOption.equals("2")) { //if they choose to search for an animal by ID
        System.out.println("Enter animal ID to search:");
        int searchId = Integer.parseInt(input.nextLine());
        for (Animal a : animals) {
            if (a.getAdoptionId() == searchId) {
                foundAnimal = a;
                break;
            }
        }
    } else { //if the user doesnt enter a valid option
        System.out.println("Invalid option.");
        break;
    }

    if (foundAnimal != null) { //checks if an animal was found
        System.out.println("Animal found:");
        System.out.println(foundAnimal);
        if (foundAnimal instanceof Cat) System.out.println("Type: Cat"); //says if the animal found is a dog or a cat
        else if (foundAnimal instanceof Dog) System.out.println("Type: Dog");

        // Ask if user wants to edit the animals information
        System.out.println("Do you want to edit this animal's information? (y/n)");
        String editChoice = input.nextLine();
        if (editChoice.equalsIgnoreCase("y")) { //if the user chooses to edit the animal
            boolean editing = true;
            while (editing) {
                System.out.println("Which field do you want to edit?");
                System.out.println("1. Name\n2. Age\n3. Breed\n4. Adopted\n5. Friendliness Level");
                if (foundAnimal instanceof Cat) {
                    System.out.println("6. Shedding Level\n7. Indoor Only\n8. Neutered\n9. Hypoallergenic");
                } else if (foundAnimal instanceof Dog) {
                    System.out.println("6. Size\n7. Energy Level\n8. Neutered\n9. Hypoallergenic");
                }
                System.out.println("0. Finish editing");

                String fieldChoice = input.nextLine();

                switch (fieldChoice) {
                    case "1":
                        System.out.println("Enter new name:");
                        foundAnimal.setName(input.nextLine());
                        break;
                    case "2":
                        System.out.println("Enter new age:");
                        foundAnimal.setAge(input.nextLine());
                        break;
                    case "3":
                        System.out.println("Enter new breed:");
                        foundAnimal.setBreed(input.nextLine());
                        break;
                    case "4":
                        System.out.println("Has this animal been adopted? (y/n)");
                        foundAnimal.setAdopted(input.nextLine().equalsIgnoreCase("y"));
                        break;
                    case "5":
                        System.out.println("Enter new friendliness level (1-10):");
                        foundAnimal.setFriendlinessLevel(Integer.parseInt(input.nextLine()));
                        break;
                    case "6":
                        if (foundAnimal instanceof Cat) {
                            System.out.println("Enter new shedding level:");
                            ((Cat) foundAnimal).setSheddingLevel(input.nextLine());
                        } else if (foundAnimal instanceof Dog) {
                            System.out.println("Enter new size:");
                            ((Dog) foundAnimal).setSize(input.nextLine());
                        }
                        break;
                    case "7":
                        if (foundAnimal instanceof Cat) {
                            System.out.println("Is the cat indoor only? (y/n)");
                            ((Cat) foundAnimal).setIndoorOnly(input.nextLine().equalsIgnoreCase("y"));
                        } else if (foundAnimal instanceof Dog) {
                            System.out.println("Enter new energy level:");
                            ((Dog) foundAnimal).setEnergyLevel(input.nextLine());
                        }
                        break;
                    case "8":
                        System.out.println("Is the animal neutered? (y/n)");
                        if (foundAnimal instanceof Cat) ((Cat) foundAnimal).setNeutered(input.nextLine().equalsIgnoreCase("y"));
                        else if (foundAnimal instanceof Dog) ((Dog) foundAnimal).setNeutered(input.nextLine().equalsIgnoreCase("y"));
                        break;
                    case "9":
                        System.out.println("Is the animal hypoallergenic? (y/n)");
                        if (foundAnimal instanceof Cat) ((Cat) foundAnimal).setHypoallergenic(input.nextLine().equalsIgnoreCase("y"));
                        else if (foundAnimal instanceof Dog) ((Dog) foundAnimal).setHypoallergenic(input.nextLine().equalsIgnoreCase("y"));
                        break;
                    case "0":
                        editing = false;
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
            System.out.println("Animal information updated successfully!"); //message after info has been updated
            System.out.println("******************************");
        }

    } else {
        System.out.println("No animal found with that name or ID."); //if no animal was found with that id
        System.out.println("******************************");
    }
    break;

                case "3": //if the user chooses to add a new adopter
                    System.out.println("******************************");
                    System.out.println("Enter adopter's name:");
                    String adopterName = input.nextLine();

                    System.out.println("Preferred Animal Type?\n1. Cat\n2. Dog\n3. Any");
                    String animalPrefOption = input.nextLine();
                    String preferredAnimalType = switch (animalPrefOption) {
                        case "1" -> "Cat";
                        case "2" -> "Dog";
                        case "3" -> "Any";
                        default -> "Any";
                    };

                    System.out.println("Preferred Age?\n1. Kitten/Puppy\n2. Adult\n3. Senior\n4. Any");
                    String agePrefOption = input.nextLine();
                    String preferredAge = switch (agePrefOption) {
                        case "1" -> preferredAnimalType.equals("Cat") ? "Kitten" : preferredAnimalType.equals("Dog") ? "Puppy" : "Any";
                        case "2" -> "Adult";
                        case "3" -> "Senior";
                        case "4" -> "Any";
                        default -> "Any";
                    };

                    //Initializes the adopters preferences to "Any"
                    String preferredShedding = "Any";
                    String preferredIndoor = "Any";
                    String preferredNeutered = "Any";
                    String preferredHypoallergenic = "Any";
                    String preferredSize = "Any";
                    String preferredEnergyLevel = "Any";

                    if (preferredAnimalType.equals("Cat")) {
                        System.out.println("Preferred Shedding?\n1. Light Shedding\n2. Moderate Shedding\n3. Heavy Shedding\n4. Any");
                        String shedPref = input.nextLine();
                        preferredShedding = switch (shedPref) {
                            case "1" -> "Light Shedding";
                            case "2" -> "Moderate Shedding";
                            case "3" -> "Heavy Shedding";
                            case "4" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Indoor Only?\n1. Yes\n2. No\n3. Any");
                        String indoorPref = input.nextLine();
                        preferredIndoor = switch (indoorPref) {
                            case "1" -> "Yes";
                            case "2" -> "No";
                            case "3" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Neutered?\n1. Yes\n2. No\n3. Any");
                        String neuteredPref = input.nextLine();
                        preferredNeutered = switch (neuteredPref) {
                            case "1" -> "Yes";
                            case "2" -> "No";
                            case "3" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Hypoallergenic?\n1. Yes\n2. No\n3. Any");
                        String hypoPref = input.nextLine();
                        preferredHypoallergenic = switch (hypoPref) {
                            case "1" -> "Yes";
                            case "2" -> "No";
                            case "3" -> "Any";
                            default -> "Any";
                        };

                    } else if (preferredAnimalType.equals("Dog")) {
                        System.out.println("Preferred Size?\n1. Small\n2. Medium\n3. Large\n4. Extra Large\n5. Any");
                        String sizePref = input.nextLine();
                        preferredSize = switch (sizePref) {
                            case "1" -> "Small";
                            case "2" -> "Medium";
                            case "3" -> "Large";
                            case "4" -> "Extra Large";
                            case "5" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Energy Level?\n1. Low\n2. Moderate\n3. High\n4. Any");
                        String energyPref = input.nextLine();
                        preferredEnergyLevel = switch (energyPref) {
                            case "1" -> "Low";
                            case "2" -> "Moderate";
                            case "3" -> "High";
                            case "4" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Neutered?\n1. Yes\n2. No\n3. Any");
                        String neuteredPref = input.nextLine();
                        preferredNeutered = switch (neuteredPref) {
                            case "1" -> "Yes";
                            case "2" -> "No";
                            case "3" -> "Any";
                            default -> "Any";
                        };

                        System.out.println("Preferred Hypoallergenic?\n1. Yes\n2. No\n3. Any");
                        String hypoPref = input.nextLine();
                        preferredHypoallergenic = switch (hypoPref) {
                            case "1" -> "Yes";
                            case "2" -> "No";
                            case "3" -> "Any";
                            default -> "Any";
                        };
                    }

                    Adopter adopter = new Adopter(adopterName, preferredAnimalType, preferredAge, preferredShedding,
                            preferredIndoor, preferredNeutered, preferredHypoallergenic, preferredSize, preferredEnergyLevel);
                    adopters.add(adopter);
                    manager.addAdopter(adopter);

                    System.out.println("Adopter added successfully!");
                    System.out.println("******************************");
                    break;
 
                case "4": //if the user chooses to search for an adopoter
                    System.out.println("******************************");
                    System.out.println("Enter adopter name to search:");
                    String searchAdopterName = input.nextLine();
                    Adopter foundAdopter = manager.findAdopterByName(searchAdopterName);
                    if (foundAdopter != null) {
                        System.out.println("Adopter found:");
                        System.out.println(foundAdopter);
                        System.out.println("******************************");
                    } else {
                        System.out.println("Adopter not found.");
                        System.out.println("******************************");
                    }
                    break;

                case "5": //if the user chooses to find matches between the addopters and pets
                    System.out.println("******************************");
                    System.out.println("Enter adopter name to find matches:"); //enters adopters name
                    String adopterForMatches = input.nextLine();
                    Adopter adopterObj = manager.findAdopterByName(adopterForMatches);
                    if (adopterObj != null) { //searches to see if any of the adopters prefrences matches an animal
                        ArrayList<Animal> matches = manager.findMatchesForAdopter(adopterObj, animals);
                        if (matches.isEmpty()) {
                            System.out.println("No suitable matches found."); //if no animals are found that match the adopters prefrences
                        } else {
                            System.out.println("Suitable matches:");
                            for (Animal a : matches) {
                                System.out.println("------------------");
                                System.out.println(a);
                                if (a instanceof Cat) System.out.println("Type: Cat");
                                else if (a instanceof Dog) System.out.println("Type: Dog");
                                else System.out.println("Type: Unknown");
                            }
                            System.out.println("******************************");
                        }
                    } else {
                        System.out.println("Adopter not found."); //if the adopter they entered was not found
                        System.out.println("******************************");
                    }
                    break;

                case "6": //Prints a report of all the animals currently in the adoption centre
                    System.out.println("******************************");
                    if (animals.isEmpty()) {
                        System.out.println("No animals available.");
                    } else {
                        System.out.println("All animals in the centre:");
                        for (Animal a : animals) {
                            System.out.println("-------------------");
                            System.out.println(a);
                            if (a instanceof Cat) System.out.println("Type: Cat");
                            else if (a instanceof Dog) System.out.println("Type: Dog");
                            else System.out.println("Type: Unknown");
                        }
                        System.out.println("******************************");
                    }
                    break;

                case "8": //If the user chooses to close the application
                    System.out.println("******************************");
                    System.out.println("Goodbye!");
                    input.close();
                    return;
case "7": //prints a report of the amount of animals in the shelter and how many have been adopted as well as how many can still be adopted.
    int totalAnimals = animals.size();
    int totalCats = 0;
    int totalDogs = 0;
    int adoptedCount = 0;
    int notAdoptedCount = 0;

    for (Animal a : animals) {
        if (a instanceof Cat) totalCats++;
        else if (a instanceof Dog) totalDogs++;

        if (a.isAdopted()) adoptedCount++;
        else notAdoptedCount++;
    }

    System.out.println("===== Adoption Centre Report =====");
    System.out.println("Total Animals: " + totalAnimals);
    System.out.println("Total Cats: " + totalCats);
    System.out.println("Total Dogs: " + totalDogs);
    System.out.println("Animals Adopted: " + adoptedCount);
    System.out.println("Animals Still Available for Adoption: " + notAdoptedCount);
    System.out.println("=================================");

     // Ask user if they want to see available animals
    System.out.println("Would you like to see the animals available for adoption? (y/n)");
    String showAvailable = input.nextLine();
    if (showAvailable.equalsIgnoreCase("y")) {
        // Bubble sort animals by their name
        for (int i = 0; i < animals.size() - 1; i++) {
            for (int j = 0; j < animals.size() - i - 1; j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(j + 1).getName()) > 0) {
                    // Swap
                    Animal temp = animals.get(j);
                    animals.set(j, animals.get(j + 1));
                    animals.set(j + 1, temp);
                }
            }
        }

        //Print only animals that are not adopted
        System.out.println("===== Animals Available for Adoption =====");
        for (Animal a : animals) {
            if (!a.isAdopted()) {
                System.out.println("-------------------");
                System.out.println(a);
                if (a instanceof Cat) System.out.println("Type: Cat");
                else if (a instanceof Dog) System.out.println("Type: Dog");
            }
        }
        System.out.println("=========================================");
    }
    break;
                default:
                    System.out.println("Invalid option. Try again.");
                    break;
            }
        }
    }
}
