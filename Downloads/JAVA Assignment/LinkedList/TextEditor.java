
class TextEditor {

    class Node {
        String text;
        Node prev, next;

        Node(String text) {
            this.text = text;
        }
    }

    Node head, tail, current;
    int size = 0;
    final int LIMIT = 10;

    // Add new text state
    void write(String text) {

        Node node = new Node(text);

        // Remove redo history
        if (current != null) {
            current.next = null;
            tail = current;
        }

        if (tail == null) {
            head = tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }

        current = node;
        size++;

        // Maintain last 10 states
        if (size > LIMIT) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    // Undo operation
    void undo() {
        if (current != null && current.prev != null) {
            current = current.prev;
        } else {
            System.out.println("Nothing to undo");
        }
    }

    // Redo operation
    void redo() {
        if (current != null && current.next != null) {
            current = current.next;
        } else {
            System.out.println("Nothing to redo");
        }
    }

    // Display current text
    void display() {
        if (current == null) {
            System.out.println("Empty text");
        } else {
            System.out.println("Current Text: " + current.text);
        }
    }

    void displayHistory() {
        Node temp = head;

        while (temp != null) {
            System.out.println(temp.text);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        editor.write("Hello");
        editor.write("Hello Java");
        editor.write("Hello Java DSA");

        editor.display();

        editor.undo();
        editor.display();

        editor.redo();
        editor.display();

        System.out.println("History:");
        editor.displayHistory();

        editor.write("New Text");
        editor.display();
    }
}
