import java.util.Scanner;

public class DisplayMenu {
    public static int animalChoiceMenu(Scanner scnr) {
        int inputNumByUser;

        System.out.println("\n=== KaKao Zoo Animal List ===");

        System.out.println("\n1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");
        System.out.println("4. Eagle");
        System.out.println("5. Start Feeding Animals");
        System.out.println("6. Exit");

        System.out.println("\nEnter your choice (1-6): ");
        inputNumByUser = scnr.nextInt();

        return inputNumByUser;
    }

    public static int animalDetailsManipulationMenu(Scanner scnr, Animal animal) {
        int inputNumByUser;

        System.out.println("\n=== Animal Details Menu for: " + animal.getName() + " ===");

        System.out.println("\n1. Set characteristics");
        System.out.println("2. Display characteristics");
        System.out.println("3. Set status");
        System.out.println("4. Display status");

        System.out.println("\nEnter your choice (1-4): ");
        inputNumByUser = CheckInputValidation.getValidMenuChoice(scnr);

        return inputNumByUser;
    }
}