package oy.interact.tira.student;

import oy.interact.tira.util.StackInterface;

public class StackImplementation<E> implements StackInterface<E> {
    
    private static final int DEFAULT_STACK_SIZE = 32;
    private Object [] itemArray;
    private int count;
    
    
    public StackImplementation() {
        itemArray = new Object[DEFAULT_STACK_SIZE];
        count = 0;
    }

    public StackImplementation(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0");
        }
        itemArray = new Object[size];
        count = 0;
    }

    @Override
    public int capacity() {
        return itemArray.length;
    }

    @Override
    public void clear() {
        itemArray = new Object[DEFAULT_STACK_SIZE];
        count = 0;
    }

    @Override
    public boolean isEmpty() {
            return count == 0;  
    }

    @SuppressWarnings("unchecked")
    @Override
    public E peek() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty, cannot peek.");
        }
        return (E) itemArray[count - 1];
    }

    @Override
    public E pop() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty, cannot pop.");
        }
        @SuppressWarnings("unchecked")
        E topElement = (E) itemArray[--count]; // Decrease count and get the top-most element
        itemArray[count] = null; // Clear the reference
        return topElement;
    }

    @Override
    public void push(E element) throws OutOfMemoryError, NullPointerException {
        if (element == null) {
            throw new NullPointerException("Cannot push null element onto the stack.");
        }
        if (count == itemArray.length) {
            Object[] newArray = new Object[itemArray.length * 2]; // Create new array with double the size
    
            for (int i = 0; i < itemArray.length; i++) { //Copy itemArray contents to newArray
                newArray[i] = itemArray[i];
            }
    
            itemArray = newArray; //Replace itemArray with newArray
        }
    
        itemArray[count++] = element;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public String toString() {
    StringBuilder result = new StringBuilder();

    result.append("["); // First bracket

    for (int i = 0; i < count; i++) {
        result.append(itemArray[i]); 
        if (i < count - 1) { // Adding comma and space after each array item
            result.append(", ");
        }
    }

    result.append("]");//Closing bracket

    return result.toString();
    }

    

}
