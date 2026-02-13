package org.studyeasy;
class TicketCounter {

    int availableTickets = 5;

    // Thread-safe booking
    public synchronized void bookTicket(String userName, int ticketsRequested) {

        System.out.println(userName + " trying to book " + ticketsRequested + " ticket(s)");

        if (availableTickets >= ticketsRequested) {

            try {
                Thread.sleep(1000); // simulate delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availableTickets -= ticketsRequested;
            System.out.println(userName + " booked successfully!");
            System.out.println("Remaining tickets: " + availableTickets);
        } else {
            System.out.println(userName + " - Not enough tickets available.");
        }
    }
}

class UserThread extends Thread {

    TicketCounter counter;
    String userName;
    int tickets;

    UserThread(TicketCounter counter, String userName, int tickets) {
        this.counter = counter;
        this.userName = userName;
        this.tickets = tickets;
    }

    @Override
    public void run() {
        counter.bookTicket(userName, tickets);
    }
}

public class TicketBookingSimulation {

    public static void main(String[] args) {

        TicketCounter counter = new TicketCounter();

        UserThread user1 = new UserThread(counter, "User-1", 3);
        UserThread user2 = new UserThread(counter, "User-2", 3);

        user1.start();
        user2.start();
    }
}
