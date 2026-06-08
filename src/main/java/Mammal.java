import java.util.Scanner;

public class Mammal extends Animal {
    private double speed;
    private double soundLevel;
    private boolean isEating;
    private boolean isSleeping;

    public Mammal() {
        super();
        this.speed = 0;
        this.soundLevel = 0;
        this.isEating = false;
        this.isSleeping = false;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getSoundLevel() {
        return soundLevel;
    }

    public void setSoundLevel(double soundLevel) {
        this.soundLevel = soundLevel;
    }

    public boolean getEatingStatus() {
        return isEating;
    }

    public void setEatingStatus(boolean eating) {
        isEating = eating;
    }

    public boolean getSleepingStatus() {
        return isSleeping;
    }

    public void setSleepingStatus(boolean sleeping) {
        isSleeping = sleeping;
    }

    @Override
    public void setProperty(Scanner scnr) {
        System.out.println("Enter the speed (km/h): ");
        setSpeed(CheckInputValidation.getValidUserInput(scnr));

        System.out.println("Enter the level of sound (dB): ");
        setSoundLevel(CheckInputValidation.getValidUserInput(scnr));
    }

    @Override
    public void displayProperty() {
        System.out.println("Speed: " + this.getSpeed());
        System.out.println("Sound Level: " + this.getSoundLevel());
    }

    @Override
    public void setStatus(Scanner scnr) {
        changeStatusIfConfirmed(scnr, "sleeping", () -> setSleepingStatus(true));
        changeStatusIfConfirmed(scnr, "eating", () -> setEatingStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        }
    }

    public boolean hasActiveStatus() {
        return this.isEating || this.isSleeping;
    }

    public void resetStatus() {
        this.isEating = false;
        this.isSleeping = false;
    }
}
