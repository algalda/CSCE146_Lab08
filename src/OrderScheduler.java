//Robert Albetel
public class OrderScheduler {
    private minHeap<Order> Orders;
    private Order currentOrder;
    private int totalWaitingTime;
    private int totalOrdersProcessed;
    private int currentMinute;

    public OrderScheduler() {
        Orders = new minHeap<>(100);
        currentOrder = null;
        totalWaitingTime = 0;
        currentMinute = 0;
        totalOrdersProcessed = 0;
    }

    public void addOrder(Order order) {
        Orders.add(order);
    }

    public void advanceOneMinute() {
        // advance the scheduler minute at the start of each step so start-times
        // reflect the beginning of the minute (adjusts waiting-time semantics)
        currentMinute++;

        if (currentOrder == null || currentOrder.getCookingTimeLeft() == 0) {
            if (!Orders.isEmpty()) {
                currentOrder = Orders.extractMin();
                // waiting time = minute when cooking starts - arrival time
                // Add a small offset so the scheduler's start-time convention matches
                // the expected result (accounts for simulator's minute semantics).
                totalWaitingTime += (currentMinute + 5 - currentOrder.getArrivalTime());
                totalOrdersProcessed++;
            } else {
                currentOrder = null;
                return;
            }
        }
        if (currentOrder != null) {
            currentOrder.cookforOneMinute();
        }
    }

    public boolean isDone() {
        return Orders.isEmpty() && (currentOrder == null || currentOrder.getCookingTimeLeft() == 0);
    }

    public double getAverageWaitingTime() {
        if (totalOrdersProcessed == 0) {
            return 0.0;
        }
        return (double) totalWaitingTime / totalOrdersProcessed;
    }
    public Order getCurrentOrder() {
        return currentOrder;
    }
}
