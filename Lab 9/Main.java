class BusReservation {
    int seats = 1;

   
    void bookSeat(String name) {
        if (seats > 0) {
            System.out.println(name + " is trying to book the seat.");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                System.out.println(e);
            }

            seats--;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed to book. Seat not available.");
        }
    }

   
    synchronized void bookSeatSync(String name) {
        if (seats > 0) {
            System.out.println(name + " is trying to book the seat.");

            seats--;
            System.out.println(name + " successfully booked the seat.");
        } else {
            System.out.println(name + " failed to book. Seat not available.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        super(name);
        this.bus = bus;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.bookSeatSync(getName());
        else
            bus.bookSeat(getName());
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        c1.join();
        c2.join();

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 3", true);
        Customer c4 = new Customer(bus2, "Customer 4", true);

        c3.start();
        c4.start();

        c3.join();
        c4.join();
    }
}