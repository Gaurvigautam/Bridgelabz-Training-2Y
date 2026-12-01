
class TaskScheduler {

    class Node {
        int id, priority;
        String name, dueDate;
        Node next;

        Node(int id, String name, int priority, String date) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = date;
        }
    }

    Node head, tail, current;

    void addFirst(int id, String name, int priority, String date) {
        Node node = new Node(id, name, priority, date);

        if (head == null) {
            head = tail = node;
            node.next = node;
        } else {
            node.next = head;
            head = node;
            tail.next = head;
        }

        if (current == null) current = head;
    }

    void addLast(int id, String name, int priority, String date) {
        Node node = new Node(id, name, priority, date);

        if (head == null) {
            addFirst(id, name, priority, date);
            return;
        }

        tail.next = node;
        tail = node;
        tail.next = head;
    }

    void addAtPosition(int pos, int id, String name,
                       int priority, String date) {
        if (pos < 1) return;

        if (pos == 1) {
            addFirst(id, name, priority, date);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != tail; i++)
            temp = temp.next;

        if (temp == tail) {
            addLast(id, name, priority, date);
            return;
        }

        Node node = new Node(id, name, priority, date);
        node.next = temp.next;
        temp.next = node;
    }

    void remove(int id) {
        if (head == null) return;

        Node temp = head;
        Node prev = tail;

        do {
            if (temp.id == id) {

                if (temp == head && temp == tail) {
                    head = tail = current = null;
                } else {
                    prev.next = temp.next;

                    if (temp == head) head = temp.next;
                    if (temp == tail) tail = prev;
                    if (temp == current) current = temp.next;

                    tail.next = head;
                }

                return;
            }

            prev = temp;
            temp = temp.next;

        } while (temp != head);
    }

    void viewCurrent() {
        if (current == null) {
            System.out.println("No tasks");
            return;
        }

        System.out.println("Current Task: " + current.name);
        current = current.next;
    }

    void searchPriority(int priority) {
        if (head == null) return;

        Node temp = head;

        do {
            if (temp.priority == priority)
                System.out.println(temp.name);

            temp = temp.next;
        } while (temp != head);
    }

    void display() {
        if (head == null) return;

        Node temp = head;

        do {
            System.out.println(temp.id + " " + temp.name
                    + " " + temp.priority + " " + temp.dueDate);

            temp = temp.next;
        } while (temp != head);
    }

    public static void main(String[] args) {
        TaskScheduler list = new TaskScheduler();

        list.addFirst(1, "Study Java", 1, "10-12-2026");
        list.addLast(2, "Complete DSA", 2, "12-12-2026");
        list.addAtPosition(2, 3, "Practice", 1, "15-12-2026");

        list.display();

        list.viewCurrent();
        list.searchPriority(1);
        list.remove(2);
    }
}
