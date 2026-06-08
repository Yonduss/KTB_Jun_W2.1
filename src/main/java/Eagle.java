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

        changeStatusIfConfirmed(scnr, "flying", () -> setFlyingStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getWalkingStatus()) {
            System.out.println(this.getName() + " is walking at " + this.getSpeed() + " km/h.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        } else if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        } else if (this.getFlyingStatus()) {
            System.out.println(this.getName() + " is flying at " + this.getSpeed() + " km/h.");
        } else {
            System.out.println(this.getName() + " is doing nothing.");
        }
    }
}
