import java.awt.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        Tiger tigerObject = new Tiger();
        Dolphin dolphinObject = new Dolphin();
        Penguin penguinObject = new Penguin();
        Eagle eagleObject = new Eagle();

        while (true) {
            switch (DisplayMenu.animalChoiceMenu(scnr)) {
                case 1:
                    ManageChosenAnimal.manageAnimal(scnr, tigerObject);
                    break;

                case 2:
                    ManageChosenAnimal.manageAnimal(scnr, dolphinObject);
                    break;

                case 3:
                    ManageChosenAnimal.manageAnimal(scnr, penguinObject);
                    break;

                case 4:
                    ManageChosenAnimal.manageAnimal(scnr, eagleObject);
                    break;

                case 5:
                    StartFeedingAnimals.feedAnimals(tigerObject, dolphinObject, penguinObject, eagleObject);
                    break;

                case 6:
                    System.out.println("Program terminated.");
                    scnr.close();
                    return;

                default:
                    System.out.println("Sorry, no such animal available.");
                    System.out.println("Please select animal from the list.");
            }
        }
    }
}
