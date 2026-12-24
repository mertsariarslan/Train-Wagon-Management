package train;

import java.util.Objects;

public class DoublyLinkedList<E> implements Cloneable {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    public void addFirst(E data) {
        Node<E> node = new Node<>(data);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            node.setNext(head);
            head.setPrev(node);
            head = node;
        }
        size++;
    }

    public void addLast(E data) {
        Node<E> node = new Node<>(data);
        if (isEmpty()) {
            head = node;
            tail = node;
        } else {
            tail.setNext(node);
            node.setPrev(tail);
            tail = node;
        }
        size++;
    }

    public E removeFirst() {
        if (isEmpty()) {
            return null;
        }
        E data = head.getData();
        head = head.getNext();
        size--;
        if (head == null) {
            tail = null;
        } else {
            head.setPrev(null);
        }
        return data;
    }

    public E removeLast() {
        if (isEmpty()) {
            return null;
        }
        E data = tail.getData();
        tail = tail.getPrev();
        size--;
        if (tail == null) {
            head = null;
        } else {
            tail.setNext(null);
        }
        return data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void print() {
        Node<E> current = head;
        while (current != null) {
            System.out.println(current.getData());
            current = current.getNext();
        }
    }

    public boolean search(E data) {
        return search(head, data);
    }

    private boolean search(Node<E> current, E data) {
        if (current == null) {
            return false;
        }
        if (Objects.equals(current.getData(), data)) {
            return true;
        }
        return search(current.getNext(), data);
    }

    public boolean recursiveRemove(E data) {
        return recursiveRemove(head, data);
    }

    private boolean recursiveRemove(Node<E> current, E data) {
        if (current == null) {
            return false;
        }
        if (Objects.equals(current.getData(), data)) {
            if (current.getPrev() == null) {
                removeFirst();
            } else if (current.getNext() == null) {
                removeLast();
            } else {
                current.getPrev().setNext(current.getNext());
                current.getNext().setPrev(current.getPrev());
                size--;
            }
            return true;
        }
        return recursiveRemove(current.getNext(), data);
    }

    public void recursiveReverse() {
        Node<E> oldHead = head;
        reverse(head);
        head = tail;
        tail = oldHead;
    }

    private void reverse(Node<E> current) {
        if (current == null) {
            return;
        }
        Node<E> next = current.getNext();
        current.setNext(current.getPrev());
        current.setPrev(next);
        reverse(next);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoublyLinkedList<?> other) || size != other.size) {
            return false;
        }
        Node<E> first = head;
        Node<?> second = other.head;
        while (first != null) {
            if (!Objects.equals(first.getData(), second.getData())) {
                return false;
            }
            first = first.getNext();
            second = second.getNext();
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        Node<E> current = head;
        while (current != null) {
            result = 31 * result + Objects.hashCode(current.getData());
            current = current.getNext();
        }
        return result;
    }

    @Override
    public DoublyLinkedList<E> clone() {
        DoublyLinkedList<E> copy = new DoublyLinkedList<>();
        Node<E> current = head;
        while (current != null) {
            copy.addLast(current.getData());
            current = current.getNext();
        }
        return copy;
    }
}

