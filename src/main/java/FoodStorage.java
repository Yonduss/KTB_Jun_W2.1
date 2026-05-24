public class FoodStorage {
    private int foodAmount;

    public FoodStorage(int foodAmount) {
        this.foodAmount = foodAmount;
    }

    public synchronized boolean eatFood() {
        if(foodAmount > 0) {
            foodAmount--;
            return true;
        }
        return false;
    }
}
