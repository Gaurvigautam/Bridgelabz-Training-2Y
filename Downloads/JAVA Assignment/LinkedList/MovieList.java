
class MovieList {

    class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;

        Node(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    Node head, tail;

    void addFirst(String t, String d, int y, double r) {
        Node node = new Node(t, d, y, r);

        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    void addLast(String t, String d, int y, double r) {
        Node node = new Node(t, d, y, r);

        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    void addAtPosition(int pos, String t, String d,
                       int y, double r) {
        if (pos < 1) return;

        if (pos == 1) {
            addFirst(t, d, y, r);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;

        if (temp == null) return;

        if (temp == tail) {
            addLast(t, d, y, r);
            return;
        }

        Node node = new Node(t, d, y, r);

        node.next = temp.next;
        node.prev = temp;
        temp.next.prev = node;
        temp.next = node;
    }

    void remove(String title) {
        Node temp = head;

        while (temp != null && !temp.title.equalsIgnoreCase(title))
            temp = temp.next;

        if (temp == null) return;

        if (temp == head) head = temp.next;
        else temp.prev.next = temp.next;

        if (temp == tail) tail = temp.prev;
        else temp.next.prev = temp.prev;

        temp.next = null;
        temp.prev = null;
    }

    void searchDirector(String director) {
        Node temp = head;

        while (temp != null) {
            if (temp.director.equalsIgnoreCase(director))
                System.out.println(temp.title + " " + temp.rating);

            temp = temp.next;
        }
    }

    void searchRating(double rating) {
        Node temp = head;

        while (temp != null) {
            if (temp.rating == rating)
                System.out.println(temp.title);

            temp = temp.next;
        }
    }

    void updateRating(String title, double rating) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title)) {
                temp.rating = rating;
                return;
            }
            temp = temp.next;
        }
    }

    void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.title + " " + temp.director
                    + " " + temp.year + " " + temp.rating);
            temp = temp.next;
        }
    }

    void displayReverse() {
        Node temp = tail;

        while (temp != null) {
            System.out.println(temp.title);
            temp = temp.prev;
        }
    }

    public static void main(String[] args) {
        MovieList list = new MovieList();

        list.addFirst("3 Idiots", "Rajkumar", 2009, 9.0);
        list.addLast("Dangal", "Nitesh", 2016, 8.5);
        list.addAtPosition(2, "PK", "Rajkumar", 2014, 8.2);

        list.displayForward();
        System.out.println("Reverse:");
        list.displayReverse();

        list.updateRating("PK", 9.0);
        list.remove("Dangal");
    }
}
