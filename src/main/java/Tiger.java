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

        changeStatusIfConfirmed(scnr, "walking", () -> setWalkingStatus(true));
        changeStatusIfConfirmed(scnr, "roaring", () -> setRoaringStatus(true));
    }

    @Override
    public void displayStatus() {
        if (this.getEatingStatus()) {
            System.out.println(this.getName() + " is eating.");
        } else if (this.getSleepingStatus()) {
            System.out.println(this.getName() + " is sleeping.");
        } else if (this.getWalkingStatus()) {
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
