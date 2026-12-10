package oy.interact.tira.student;

import java.util.function.Predicate;

import oy.interact.tira.util.Pair;
import oy.interact.tira.util.TIRAKeyedContainer;

public class HashTableContainer<K extends Comparable<K>, V> implements TIRAKeyedContainer<K, V> {

    private Pair<K, V>[] hashArray;
    private int count;
    private int collisions;
    private static final int DEFAULT_ARRAY_SIZE = 997;

    @SuppressWarnings("unchecked")
    public HashTableContainer() {
        hashArray = (Pair<K, V>[]) new Pair[DEFAULT_ARRAY_SIZE];
        count = 0;
        collisions = 0;
    }

    @Override
    public void add(K key, V value) throws OutOfMemoryError, IllegalArgumentException {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key or value cannot be null");
        }

        // Ensure capacity before adding and increase hashArray.length if necessary
        if (size() >= capacity() * 0.75) { // Used a little lower fill rate to get less collisions
            ensureCapacity(capacity() * 2); // Double the capacity if size is more than 75%
        }

        int index = hash(key, 0, capacity()); // Calculate the initial index
        int i = 0; // Start probing counter

        // Handle collisions and find an empty slot or update existing key
        while (hashArray[index] != null) {
            if (hashArray[index].getKey().equals(key)) {
                // If the key already exists, replace the value
                if (!(hashArray[index].isRemoved())) {
                    hashArray[index] = new Pair<>(key, value);
                    return;
                }
                

            }

            // Collision: probe further
            i++;
            collisions++;
            index = hash(key, i, capacity()); // Recalculate index using the probe count
        }

        // Place the new key-value pair in the empty slot

        hashArray[index] = new Pair<>(key, value);
        count++; // Increment the element count

    }

    @Override
    public int capacity() {
        return hashArray.length;
    }

    @SuppressWarnings("unchecked")
    @Override
    public void clear() {
        hashArray = (Pair<K, V>[]) new Pair[DEFAULT_ARRAY_SIZE];
        count = 0;
        collisions = 0;

    }

    @SuppressWarnings("unchecked")
    @Override
    public void ensureCapacity(int capacity) throws OutOfMemoryError, IllegalArgumentException {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }

        if (capacity <= size()) {
            throw new IllegalArgumentException("Capacity must be greater than the current size.");
        }

        // Resize only if the new capacity is greater than current
        if (capacity > capacity()) {
            Pair<K, V>[] newHashArray = (Pair<K, V>[]) new Pair[capacity];
            collisions = 0; // set collisions to 0 to keep track of them

            for (Pair<K, V> pair : hashArray) {
                if (pair != null) {
                    int index = hash(pair.getKey(), 0, capacity); // Recompute the initial index
                    int i = 0; // Start with probing at 0

                    // Resolve collisions during rehashing
                    while (newHashArray[index] != null) {
                        i++;
                        index = hash(pair.getKey(), i, capacity); // Apply the probing strategy
                    }

                    // Place the pair in the new array
                    if (!(pair.isRemoved())) {
                        newHashArray[index] = pair;
                    }
                }
            }

            // Update the hashArray to point to the resized array
            hashArray = newHashArray;
        }
    }

    @Override
    public V find(Predicate<V> searcher) {

        // Iterate through all pairs in the hashArray
        for (Pair<K, V> pair : hashArray) {
            if (pair != null && searcher.test(pair.getValue())) {
                if (pair.isRemoved()) {
                    return null;
                }
                return pair.getValue(); // Stop the iteration and
                                        // return the value if it matches the predicate

            }
        }
        // Return null if no value conforms to the predicate
        return null;
    }

    @Override
    public V get(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        int index = hash(key, 0, capacity()); // Calculate the initial index
        int i = 0; // Start probing counter

        // Search for the key
        while (hashArray[index] != null) {
            if (hashArray[index].getKey().equals(key)) {
                if (!(hashArray[index].isRemoved())) {
                    return hashArray[index].getValue(); // Return the value if key is found
                }
            }

            // Collision: probe further
            i++;
            index = hash(key, i, capacity()); // Recalculate index using the probe count
        }

        // If we reach here, the key was not found in the hashArray
        return null;
    }

    @Override
    public V remove(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = hash(key, 0, capacity()); // Calculate the initial index
        int i = 0; // Start probing counter

        // Search for the key
        while (hashArray[index] != null) {

            if (!hashArray[index].isRemoved() && hashArray[index].getKey().equals(key)) {
                V value = hashArray[index].getValue(); // Store the value to return it
                // Key found, mark pair as removed
                hashArray[index].setRemoved();
                count--; // Reduce count
                return value;
            }

            // Collision: probe further
            i++;
            index = hash(key, i, capacity()); // Recalculate the index using the probe count
        }

        // If we reach here, the key was not found
        return null; // Return null if the key is not found
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public Pair<K, V>[] toArray() throws Exception {
        // Print the number of collisions before converting to array
        System.out.println("Collisions during operation: " + collisions);

        // Create a new array with the size equal to the number of elements in the
        // container
        @SuppressWarnings("unchecked")
        Pair<K, V>[] result = (Pair<K, V>[]) new Pair[count];

        int index = 0;
        // Iterate over the hashArray and add non-null pairs to the result array
        for (Pair<K, V> pair : hashArray) {
            if (pair != null) {
                if (!(pair.isRemoved())) {
                    result[index++] = pair;
                }
            }
        }

        // Return the array containing all key-value pairs
        return result;
    }

    int hash(K key, int i, int capacity) { // HASH to calculate index in the hashArray
        // Compute base hash value (f(k))
        int baseHash = key.hashCode();
        int c1 = 41; // Prime number
        int c2 = 5; // Prime number

        // Apply quadratic probing formula
        int hashValue = baseHash + c1 * i + c2 * i * i;

        // To ensure positive index use 0x7fffffff and modulo operation with capacity
        return (hashValue & 0x7fffffff) % capacity;
    }

}
