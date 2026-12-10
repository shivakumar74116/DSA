import java.util.NoSuchElementException;

// Section 10: A generic stack built on a linked list of Node<T>
public class GenericStack<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> topNode;
    private int size;

    public void push(T item) {
        Node<T> newNode = new Node<>(item, topNode);
        topNode = newNode;
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        T removedItem = topNode.data;
        topNode = topNode.next;
        size--;
        return removedItem;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        T topItem = topNode.data;
        return topItem;
    }

    public boolean isEmpty() {
        boolean empty = (size == 0);
        return empty;
    }

    public int size() {
        return size;
    }
}
