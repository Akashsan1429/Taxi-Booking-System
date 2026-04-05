public class Booking {
    private int booking_id;
    private int drop_time;
    private int charges;
    private Customer customer;

    Booking(int booking_id, int drop_time, int charges, Customer customer) {
        this.booking_id = booking_id;
        this.drop_time = drop_time;
        this.charges = charges;
        this.customer = customer;
    }
    public int getBooking_id() {
        return booking_id;
    }

    public int getCharges() {
        return charges;
    }

    public int getDrop_time() {
        return drop_time;
    }

    public Customer getCustomer() {
        return customer;
    }

    public int getCustomer_id() {
        return customer.getCustomer_id();
    }

    public char getPick_up() {
        return customer.getPick_up();
    }

    public int  getPickup_time() {
        return customer.getPickup_time();
    }

    public char getDrop_down() {
        return customer.getDrop_down();
    }
}
