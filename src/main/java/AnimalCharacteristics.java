import java.util.Scanner;

public class AnimalCharacteristics {
    public static void setAnimalCharacteristics(Scanner scnr, Animal animal) {
        System.out.println("Enter the name: ");
        scnr.nextLine();
        animal.setName(scnr.nextLine());

        System.out.println("Enter the weight (kg): ");
        animal.setWeight(CheckInputValidation.getValidUserInput(scnr));

        System.out.println("Enter the height (m): ");
        animal.setHeight(CheckInputValidation.getValidUserInput(scnr));
    }

    public static void displayAnimalCharacteristics(Animal animal) {
        System.out.println("\n=== The characteristics of the " + animal.getName() + " ===");
        System.out.println("Weight: " + animal.getWeight());
        System.out.println("Height: " + animal.getHeight());
    }
}
