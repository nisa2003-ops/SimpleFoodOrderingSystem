package onlinefoodorder;

public class MenuEdit {

    private MenuItem oldItem;
    private MenuItem newItem;

    public MenuEdit(MenuItem oldItem, MenuItem newItem) {
        this.oldItem = oldItem;
        this.newItem = newItem;
    }

    public MenuItem getOldItem() {
        return oldItem;
    }

    public void setOldItem(MenuItem oldItem) {
        this.oldItem = oldItem;
    }

    public MenuItem getNewItem() {
        return newItem;
    }

    public void setNewItem(MenuItem newItem) {
        this.newItem = newItem;
    }
    
    

}
