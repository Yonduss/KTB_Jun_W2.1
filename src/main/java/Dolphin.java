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

        changeStatusIfConfirmed(scnr, "swimming", () -> setSwimmingStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        } else if (this.getSwimmingStatus()) {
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
