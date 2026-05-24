import java.util.Scanner;

public class Dolphin extends Mammal {
    private boolean isSwimming;

    public Dolphin() {
        super();
        isSwimming = false;
    }

    public boolean getSwimmingStatus() {
        return isSwimming;
    }

    public void setSwimmingStatus(boolean swimming) {
        isSwimming = swimming;
    }

    @Override
    public void setStatus(Scanner scnr) {
        super.setStatus(scnr);

        System.out.println("Is " + getName() + " swimming?");
        boolean swimmingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(swimmingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setSwimmingStatus(true);
                }
            } else {
                setSwimmingStatus(true);
            }
        }
    }

    @Override
    public void displayStatus() {
        super.displayStatus();

        if (this.getSwimmingStatus()) {
            System.out.println(this.getName() + " is swimming at " +  this.getSpeed() + " km/h.");
        } else {
            System.out.println(this.getName() + " is doing nothing.");
        }
    }

    @Override
    public boolean hasActiveStatus() {
        return super.hasActiveStatus() || this.isSwimming;
    }

    @Override
    public void resetStatus() {
        super.resetStatus();

        this.isSwimming = false;
    }
}
