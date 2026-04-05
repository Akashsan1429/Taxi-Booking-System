public class Customer {
    private int customer_id;
    private char pick_up;
    private char drop_down;
    private int pickup_time;

    Customer(int id, char pick_up, char drop_down, int pickup_time) {
        this.customer_id = id;
        this.pick_up = pick_up;
        this.drop_down = drop_down;
        this.pickup_time = pickup_time;
    }

    public char getDrop_down() {
        return drop_down;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public char getPick_up() {
        return pick_up;
    }

    public int getPickup_time() {
        return pickup_time;
    }


}
