package onlinefoodorder;

// Item inside an order
public class OrderItem {

    private MenuItem menuItem;
    private int qty;

    public OrderItem(MenuItem menuItem, int qty) {
        this.menuItem = menuItem;
        this.qty = qty;
    }

    public double total() {
        return menuItem.getPrice() * qty;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public void setMenuItem(MenuItem menuItem) {
        this.menuItem = menuItem;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    @Override
    public String toString() {
        return String.format("%s x%d (%.2f)", menuItem.getPrice(), qty, total());
    }
}
