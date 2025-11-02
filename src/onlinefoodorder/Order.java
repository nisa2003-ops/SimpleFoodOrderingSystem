package onlinefoodorder;

import java.util.*;

// Order object
public class Order {

    private final String orderId;
    private final List<OrderItem> items;
    private final boolean isPriority;
    private final int priorityLevel; // higher = served earlier
    private final long timestamp; // used to preserve FIFO order ties
    private final String customerName;

    public Order(String orderId, List<OrderItem> items, boolean isPriority, int priorityLevel, long timestamp, String customerName) {
        this.orderId = orderId;
        this.items = new ArrayList<>(items);
        this.isPriority = isPriority;
        this.priorityLevel = priorityLevel;
        this.timestamp = timestamp;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public boolean isIsPriority() {
        return isPriority;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getTotal() {
        double sum = 0.0;
        for (OrderItem oi : items) {
            sum += oi.total();
        }
        return sum;
    }

    @Override
    public String toString() {
        String msg;

        msg = "\nOrder ID: " + orderId;
        msg += "\nCustomer: " + customerName;
        msg += "\nisPriority: " + isPriority;
        msg += "\nPriority Level: " + priorityLevel;
        msg += "\nTotal: " + getTotal();
        msg += "\nTimeStamp: " + timestamp + "\n";

        return msg;
    }

}
