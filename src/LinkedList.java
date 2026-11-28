public class LinkedList<T> {
    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public void add(T data) {
        Node baru = new Node(data);
        if (head == null) {
            head = baru;
        } else {
            tail.next = baru;
        }
        tail = baru;
        size++;
    }

    public T get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index " + i + " di luar batas");
        }
        Node cur = head;
        for (int k = 0; k < i; k++) {
            cur = cur.next;
        }
        return cur.data;
    }

    public int size() { 
        return size; 
    }
    public boolean isEmpty() { 
        return size == 0; 
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(", ");
            cur = cur.next;
        }
        return sb.toString();
    }
}
