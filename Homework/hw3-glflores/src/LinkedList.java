public class LinkedList<T> implements List<T> {
    /**
     * Returns a string representation of this List
     * @return a string representation of this List
     */

    int size;
    Node head;

    public LinkedList() {
        head = null;
        size = 0;
    }

    @Override
    public void add(T e) {
        if (size == 0) {
            head = new Node(e);
        }
        else {
            Node current = head;
            for (int i = 0; current.next != null; i++) {
                current = current.next;
            }
            current.next = new Node(e);
        }
        size ++;
    }

    @Override
    public T get(int index) {
        Node current = head;
        for(int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    @Override
    public T remove(int index) {
        Node current = head;
        Node previous = null;

        if (size == 1 || index == 0) {
            head = current.next;
        } else {
            for (int i = 0; i < index; i++) {
                previous = current;
                current = current.next;
            }
            previous.next = current.next;
        }
        size --;
        return current.data;
    }

    @Override
    public int size() {
        return size;
    }

    private class Node {
        T data;
        Node next;

        public Node(T element) {
            data = element;
            next = null;
        }
    }

    public String toString() {
        StringBuffer sb = new StringBuffer();
        sb.append("[");
        for (int i=0; i<this.size(); i++) {
            sb.append(this.get(i));
            sb.append(", ");
        }
        sb.deleteCharAt(sb.lastIndexOf(","));
        sb.append("]");
        return sb.toString();
    }
}
