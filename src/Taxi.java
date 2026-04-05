import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;

public class Taxi {
    private int taxi_id;
    private char curr_spot;
    private int free_time;
    private int earnings;
    private List<Booking> booking;

    Taxi(int taxi_id) {
        this.taxi_id = taxi_id;
        this.curr_spot = 'A';
        this.free_time = 0;
        this.earnings = 0;
        this.booking = new ArrayList<>();
    }

    public boolean isfree(char pick_up, int pickup_time) {
        int travel_time = Math.abs(pick_up - curr_spot);
        if (free_time + travel_time <= pickup_time) {
            return true;
        }
        return false;
    }

    public void assignBooking(Booking b) {
        booking.add(b);
    }

    public int getTaxi_id() {
        return taxi_id;
    }

    public char getCurr_spot() {
        return curr_spot;
    }

    public int getEarnings() {
        return earnings;
    }

    public int getFree_time() {
        return free_time;
    }

    public List<Booking> getBooking() {
        return booking;
    }

    public void setFree_time(int free_time) {
        this.free_time = free_time;
    }

    public void setEarnings(int earnings) {
        this.earnings = earnings;
    }
}
