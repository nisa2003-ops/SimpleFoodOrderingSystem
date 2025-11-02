package onlinefoodorder;

public class Action {

    private ActionType type;
    private Object payLoad;
    private long timeStamp; // When the action happend

    public Action(ActionType type, Object payLoad, long timeStamp) {
        this.type = type;
        this.payLoad = payLoad;
        this.timeStamp = timeStamp;
    }

    @Override
    public String toString() {
        return "Action{" + "type=" + type + ", payLoad=" + payLoad + ", timeStamp=" + timeStamp + '}';
    }

    public ActionType getType() {
        return type;
    }

    public void setType(ActionType type) {
        this.type = type;
    }

    public Object getPayLoad() {
        return payLoad;
    }

    public void setPayLoad(Object payLoad) {
        this.payLoad = payLoad;
    }

    public long getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }
    
    

}

// Payload shapes used:
// PLACE_ORDER -> Order
// SERVE_ORDER -> Order 
// MENU_ADD -> MenuItem
// MENU_REMOVE -> MenuItem
// MENU_EDIT -> MenuEditRecord 
