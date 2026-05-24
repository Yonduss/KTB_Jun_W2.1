import java.util.Scanner;

public class Penguin extends Bird {
    private boolean isSliding;
    private boolean isSwimming;

    public Penguin() {
        super();
        this.isSliding = false;
        this.isSwimming = false;
    }

    public boolean getSlidingStatus() {
        return isSliding;
    }

    public void setSlidingStatus(boolean sliding) {
        isSliding = sliding;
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

        System.out.println("Is " + getName() + " sliding?");
        boolean slidingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(slidingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setSlidingStatus(true);
                }
            } else {
                setSlidingStatus(true);
            }
        }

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

        if (this.getSlidingStatus()) {
            System.out.println(this.getName() + " is sliding.");
        } else if (this.getSwimmingStatus()) {
            System.out.println(this.getName() + " is swimming at " + this.getSpeed() + " km/h.");
        } else {
            System.out.println(this.getName() + " is doing nothing.");
        }
    }

    @Override
    public boolean hasActiveStatus() {
        return super.hasActiveStatus() || this.isSliding || this.isSwimming;
    }

    @Override
    public void resetStatus() {
        super.resetStatus();
        this.isSliding = false;
        this.isSwimming = false;
    }
}
