package oy.interact.tira.student;

import java.util.Iterator;
import java.util.function.Predicate;

import oy.interact.tira.util.SetInterface;

public class SetImplementation<E> implements SetInterface<E> {

    private Element<E>[] setArray;
    private int count;
    private int collisions;
    private static final int DEFAULT_ARRAY_SIZE = 997;

    @SuppressWarnings("unchecked")
    public SetImplementation() {
        setArray = (Element<E>[]) new Element[DEFAULT_ARRAY_SIZE];
        count = 0;
        collisions = 0;
    }

    private class Element<T> {
        boolean isRemoved;
        T value;

        Element(T element) {
            this.value = element;
            this.isRemoved = false;
        }

        public boolean isRemoved() {
            return isRemoved;
        }

        public void setRemoved() {
            isRemoved = true;
        }

    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean equals(Object obj) {
        // Check if the object is null
        if (obj == null) {
            return false;
        }

        if (!(obj instanceof SetImplementation<?>)) {
            return false;
        }

        // Check if sizes are the same
        if (this.count() != ((SetImplementation<E>) obj).count()) {
            return false;
        }

        for (E element : this) {
            if (!((SetImplementation<E>) obj).contains(element)) {
                return false;
            }
        }

        return true; // All checks passed, sets are equal
    }

    @Override
    public int capacity() {
        return setArray.length;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        setArray = (Element<E>[]) new Element[DEFAULT_ARRAY_SIZE];
        count = 0;
        collisions = 0;

    }

    @Override
    public boolean contains(E element) throws NullPointerException {
        if (element == null) {
            throw new NullPointerException("Element cannot be null");
        }

        int index = hash(element, 0, capacity()); // Calculate the initial index
        int i = 0;

        while (setArray[index] != null) {
            if (setArray[index].value.equals(element)) {
                if (!setArray[index].isRemoved()) {
                    return true;
                } else {
                    return false;
                }
            }
            // Collision: probe further
            i++;
            index = hash(element, i, capacity());
        }
        return false; // Element not found
    }


    @Override
    public E contains(Predicate<E> predicate) {

        // Iterate through all pairs in the hashArray
        for (Element<E> element : setArray) {
            if (element != null && element.isRemoved && predicate.test(element.value)) {
                return element.value; // Stop the iteration and
                // return the element if it matches the predicate
            }
        }
        // Return null if no element conforms to the predicate
        return null;
    }

    @Override
    public int count() {

        return count;
    }

    
    @Override
    public SetInterface<E> filter(Predicate<E> filter) throws OutOfMemoryError {
        SetImplementation<E> filteredSet = new SetImplementation<>(); // Create a new set to store the filtered elements

        for (Element<E> element : setArray) { // Use the iterator
            if (element != null && filter.test(element.value)) { // Test the predicate
                filteredSet.insert(element.value); // Add(insert) the element to the new set if it matches the predicate
            }
        }

        return filteredSet; // Return the new filtered set
    }

    @Override
    public E get(E element) throws NullPointerException {
        if (element == null) {
            throw new NullPointerException("Element cannot be null");
        }

        int index = hash(element, 0, capacity()); // Calculate initial index
        int i = 0;

        // Handle collisions with probing
        while (setArray[index] != null) {
            if (setArray[index].value.equals(element)) {
                return setArray[index].value; // Return the element if found
            }
            i++;
            index = hash(element, i, capacity()); // Calculate the next index with probing
        }

        return null; // Element not found
    }

    @Override
    public boolean insert(E element) throws NullPointerException, OutOfMemoryError {
        if (element == null) {
            throw new NullPointerException("Element cannot be null");
        }

        // Ensure capacity before adding and increase setArray.length if necessary
        if (count() >= capacity() * 0.75) { // Used a little lower fill rate to get less collisions
            ensureCapacity(capacity() * 2); // Double the capacity if size is more than 75%
        }

        int index = hash(element, 0, capacity()); // Calculate the initial index
        int i = 0; // Start probing counter

        // Handle collisions and find an empty slot
        while (setArray[index] != null && !setArray[index].isRemoved()) {
            if (setArray[index].value.equals(element)) {
                return false; // If element found in set return false
            }
            // Collision: probe further
            i++;
            collisions++;
            index = hash(element, i, capacity()); // Recalculate index using the probe count
        }

        // Place the new element in the empty slot
        setArray[index] = new Element<>(element);
        count++; // Increment the element count
        return true;

    }

    @SuppressWarnings("unchecked")
    private void ensureCapacity(int capacity) throws OutOfMemoryError, IllegalArgumentException {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }

        if (capacity <= count()) {
            throw new IllegalArgumentException("Capacity must be greater than the current size.");
        }

        // Resize only if the new capacity is greater than current
        if (capacity > capacity()) {
            Element<E>[] oldArray = setArray;
            setArray = (Element<E>[]) new Element[capacity];
            collisions = 0; // set collisions to 0 to keep track of them
            count = 0;

            for (Element<E> element : oldArray) {
                if (element != null && !element.isRemoved()) {
                    insert(element.value); // Reinsert each element into the new array
                }
            }
        }
    }

    @Override
    public SetInterface<E> intersection(SetInterface<E> anotherSet) throws OutOfMemoryError {
        if (anotherSet == null) {
            return null;
        }

        SetInterface<E> resultSet = new SetImplementation<>(); // Create a new set for the result

        for (E element : this) { // Iterate over elements in the current set
            if (element != null && anotherSet.contains(element)) {
                resultSet.insert(element); // Add the element to the result set if it exists in anotherSet
            }
        }

        return resultSet;
    }

