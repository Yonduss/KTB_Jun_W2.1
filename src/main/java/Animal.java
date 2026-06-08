import java.util.Scanner;

public abstract class Animal {
    private String name = "Unknown";
    private double weight;
    private double height;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public abstract void setProperty(Scanner scnr);

    public abstract void displayProperty();

    public abstract void setStatus(Scanner scnr);

    public abstract void displayStatus();

    public abstract boolean hasActiveStatus();

    public abstract void resetStatus();

    protected void changeStatusIfConfirmed(Scanner scnr, String statusName, Runnable setStatusTrue) {
        System.out.println("Is " + getName() + " " + statusName + "?");
        boolean answer = CheckInputValidation.getBooleanInput(scnr);

        if (answer) {
            if (hasActiveStatus()) {
                System.out.println(getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");
                System.out.println("Please enter true for yes, or false for no: \n");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if (confirm) {
                    resetStatus();
                    setStatusTrue.run();
                }
            } else {
                setStatusTrue.run();
            }
        }
    }
}
