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

        changeStatusIfConfirmed(scnr, "sliding", () -> setSlidingStatus(true));
        changeStatusIfConfirmed(scnr, "swimming", () -> setSwimmingStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getWalkingStatus()) {
            System.out.println(this.getName() + " is walking at " + this.getSpeed() + " km/h.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        } else if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        } else if (this.getSlidingStatus()) {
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
