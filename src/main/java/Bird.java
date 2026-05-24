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
        System.out.println("Is " + this.getName() + " walking?");
        boolean walkingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(walkingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setWalkingStatus(true);
                }
            } else {
                setWalkingStatus(true);
            }
        }

        System.out.println("Is " + this.getName() + " sleeping?");
        boolean sleepingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(sleepingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setSleepingStatus(true);
                }
            } else {
                setSleepingStatus(true);
            }
        }

        System.out.println("Is " + this.getName() + " eating?");
        boolean eatingOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(eatingOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setEatingStatus(true);
                }
            } else {
                setEatingStatus(true);
            }
        }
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
