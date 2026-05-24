import java.util.Scanner;

public class Eagle extends Bird {
    private boolean isFlying;

    public Eagle(){
        super();
        this.isFlying = false;
    }

    public boolean getFlyingStatus() {
        return isFlying;
    }

    public void setFlyingStatus(boolean flying) {
        isFlying = flying;
    }

    @Override
    public void setStatus(Scanner scnr) {
        super.setStatus(scnr);

        System.out.println("Is " + getName() + " flying?");
        boolean flyingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(flyingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setFlyingStatus(true);
                }
            } else {
                setFlyingStatus(true);
            }
        }
    }

    @Override
    public void displayStatus() {
        super.displayStatus();

        if (this.getFlyingStatus()) {
            System.out.println(this.getName() + " is flying at " + this.getSpeed() + " km/h.");
        } else {
            System.out.println(this.getName() + " is doing nothing.");
        }
    }
}
