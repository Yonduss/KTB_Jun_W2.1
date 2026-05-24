import java.util.Scanner;

public abstract class Animal {
    private String name = "Unknown";
    private double weight;
    private double height;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public abstract void setProperty(Scanner scnr);

    public abstract void displayProperty();

    public abstract void setStatus(Scanner scnr);

    public abstract void displayStatus();
}
