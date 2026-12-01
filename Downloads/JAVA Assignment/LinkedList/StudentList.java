
class StudentList {

    class Node {
        int roll;
        String name;
        int age;
        String grade;
        Node next;

        Node(int roll, String name, int age, String grade) {
            this.roll = roll;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    Node head;

    // Insert at beginning
    void addFirst(int roll, String name, int age, String grade) {
        Node newNode = new Node(roll, name, age, grade);
        newNode.next = head;
        head = newNode;
    }

    // Insert at end
    void addLast(int roll, String name, int age, String grade) {
        Node newNode = new Node(roll, name, age, grade);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Insert at position (1-based)
    void addAtPosition(int pos, int roll, String name,
                       int age, String grade) {
        if (pos < 1) return;

        if (pos == 1) {
            addFirst(roll, name, age, grade);
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        Node newNode = new Node(roll, name, age, grade);
        newNode.next = temp.next;
        temp.next = newNode;
    }

    // Delete by roll number
    void delete(int roll) {
        if (head == null) return;

        if (head.roll == roll) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.roll != roll) {
            temp = temp.next;
        }

        if (temp.next != null) {
            temp.next = temp.next.next;
        }
    }

    // Search student
    void search(int roll) {
        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                System.out.println("Found: " + temp.name);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    // Update grade
    void updateGrade(int roll, String grade) {
        Node temp = head;

        while (temp != null) {
            if (temp.roll == roll) {
                temp.grade = grade;
                System.out.println("Grade updated");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found");
    }

    // Display all students
    void display() {
        Node temp = head;

        while (temp != null) {
            System.out.println(
                temp.roll + " " + temp.name + " " +
                temp.age + " " + temp.grade
            );
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        StudentList list = new StudentList();

        list.addFirst(1, "Gaurvi", 20, "A");
        list.addLast(2, "Riya", 21, "B");
        list.addAtPosition(2, 3, "Priya", 20, "A");

        list.display();

        list.search(2);
        list.updateGrade(2, "A+");
        list.delete(1);

        System.out.println("After deletion:");
        list.display();
    }
}
