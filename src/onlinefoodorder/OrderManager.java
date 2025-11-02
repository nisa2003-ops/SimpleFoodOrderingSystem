package onlinefoodorder;

import java.util.*;

public class OrderManager {

    // Menu stored as Linkedlist
    private LinkedList<MenuItem> menu = new LinkedList<>();

    // FIFO queue for non-prirority orders
    private ArrayDeque<Order> normalQueue = new ArrayDeque<>();

    // Priority queue for premium orders
    private PriorityQueue<Order> priorityQueue = new PriorityQueue<>(
            (Order o1, Order o2) -> {
                // 0(1)
                if (o1.getPriorityLevel() != o2.getPriorityLevel()) {
                    return Integer.compare(o1.getPriorityLevel(), o2.getPriorityLevel());
                }
                return Long.compare(o1.getTimestamp(), o2.getTimestamp());
            }
    );

    private List<Order> completedOrders = new ArrayList<>();
    private Deque<Action> undoStack = new ArrayDeque<>();
    private long orderCounter = 0;

    //Menu Management
    // O(1)
    public MenuItem addItem(String id, String name, double price) {
        MenuItem item = new MenuItem(id, name, price);
        menu.add(item);
        // Undo
        undoStack.push(new Action(ActionType.MENU_ADD, item, System.currentTimeMillis()));
        return item;
    }

    // O(n)
    public boolean removeItem(String id) {
        Iterator<MenuItem> it = menu.iterator(); // O(1)
        while (it.hasNext()) { // O(n)
            MenuItem mi = it.next();
            if (mi.getId().equals(id)) {
                it.remove(); // O(1)
                // Undo
                undoStack.push(new Action(ActionType.MENU_REMOVE, mi, System.currentTimeMillis()));
                return true;
            }
        }
        return false;
    }

    // O(n)
    public boolean editItem(String id, String newName, Double newPrice) {
        ListIterator<MenuItem> it = menu.listIterator(); // O(1)
        while (it.hasNext()) {
            MenuItem mi = it.next();
            if (mi.getId().equals(id)) {
                MenuItem oldCopy = new MenuItem(mi.getId(), mi.getName(), mi.getPrice());
                if (newName != null) {
                    mi.setName(newName);
                }
                if (newPrice != null) {
                    mi.setPrice(newPrice);
                }
                MenuItem newCopy = new MenuItem(mi.getId(), mi.getName(), mi.getPrice());
                // Undo
                undoStack.push(new Action(ActionType.MENU_EDIT, new MenuEdit(oldCopy, newCopy), System.currentTimeMillis()));
                return true;
            }
        }
        return false;
    }

    // O(n)
    public List<MenuItem> getMenuSnapshot() {
        return new ArrayList<>(menu);
    }

    // Order Operations
    // 0(1) - normal
    // O(n) - priority
    public Order placeOrder(String customerName, List<OrderItem> items, boolean isPriority, int priorityLevel) {
        String orderId = String.format("0%05d", ++orderCounter);
        long ts = System.currentTimeMillis();
        Order order = new Order(orderId, items, isPriority, priorityLevel, ts, customerName);
        if (isPriority) {
            priorityQueue.offer(order);
        } else {
            normalQueue.offer(order);
        }
        undoStack.push(new Action(ActionType.PLACE_ORDER, order, ts));
        System.out.println("Placed: " + order);
        return order;
    }

    // O(log n) if prority order served, O(1) for normal
    public Order serveNextOrder() {
        Order next = null;
        if (!priorityQueue.isEmpty()) {
            next = priorityQueue.poll();
        } else if (!normalQueue.isEmpty()) {
            next = normalQueue.poll();
        }

        if (next != null) {
            completedOrders.add(next);
            undoStack.push(new Action(ActionType.SERVE_ORDER, next, System.currentTimeMillis()));
            System.out.println("Servved" + next);
        } else {
            System.out.println("No orders to serve");
        }
        return next;
    }

    // Undo
    public boolean undoLastAction() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo");
            return false;
        }
        Action a = undoStack.pop();
        System.out.println("Undoing: " + a.getType());

        switch (a.getType()) {
            case PLACE_ORDER:
                return undoPlaceOrder((Order) a.getPayLoad()); // O(n)
            case SERVE_ORDER:
                return undoServeOrder((Order) a.getPayLoad()); // O(1)
            case MENU_ADD:
                return menu.removeIf(mi -> mi.getId().equals(((MenuItem) a.getPayLoad()).getId())); // O(n)
            case MENU_REMOVE:
                menu.add((MenuItem) a.getPayLoad()); // O(1)
                return true;
            case MENU_EDIT:
                MenuEdit rec = (MenuEdit) a.getPayLoad();
                for (MenuItem mi : menu) {
                    if (mi.getId().equals(rec.getOldItem().getId())) {
                        mi.setName(rec.getOldItem().getName());
                        mi.setPrice(rec.getOldItem().getPrice());
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }

    }

    // O(n) search + O(1) removal
    private boolean undoPlaceOrder(Order placed) {
        if (placed.isIsPriority()) {
            return priorityQueue.removeIf(o -> o.getOrderId().equals(placed.getOrderId()));
        } else {
            return normalQueue.removeIf(o -> o.getOrderId().equals(placed.getOrderId()));
        }
    }

    // O(1)
    private boolean undoServeOrder(Order served) {
        completedOrders.removeIf(o -> o.getOrderId().equals(served.getOrderId()));
        if (served.isIsPriority()) {
            priorityQueue.offer(served);
        } else {
            normalQueue.addFirst(served);
        }
        return true;
    }

    // Reports
    // O(n log n) merge sort over completed orders
    public Order[] endOfDaySortedByTotalDescending() {
        Order[] arr = completedOrders.toArray(new Order[0]);
        mergeSort(arr);
        return arr;
    }

    private void mergeSort(Order[] arr) {
        if (arr.length < 2) {
            return;
        }
        Order[] aux = new Order[arr.length];
        mergeSortRec(arr, aux, 0, arr.length - 1);
    }

    private void mergeSortRec(Order[] arr, Order[] aux, int l, int r) {
        if (l >= r) {
            return;
        }
        int m = (l + r) / 2;
        mergeSortRec(arr, aux, l, m);
        mergeSortRec(arr, aux, m + 1, r);
        merge(arr, aux, l, m, r);
    }

    private void merge(Order[] arr, Order[] aux, int l, int m, int r) {
        for (int k = l; k <= r; k++) {
            aux[k] = arr[k];
        }
        int i = l, j = m + 1, k = l;
        while (i <= m && j <= r) {
            double ti = aux[i].getTotal(), tj = aux[j].getTotal();
            if (ti > tj || (ti == tj)) {
                arr[k++] = aux[i++];
            } else {
                arr[k++] = aux[j++];
            }
        }
        while (i <= m) {
            arr[k++] = aux[i++];
        }
        while (j <= r) {
            arr[k++] = aux[j++];
        }
    }

    // Utilities
    public void printMenu() {
        System.out.println("---- MENU ----");
        for (MenuItem mi : menu) {
            System.out.println(mi);
        }
        System.out.println("--------------");
    }

    public void printQueues() {
        System.out.println("Priority: " + priorityQueue);
        System.out.println("\n");
        System.out.println("Normal: " + normalQueue);
        System.out.println("\n");
    }

    public int completedCount() {
        return completedOrders.size();
    }

}
