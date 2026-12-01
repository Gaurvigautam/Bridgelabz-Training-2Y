
class Library {

    class Node {
        int id;
        String title, author, genre;
        boolean available;
        Node prev, next;

        Node(int id, String title, String author,
             String genre, boolean available) {
            this.id = id;
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.available = available;
        }
    }

    Node head, tail;

    void addFirst(int id, String t, String a,
                  String g, boolean status) {
        Node node = new Node(id, t, a, g, status);

        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
    }

    void addLast(int id, String t, String a,
                 String g, boolean status) {
        Node node = new Node(id, t, a, g, status);

        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    void addAtPosition(int pos, int id, String t,
                       String a, String g, boolean status) {
        if (pos < 1) return;

        if (pos == 1) {
            addFirst(id, t, a, g, status);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;

        if (temp == null) return;

        if (temp == tail) {
            addLast(id, t, a, g, status);
            return;
        }

        Node node = new Node(id, t, a, g, status);

        node.next = temp.next;
        node.prev = temp;
        temp.next.prev = node;
        temp.next = node;
    }

    void remove(int id) {
        Node temp = head;

        while (temp != null && temp.id != id)
            temp = temp.next;

        if (temp == null) return;

        if (temp == head) head = temp.next;
        else temp.prev.next = temp.next;

        if (temp == tail) tail = temp.prev;
        else temp.next.prev = temp.prev;

        temp.next = null;
        temp.prev = null;
    }

    void searchTitle(String title) {
        Node temp = head;

        while (temp != null) {
            if (temp.title.equalsIgnoreCase(title))
                System.out.println(temp.id + " " + temp.author);

            temp = temp.next;
        }
    }

    void searchAuthor(String author) {
        Node temp = head;

        while (temp != null) {
            if (temp.author.equalsIgnoreCase(author))
                System.out.println(temp.title);

            temp = temp.next;
        }
    }

    void updateStatus(int id, boolean status) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.available = status;
                return;
            }
            temp = temp.next;
        }
    }

    void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.title
                    + " " + temp.author + " " + temp.available);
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

    int countBooks() {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            temp = temp.next;
        }

        return count;
    }

    public static void main(String[] args) {
        Library list = new Library();

        list.addFirst(1, "Java", "James", "Programming", true);
        list.addLast(2, "Python", "Guido", "Programming", false);
        list.addAtPosition(2, 3, "DSA", "Mark", "Education", true);

        list.displayForward();

        System.out.println("Total Books: " + list.countBooks());

        list.updateStatus(2, true);
        list.searchAuthor("James");

        System.out.println("Reverse:");
        list.displayReverse();

        list.remove(1);
    }
}
