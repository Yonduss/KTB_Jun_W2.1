import java.util.Scanner;

public class Tiger extends Mammal {
    private boolean isWalking;
    private boolean isRoaring;

    public Tiger() {
        super();
        isWalking = false;
        isRoaring = false;
    }

    public boolean getWalkingStatus() {
        return isWalking;
    }

    public void setWalkingStatus(boolean walking) {
        isWalking = walking;
    }

    public boolean getRoaringStatus() {
        return isRoaring;
    }

    public void setRoaringStatus(boolean roaring) {
        isRoaring = roaring;
    }

    @Override
    public void setStatus(Scanner scnr) {
        super.setStatus(scnr);

        System.out.println("Is " + getName() + " walking?");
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

        System.out.println("Is " + getName() + " roaring?");
        boolean roaringOrNot = CheckInputValidation.getBooleanInput(scnr);

        if(roaringOrNot) {
            if(hasActiveStatus()) {
                System.out.println(this.getName() + " is doing something already!");
                System.out.println("Do you want to change the status?");

                boolean confirm = CheckInputValidation.getBooleanInput(scnr);

                if(confirm) {
                    resetStatus();
                    setRoaringStatus(true);
                }
            } else {
                setRoaringStatus(true);
            }
        }
    }

    @Override
    public void displayStatus() {
        super.displayStatus();

        if (this.getWalkingStatus()) {
            System.out.println(this.getName() + " is walking at " + this.getSpeed() + " km/h.");
        } else if (this.getRoaringStatus()) {
            System.out.println(this.getName() + " is roaring at " + this.getSoundLevel() + " dB.");
        } else {
            System.out.println(this.getName() + " is doing nothing.");
        }
    }

    @Override
    public boolean hasActiveStatus() {
        return super.hasActiveStatus() || this.isWalking || this.isRoaring;
    }

    @Override
    public void resetStatus() {
        super.resetStatus();

        this.isWalking = false;
        this.isRoaring = false;
    }
}
