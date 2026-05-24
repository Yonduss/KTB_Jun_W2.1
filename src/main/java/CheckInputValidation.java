import java.util.Scanner;

public class CheckInputValidation {
    public static double getValidUserInput(Scanner scnr) {
        while (true) {
            if (scnr.hasNextDouble()) {
                double userInput = scnr.nextDouble();

                if (userInput > 0) {
                    return userInput;
                } else {
                    System.out.println("Number must be greater than 0.");
                    System.out.println("Please enter a valid number: ");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number: ");
                scnr.next();
            }
        }
    }

    public static int getOneOrTwo(Scanner scnr) {
        while (true) {
            if (scnr.hasNextInt()) {
                int userInput = scnr.nextInt();

                if (userInput == 1 || userInput == 2) {
                    return userInput;
                } else {
                    System.out.println("Please enter 1 or 2: ");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number: ");
                scnr.next();
            }
        }
    }

    public static boolean getBooleanInput(Scanner scnr) {
        while(true) {
            if(scnr.hasNextBoolean()) {
                return scnr.nextBoolean();
            } else {
                System.out.println("Invalid input. Please enter true or false: ");
                scnr.next();
            }
        }
    }

    public static int getValidMenuChoice(Scanner scnr) {
        while(true) {
            if (scnr.hasNextInt()) {
                int userInput = scnr.nextInt();

                if (userInput >= 1 && userInput <= 4) {
                    return userInput;
                } else {
                    System.out.println("Please enter a number between 1 and 4: ");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scnr.next();
            }
        }
    }
}
