public class Order implements Comparable<Order> {
    private String customer;
    private String foodOrder;
    private int cookingTime;
    private int arrivalTime;
    private int cookingTimeLeft;

    @Override
    public int compareTo(Order other) {
        return Integer.compare(this.arrivalTime, other.arrivalTime);
    }
    public Order() {
        customer = "none";
        foodOrder = "none";
        cookingTime = 1;
        arrivalTime = 0;
        cookingTimeLeft = cookingTime;
    }
    public Order(String customer, String foodOrder, int cookingTime, int arrivalTime) {
        this.customer = customer;
        this.foodOrder = foodOrder;
        this.cookingTime = cookingTime;
        this.arrivalTime = arrivalTime;
        this.cookingTimeLeft = cookingTime;
    }
    public String getCustomer() {
        return customer;
    }
    public String getFoodOrder() {
        return foodOrder;
    }
    public int getCookingTime() {
        return cookingTime;
    }
    public int getArrivalTime() {
        return arrivalTime;
    }
    public int getCookingTimeLeft() {
        return cookingTimeLeft;
    }
    public void setCookingTimeLeft(int cookingTimeLeft) {
        this.cookingTimeLeft = cookingTimeLeft;
    }
    public void setCustomer(String customer) {
        this.customer = customer;
    }
    public void setFoodOrder(String foodOrder) {
        this.foodOrder = foodOrder;
    }
    public void setCookingTime(int cookingTime) {
        this.cookingTime = cookingTime;
    }
    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }
    public String toString() {
        return "Customer: " + customer + ", Order: " + foodOrder + ", Cooking Time Left: " + cookingTimeLeft;
    }
    public void cookforOneMinute() {
        if (cookingTimeLeft > 0) {
            cookingTimeLeft--;
        }
    }
    public boolean isDone() {
        return cookingTimeLeft == 0;
    }
}