public class Main{
    public static void main(String[] args) {
        Customer c1 = new Customer(1, 'A', 'B', 9);
        Customer c2 = new Customer(2, 'C', 'D', 10);
        Customer c3 = new Customer(3, 'E', 'F', 9);
        Customer c4 = new Customer(4, 'A', 'H', 12);

        BookingSystem bookingSystem = new BookingSystem(3);
        bookingSystem.bookTaxi(c1);
        bookingSystem.bookTaxi(c2);
        bookingSystem.bookTaxi(c3);
        bookingSystem.bookTaxi(c4);
        bookingSystem.displayTaxi();
    }
}