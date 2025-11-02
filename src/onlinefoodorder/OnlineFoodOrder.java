package onlinefoodorder;

import java.util.*;

public class OnlineFoodOrder {

    public static void main(String[] args) throws InterruptedException {
        OrderManager om = new OrderManager();

        long start = System.currentTimeMillis();

        // Populate menu
        om.addItem("M001", "Fried Rice", 1000.00);
        om.addItem("M002", "Kottu", 850.00);
        om.addItem("M003", "Pasta", 600.00);
        om.addItem("M004", "Burger", 700.00);
        om.addItem("M005", "Pizza", 1200.00);

        System.out.println("Initial Menu:");
        om.printMenu();

        // Edit and remove
        om.editItem("M004", "Submarine", 800.00);
        om.removeItem("M003");
        om.addItem("M006", "Lasagna", 1100.00);

        // Orders
        List<OrderItem> items1 = Arrays.asList(
                new OrderItem(find(om, "M001"), 1),
                new OrderItem(find(om, "M004"), 1)
        );

        List<OrderItem> items2 = Arrays.asList(
                new OrderItem(find(om, "M002"), 2)
        );

        List<OrderItem> items3 = Arrays.asList(
                new OrderItem(find(om, "M006"), 1),
                new OrderItem(find(om, "M005"), 1)
        );

        List<OrderItem> items4 = Arrays.asList(
                new OrderItem(find(om, "M006"), 1),
                new OrderItem(find(om, "M002"), 1)
        );

        List<OrderItem> items5 = Arrays.asList(
                new OrderItem(find(om, "M001"), 1),
                new OrderItem(find(om, "M005"), 1)
        );

        om.placeOrder("Nimal", items1, false, 0);
        Thread.sleep(1);
        om.placeOrder("Kamal", items2, false, 0);
        Thread.sleep(1);
        om.placeOrder("Sunimal", items3, true, 5);
        Thread.sleep(1);
        om.placeOrder("Kasun", items4, true, 2);
        Thread.sleep(1);
        om.placeOrder("Amal", items5, false, 0);

        System.out.println("\nQueues before serving:");
        om.printQueues();

        // Serve and undo demo
        om.serveNextOrder();
        om.serveNextOrder();
        om.serveNextOrder();
        System.out.println("\nUndo last serve:");
        om.undoLastAction();

        System.out.println("\nUndo last menu action:");
        om.undoLastAction();

        // Serve remaining orders
        while (om.serveNextOrder() != null) {
        }

        // Report
        System.out.println("\nEnd-of-Day Report:");
        Order[] report = om.endOfDaySortedByTotalDescending();
        int rank = 1;
        for (Order o : report) {
            System.out.printf("%d) %s - %.2f\n", rank++, o.getOrderId(), o.getTotal());
        }

        long end = System.currentTimeMillis();
        System.out.println("\nExecution Time: " + (end - start) + " ms");

    }

    private static MenuItem find(OrderManager om, String id) {
        for (MenuItem mi : om.getMenuSnapshot()) {
            if (mi.getId().equals(id)) {
                return mi;
            }
        }
        return null;
    }

}
