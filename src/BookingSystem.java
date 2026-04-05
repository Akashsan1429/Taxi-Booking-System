import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Booking> bookings;
    private List<Taxi> taxi;
    int booking_Id = 1;

    BookingSystem(int taxiCount) {
        taxi = new ArrayList();
        bookings = new ArrayList<>();
        for (int i = 0; i < taxiCount; i ++) {
            taxi.add(new Taxi(i + 1));
        }
    }

    private int calculateCharge(char pickup, char drop) {
        int distance = Math.abs(pickup - drop) * 15;
        int charge = 100;

        if (distance > 5) {
            charge += (distance - 5) * 10;
        }
        return charge;
    }

    Taxi findTaxi(char pickup, int pickup_time) {
        List<Taxi>freeTaxiList = new ArrayList();
        for (Taxi taxi1 : taxi) {
            if(taxi1.isfree(pickup, pickup_time)) {
                freeTaxiList.add(taxi1);
            }
        }
        if (freeTaxiList.isEmpty()) {
            return null;
        }
        int minDistance = Integer.MAX_VALUE;
        Taxi taxi = null;
        for (Taxi taxi1 : freeTaxiList) {
            int distance = Math.abs(pickup - taxi1.getCurr_spot());
            minDistance = Math.min(minDistance, distance);
        }

        List<Taxi>closeTaxiList = new ArrayList();
        for (Taxi taxi1 : freeTaxiList) {
            int distance = Math.abs(pickup - taxi1.getCurr_spot());
            if (distance == minDistance) {
                closeTaxiList.add(taxi1);
            }
        }

        Taxi selected = closeTaxiList.get(0);
        for (Taxi taxi1 : closeTaxiList) {
            if (taxi1.getEarnings() < selected.getEarnings()) {
                selected = taxi1;
            }
        }
        return selected;
    }

    void bookTaxi (Customer customer) {
        Taxi selected = findTaxi(customer.getPick_up(), customer.getPickup_time());
        if (selected == null) {
            System.out.println("No taxi with this pick up time found");
            return;
        }
        int travel_time = Math.abs(customer.getPick_up()- customer.getDrop_down());
        int drop_time = customer.getPickup_time() + travel_time;
        int charges = calculateCharge(customer.getPick_up(), customer.getDrop_down());
        Booking booking = new Booking(booking_Id, drop_time, charges, customer);
        booking_Id ++;
        selected.assignBooking(booking);
        selected.setFree_time(drop_time);
        selected.setEarnings(selected.getEarnings() + charges);
        bookings.add(booking);
        System.out.println("Booking " + booking.getBooking_id() + " has been booked successfully to Taxi"+selected.getTaxi_id());
    }

    void displayTaxi() {
        for (Taxi taxi1 : taxi) {
            System.out.println("Taxi-"+taxi1.getTaxi_id() + " Earnings : "+ taxi1.getEarnings());
            System.out.println("Booking Id\tCustomer Id\tFrom\tTo\tPickup Time\tDrop Time\tTotal Charge");
            for (Booking b : taxi1.getBooking()) {
                System.out.println(booking_Id+"\t\t\t"+b.getCustomer_id()+"\t\t\t"+b.getPick_up()+"\t\t"+b.getDrop_down()+"\t\t"+b.getPickup_time()+"\t\t"+b.getDrop_time()+"\t\t"+ calculateCharge(b.getPick_up(), b.getDrop_down()));
            }
        }
    }
}
