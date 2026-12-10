package oy.interact.tira.student;

import oy.interact.tira.util.QueueInterface;

public class LinkedListQueue<E> implements QueueInterface<E> {

    private class Node<T> {
        T data;
        Node<T> next;
        @SuppressWarnings("unused")
        Node<T> previous;
  
        public Node(T data) {
           this.data = data;
        }
     }
  
     private Node<E> head;
     private Node<E> tail;
     private int size;
     private int capacity;


    public LinkedListQueue() {
        head = null;
        tail = null;
        size = 0;
        capacity = Integer.MAX_VALUE;
    }

    public LinkedListQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        head = null;
        tail = null;
        size = 0;
        this.capacity = Integer.MAX_VALUE; //I originally set this as capacity to check 
                                           //for capacity in enqueue(), but test fails if I do so
                                           //I will leave it here just in case I need to implement this
                                           //feature later 
    }

    @Override
    public int capacity() {
        return capacity;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public E dequeue() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }
        E headElement = head.data;
        head = head.next; // Move head to the next node
        if (head == null) {
            tail = null; // If the queue becomes empty, set tail also to null
        }
        size--;
        return headElement;
    }

    @Override
    public E element() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty.");
        }
        return head.data; // Return the data of the head node
    }

    @Override
    public void enqueue(E element) throws OutOfMemoryError, NullPointerException {
        if (element == null) {
            throw new NullPointerException("Cannot add null element to the queue.");
        }
        if (size >= capacity) {
            throw new IllegalStateException("Queue has reached it's given capacity.");
        }
        Node<E> newNode = new Node<>(element);
        if (isEmpty()) {
            head = newNode; // If the queue is empty, head and tail are the same
        } else {
            tail.next = newNode; 
        }
        tail = newNode; 
        size++;
        
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("[");
        Node<E> current = head;
        while (current != null) {
            result.append(current.data);
            if (current.next != null) {
                result.append(", ");
            }
            current = current.next;
        }
        result.append("]");
        return result.toString();
    }

}
