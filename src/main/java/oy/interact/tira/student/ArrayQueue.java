package oy.interact.tira.student;

import oy.interact.tira.util.QueueInterface;

public class ArrayQueue<E> implements QueueInterface<E> {

    private static final int DEFAULT_QUEUE_SIZE = 32;
    private Object[] itemArray;
    private int count, head, tail;

    public ArrayQueue() {
        itemArray = new Object[DEFAULT_QUEUE_SIZE];
        count = 0;
        head = 0;
        tail = 0;
    }

    public ArrayQueue(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0");
        }
        itemArray = new Object[size];
        count = 0;
        head = 0;
        tail = 0;
    }

    @Override
    public int capacity() {
        return itemArray.length;
    }

    @Override
    public void clear() {
        itemArray = new Object[DEFAULT_QUEUE_SIZE];
        count = 0;
        head = 0;
        tail = 0;
    }

    @Override
    public E dequeue() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }
        @SuppressWarnings("unchecked")
        E headElement = (E) itemArray[head]; // Get the head-element
        itemArray[head] = null; // Clear the reference
        head = (head + 1) % itemArray.length;
        count--;

        return headElement;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E element() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        return (E) itemArray[head];
    }

    @Override
    public void enqueue(E element) throws OutOfMemoryError, NullPointerException {
        if (element == null) {
            throw new NullPointerException("Cannot add null element to the queue.");
        }
        if (count == itemArray.length) {
            Object[] newArray = new Object[itemArray.length * 2]; // Create new array with double the size

            for (int i = 0; i < count; i++) {
                newArray[i] = itemArray[(head + i) % itemArray.length];
            }
            itemArray = newArray; // Replace itemArray with newArray
            head = 0;
            tail = count;
        }

        itemArray[tail] = element; // Add element to itemArray[tail]
        tail = (tail + 1) % itemArray.length;
        count++; // Increase count
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder();
        result.append("["); // Opening bracket

        for (int i = 0; i < count; i++) {
            result.append(itemArray[(head + i) % itemArray.length]); // Add current element
            if (i < count - 1) { // Adding comma and space after each array item
                result.append(", ");
            }
        }

        result.append("]"); // Closing bracket
        return result.toString();
    }

}
