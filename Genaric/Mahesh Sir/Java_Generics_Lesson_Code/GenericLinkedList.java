import java.util.Iterator;
import java.util.NoSuchElementException;

// Section 10: A generic singly linked list that works with the for-each loop
public class GenericLinkedList<T> implements Iterable<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public void addLast(T item) {
        Node<T> newNode = new Node<>(item);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public void addFirst(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        Node<T> current = head;
        for (int step = 0; step < index; step++) {
            current = current.next;
        }
        T item = current.data;
        return item;
    }

    public boolean contains(T target) {
        Node<T> current = head;
        while (current != null) {
            boolean matches = (current.data == null) ? (target == null) : current.data.equals(target);
            if (matches) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        Iterator<T> listIterator = new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                boolean more = (current != null);
                return more;
            }

            @Override
            public T next() {
                if (current == null) {
                    throw new NoSuchElementException();
                }
                T item = current.data;
                current = current.next;
                return item;
            }
        };
        return listIterator;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            builder.append(current.data);
            if (current.next != null) {
                builder.append(" -> ");
            }
            current = current.next;
        }
        builder.append("]");
        String description = builder.toString();
        return description;
    }
}