    @Override
    public boolean isDisjoint(SetInterface<E> anotherSet) {
        if (anotherSet == null) {
            return false; // A null set cannot be disjoint with any set
        }

        // Check if any element of this set is contained in the other set
        for (E element : this) {
            if (element != null && anotherSet.contains(element)) {
                return false; // Sets are not disjoint if any element is found in both sets
            }
        }

        return true; // No common elements, notherSet is disjoint
    }

    @Override
    public boolean isEmpty() {

        return count == 0;
    }

    @Override
    public boolean isSubsetOf(SetInterface<E> anotherSet) {
        if (anotherSet == null) {
            return false; // A null set cannot be a superset
        }

        if (this.count() > anotherSet.count()) {
            return false; // If this set is larger than anotherSet, it can't be a subset
        }

        // Check if every element in this set is contained in anotherset
        for (E element : this) {
            if (element != null && !anotherSet.contains(element)) {
                return false; // If any element of anotherSet is not in this set, this is not a subset
            }
        }

        return true; // All elements of this are in anotherSet, so this is a subset
    }

    @Override
    public boolean isSupersetOf(SetInterface<E> anotherSet) {
        if (anotherSet == null) {
            return false; // A null set cannot be a subset
        }

        if (this.count() < anotherSet.count()) {
            return false; // If this set is smaller than anotherSet, this can't be a superset
        }

        // Check if every element in anotherSet is contained in this
        for (E element : anotherSet) {
            if (element != null && !this.contains(element)) {
                return false; // If any element of anotherSet is not in this set, this is not a subset
            }
        }

        return true; // All elements of anotherSet are in this set, so anotherSet is a subset
    }

    @Override
    public E remove(E element) throws NullPointerException {
        if (element == null) {
            throw new NullPointerException("Element cannot be null");
        }
        int index = hash(element, 0, capacity()); // Calculate the initial index
        int i = 0; // Start probing counter

        // Search for the element
        while (setArray[index] != null) {

            if (!(setArray[index].isRemoved()) && setArray[index].value.equals(element)) {
                // Element found, remove the element and decrement the count
                Element<E> removedElement = setArray[index]; // Store the element to return it
                setArray[index].setRemoved(); // Set the element as removed
                count--; // Decrease the size of the set

                return removedElement.value; // Return the removed element
            }

            // Collision: probe further
            i++;
            index = hash(element, i, capacity()); // Recalculate the index using the probe count
        }

        // If we reach here, the element was not found
        return null; // Return null if the element is not found
    }

    @Override
    public SetInterface<E> subtracting(SetInterface<E> anotherSet) throws OutOfMemoryError {
        if (anotherSet == null) {
            return null;
        }

        SetInterface<E> resultSet = new SetImplementation<>(); // Create a new set for the result

        for (E element : this) { // Iterate over elements in the current set
            if (element != null && !anotherSet.contains(element)) { // Check if the element is not in the other set
                resultSet.insert(element); // Add the element to the result set if it's not in anotherSet
            }
        }

        return resultSet;
    }

    @Override
    public SetInterface<E> symmetricDifference(SetInterface<E> anotherSet) throws OutOfMemoryError {
        if (anotherSet == null) {
            return null;
        }

        // Subtract elements of 'anotherSet' from 'this' set
        SetInterface<E> difference1 = this.subtracting(anotherSet);

        // Subtract elements of 'this' set from 'anotherSet'
        SetInterface<E> difference2 = anotherSet.subtracting(this);

        // Union the two differences to get the symmetric difference
        return difference1.union(difference2);
    }

    @Override
    public void toArray(E[] array) {
        int index = 0;
        // Iterate over the setArray and add non-null elements to the result array
        for (Element<E> element : setArray) {
            if (element != null) {
                array[index++] = element.value;
            }
        }
    }

    @Override
    public SetInterface<E> union(SetInterface<E> anotherSet) throws OutOfMemoryError {
        if (anotherSet == null) {
            return null;
        }

        SetInterface<E> resultSet = new SetImplementation<>(); // Create a new set for the result

        // Add all elements from the current set to the result set
        for (E element : this) {
            if (element != null) {
                resultSet.insert(element);
            }
        }

        // Add all elements from the other set to the result set (only unique elements)
        for (E element : anotherSet) {
            if (element != null) {
                resultSet.insert(element); // insert logic ensures no duplicates
            }
        }

        return resultSet;
    }

    @Override
    public Iterator<E> iterator() {
        return new SetIterator();
    }

    private class SetIterator implements Iterator<E> {
        private int currentIndex = 0; // Tracks the current position in setArray
        private int elementsReturned = 0; // Tracks how many elements have been returned

        @Override
        public boolean hasNext() {
            // Check if there are more elements to iterate over
            return elementsReturned < count();
        }

        @Override
        public E next() {
            // Iterate through setArray until a non-null element is found
            while (currentIndex < setArray.length) {
                Element<E> element = setArray[currentIndex++];
                if (element != null && !element.isRemoved()) {
                    elementsReturned++;
                    return element.value;
                }
            }
            return null;
        }
    }

    int hash(E element, int i, int capacity) { // HASH to calculate index in the hashArray
        // Compute base hash value (f(k))
        int baseHash = element.hashCode();
        int c1 = 41; // Prime number
        int c2 = 5; // Prime number

        // Apply quadratic probing formula
        int hashValue = baseHash + c1 * i + c2 * i * i;

        // To ensure positive index use 0x7fffffff and modulo operation with capacity
        return (hashValue & 0x7fffffff) % capacity;
    }

}
