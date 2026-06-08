import java.util.Scanner;

public class Bird extends Animal {
    private double speed;
    private boolean isWalking;
    private boolean isSleeping;
    private boolean isEating;

    public Bird() {
        super();
        this.speed = 0;
        this.isWalking = false;
        this.isSleeping = false;
        this.isEating = false;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public boolean getWalkingStatus() {
        return isWalking;
    }

    public void setWalkingStatus(boolean walking) {
        isWalking = walking;
    }

    public boolean getSleepingStatus() {
        return isSleeping;
    }

    public void setSleepingStatus(boolean sleeping) {
        isSleeping = sleeping;
    }

    public boolean getEatingStatus() {
        return isEating;
    }

    public void setEatingStatus(boolean eating) {
        isEating = eating;
    }

    @Override
    public void setProperty(Scanner scnr) {
        System.out.println("Enter the speed (km/h): ");
        setSpeed(scnr.nextInt());
    }

    @Override
    public void displayProperty() {
        System.out.println("Speed: " + this.getSpeed());
    }

    @Override
    public void setStatus(Scanner scnr) {
        changeStatusIfConfirmed(scnr, "walking", () -> setWalkingStatus(true));
        changeStatusIfConfirmed(scnr, "sleeping", () -> setSleepingStatus(true));
        changeStatusIfConfirmed(scnr, "eating", () -> setEatingStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getWalkingStatus()) {
            System.out.println(this.getName() + " is walking at " + this.getSpeed() + " km/h.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        } else if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        }
    }

    public boolean hasActiveStatus() {
        return this.isWalking || this.isSleeping || this.isEating;
    }

    public void resetStatus() {
        this.isWalking = false;
        this.isSleeping = false;
        this.isEating = false;
    }
}
