
import java.util.*;

class RoundRobin {

    class Node {
        int id, burst, remaining, priority;
        Node next;

        Node(int id, int burst, int priority) {
            this.id = id;
            this.burst = burst;
            this.remaining = burst;
            this.priority = priority;
        }
    }

    Node head, tail;

    void addProcess(int id, int burst, int priority) {
        Node node = new Node(id, burst, priority);

        if (head == null) {
            head = tail = node;
            node.next = node;
        } else {
            tail.next = node;
            tail = node;
            tail.next = head;
        }
    }

    void display() {
        if (head == null) {
            System.out.println("No processes");
            return;
        }

        Node temp = head;

        do {
            System.out.print("P" + temp.id +
                    "(Remaining: " + temp.remaining + ") -> ");
            temp = temp.next;
        } while (temp != head);

        System.out.println("(Back to start)");
    }

    void schedule(int quantum) {

        if (head == null || quantum <= 0) return;

        int time = 0;
        int totalWaiting = 0;
        int totalTurnaround = 0;
        int completed = 0;
        int total = 0;

        Node temp = head;

        do {
            total++;
            temp = temp.next;
        } while (temp != head);

        int[] waiting = new int[1000];
        int[] turnaround = new int[1000];

        while (head != null) {

            Node current = head;
            Node prev = tail;

            do {
                int executed = Math.min(quantum, current.remaining);

                current.remaining -= executed;
                time += executed;

                if (current.remaining == 0) {

                    turnaround[current.id] = time;
                    waiting[current.id] =
                            time - current.burst;

                    totalTurnaround += turnaround[current.id];
                    totalWaiting += waiting[current.id];

                    completed++;

                    System.out.println("Completed Process: P" + current.id);

                    if (current == head && current == tail) {
                        head = tail = null;
                        break;
                    }

                    prev.next = current.next;

                    if (current == head)
                        head = current.next;

                    if (current == tail)
                        tail = prev;

                    tail.next = head;

                    current = prev.next;

                } else {
                    prev = current;
                    current = current.next;
                }

            } while (current != head && head != null);

            System.out.println("After round:");
            display();
        }

        System.out.println("Average Waiting Time: " +
                (double) totalWaiting / total);

        System.out.println("Average Turnaround Time: " +
                (double) totalTurnaround / total);
    }

    public static void main(String[] args) {

        RoundRobin rr = new RoundRobin();

        rr.addProcess(1, 5, 1);
        rr.addProcess(2, 3, 2);
        rr.addProcess(3, 7, 1);

        rr.schedule(2);
    }
}
