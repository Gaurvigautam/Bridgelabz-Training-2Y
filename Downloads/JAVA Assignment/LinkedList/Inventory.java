
class Inventory {

    class Node {
        int id, quantity;
        String name;
        double price;
        Node next;

        Node(int id, String name, int quantity, double price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }
    }

    Node head;

    void addFirst(int id, String name, int q, double price) {
        Node node = new Node(id, name, q, price);
        node.next = head;
        head = node;
    }

    void addLast(int id, String name, int q, double price) {
        Node node = new Node(id, name, q, price);

        if (head == null) {
            head = node;
            return;
        }

        Node temp = head;
        while (temp.next != null) temp = temp.next;

        temp.next = node;
    }

    void addAtPosition(int pos, int id, String name,
                       int q, double price) {
        if (pos < 1) return;

        if (pos == 1) {
            addFirst(id, name, q, price);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++)
            temp = temp.next;

        if (temp == null) return;

        Node node = new Node(id, name, q, price);
        node.next = temp.next;
        temp.next = node;
    }

    void remove(int id) {
        if (head == null) return;

        if (head.id == id) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id)
            temp = temp.next;

        if (temp.next != null)
            temp.next = temp.next.next;
    }

    void updateQuantity(int id, int quantity) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                temp.quantity = quantity;
                return;
            }
            temp = temp.next;
        }
    }

    void searchID(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println(temp.name + " " + temp.quantity);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Item not found");
    }

    void searchName(String name) {
        Node temp = head;

        while (temp != null) {
            if (temp.name.equalsIgnoreCase(name))
                System.out.println(temp.id + " " + temp.price);

            temp = temp.next;
        }
    }

    void totalValue() {
        double total = 0;
        Node temp = head;

        while (temp != null) {
            total += temp.price * temp.quantity;
            temp = temp.next;
        }

        System.out.println("Total Inventory Value: " + total);
    }

    // Sort by name or price, ascending or descending
    void sort(boolean byName, boolean ascending) {

        if (head == null) return;

        for (Node i = head; i != null; i = i.next) {

            for (Node j = i.next; j != null; j = j.next) {

                boolean swap;

                if (byName) {
                    int cmp = i.name.compareToIgnoreCase(j.name);
                    swap = ascending ? cmp > 0 : cmp < 0;
                } else {
                    swap = ascending ? i.price > j.price
                                     : i.price < j.price;
                }

                if (swap) {
                    int id = i.id;
                    String name = i.name;
                    int q = i.quantity;
                    double p = i.price;

                    i.id = j.id;
                    i.name = j.name;
                    i.quantity = j.quantity;
                    i.price = j.price;

                    j.id = id;
                    j.name = name;
                    j.quantity = q;
                    j.price = p;
                }
            }
        }
    }

    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.quantity + " " + temp.price);

            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Inventory list = new Inventory();

        list.addFirst(1, "Laptop", 5, 50000);
        list.addLast(2, "Mouse", 10, 500);
        list.addAtPosition(2, 3, "Keyboard", 4, 1000);

        list.display();

        list.totalValue();
        list.updateQuantity(1, 8);
        list.searchID(2);

        System.out.println("Sorted by price:");
        list.sort(false, true);
        list.display();
    }
}
