package h2;

public class SimpleList {

    private Node head;

    public SimpleList() {
        this.head = new Node(Integer.MIN_VALUE);
    }

    public Node getFirst() {
        return head.next;
    }

    public Node getLast() {
        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        if (current == head) {
            return null;
        }

        return current;
    }

    public void append(int newValue) {
        Node newNode = new Node(newValue);
        Node last = getLast();

        if (last == null) {
            head.next = newNode;
        } else {
            last.next = newNode;
        }
    }
    public Node findFirst(int value) {
        Node current = head.next;

        while (current != null) {
            if (current.value == value) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public boolean insertAfter(int prevValue, int newValue) {
        Node target = findFirst(prevValue);

        if (target == null) {
            return false;
        }

        Node newNode = new Node(newValue);
        newNode.next = target.next;
        target.next = newNode;

        return true;
    }

    public boolean delete(int value) {
        Node current = head;

        while (current.next != null) {
            if (current.next.value == value) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }
}
