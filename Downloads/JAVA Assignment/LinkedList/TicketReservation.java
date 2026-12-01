
class TicketReservation {

    class Node {
        int ticketID;
        String customer, movie, seat, bookingTime;
        Node next;

        Node(int id, String c, String m,
             String s, String time) {
            ticketID = id;
            customer = c;
            movie = m;
            seat = s;
            bookingTime = time;
        }
    }

    Node head, tail;

    // Add ticket at end
    void addTicket(int id, String customer,
                   String movie, String seat, String time) {

        Node node = new Node(id, customer, movie, seat, time);

        if (head == null) {
            head = tail = node;
            node.next = head;
        } else {
            tail.next = node;
            tail = node;
            tail.next = head;
        }
    }

    // Remove ticket by ID
    void removeTicket(int id) {

        if (head == null) return;

        Node temp = head;
        Node prev = tail;

        do {
            if (temp.ticketID == id) {

                if (head == tail) {
                    head = tail = null;
                } else {
                    prev.next = temp.next;

                    if (temp == head)
                        head = temp.next;

                    if (temp == tail)
                        tail = prev;

                    tail.next = head;
                }

                temp.next = null;
                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);

        System.out.println("Ticket not found");
    }

    // Search customer
    void searchCustomer(String name) {
        if (head == null) return;

        Node temp = head;

        do {
            if (temp.customer.equalsIgnoreCase(name))
                System.out.println("Ticket ID: " + temp.ticketID);

            temp = temp.next;
        } while (temp != head);
    }

    // Search movie
    void searchMovie(String movie) {
        if (head == null) return;

        Node temp = head;

        do {
            if (temp.movie.equalsIgnoreCase(movie))
                System.out.println(temp.customer + " " + temp.seat);

            temp = temp.next;
        } while (temp != head);
    }

    // Display all tickets
    void display() {
        if (head == null) {
            System.out.println("No bookings");
            return;
        }

        Node temp = head;

        do {
            System.out.println(
                temp.ticketID + " " +
                temp.customer + " " +
                temp.movie + " " +
                temp.seat + " " +
                temp.bookingTime
            );

            temp = temp.next;

        } while (temp != head);
    }

    // Count tickets
    int countTickets() {
        if (head == null) return 0;

        int count = 0;
        Node temp = head;

        do {
            count++;
            temp = temp.next;
        } while (temp != head);

        return count;
    }

    public static void main(String[] args) {

        TicketReservation list = new TicketReservation();

        list.addTicket(101, "Gaurvi", "Avengers",
                "A1", "10:00 AM");

        list.addTicket(102, "Riya", "Avatar",
                "B2", "11:00 AM");

        list.addTicket(103, "Priya", "Avengers",
                "A3", "12:00 PM");

        System.out.println("All Tickets:");
        list.display();

        System.out.println("Search Customer:");
        list.searchCustomer("Gaurvi");

        System.out.println("Search Movie:");
        list.searchMovie("Avengers");

        System.out.println("Total Tickets: " + list.countTickets());

        list.removeTicket(102);

        System.out.println("After Deletion:");
        list.display();
    }
}
