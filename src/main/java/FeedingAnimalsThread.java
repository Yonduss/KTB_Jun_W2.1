public class FeedingAnimalsThread extends Thread {
    private final Animal animal;
    private final Counter counter;
    private final FoodStorage foodStorage;

    public FeedingAnimalsThread(Animal animal, Counter counter, FoodStorage foodStorage) {
        this.animal = animal;
        this.counter = counter;
        this.foodStorage = foodStorage;
    }

    @Override
    public void run() {
        while(true) {
            boolean success = foodStorage.eatFood();

            if(success) {
                counter.increment();
                System.out.println(animal.getName() + " ate the food!");
            } else {
                System.out.println("No food left for " + animal.getName() + ".");
                break;
            }
        }
    }
}
