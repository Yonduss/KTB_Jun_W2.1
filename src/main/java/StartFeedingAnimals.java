public class StartFeedingAnimals {
    public static void feedAnimals (Animal tigerObject, Animal dolphinObject, Animal penguinObject, Animal eagleObject) {
        System.out.println("\n=== Start Feeding Animals ===\n");

        Counter counter = new Counter();
        FoodStorage foodStorage = new FoodStorage(20);

        FeedingAnimalsThread tigerThread = new FeedingAnimalsThread(tigerObject, counter, foodStorage);
        FeedingAnimalsThread dolphinThread = new FeedingAnimalsThread(dolphinObject, counter, foodStorage);
        FeedingAnimalsThread penguinThread = new FeedingAnimalsThread(penguinObject,  counter, foodStorage);
        FeedingAnimalsThread eagleThread = new FeedingAnimalsThread(eagleObject, counter, foodStorage);

        tigerThread.start();
        dolphinThread.start();
        penguinThread.start();
        eagleThread.start();

        try {
            tigerThread.join();
            dolphinThread.join();
            penguinThread.join();
            eagleThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Feeding animals was interrupted.");
            System.out.println("Spent " + counter.getValue() + " pieces of food before interruption.");
            System.out.println("\n=== End Feeding Animals ===\n");
            return;
        }

        System.out.println("Spent " + counter.getValue() + " pieces of food to feed animals!");

        System.out.println("\n=== End Feeding Animals ===\n");
    }
}
