import java.util.Scanner;

public class ManageChosenAnimal {
    public static void manageAnimal(Scanner scnr, Animal animal) {
        boolean continueLoop = true;
        int menuChoice;

        while (continueLoop) {
            System.out.println("\nThe chosen animal is " + animal.getName() + ".");
            menuChoice = DisplayMenu.animalDetailsManipulationMenu(scnr, animal);

            switch (menuChoice) {
                case 1:
                    AnimalCharacteristics.setAnimalCharacteristics(scnr, animal);
                    animal.setProperty(scnr);
                    break;

                case 2:
                    AnimalCharacteristics.displayAnimalCharacteristics(animal);
                    animal.displayProperty();
                    break;

                case 3:
                    System.out.println("\nEnter true or false to change the status.");
                    animal.setStatus(scnr);
                    break;

                case 4:
                    animal.displayStatus();
                    break;
            }

            System.out.println("\nContinue with this animal?");
            System.out.println("Enter 1 for Yes, 2 for No: ");

            int choice = CheckInputValidation.getOneOrTwo(scnr);

            if (choice == 2) {
                continueLoop = false;
            }
        }
    }
}
