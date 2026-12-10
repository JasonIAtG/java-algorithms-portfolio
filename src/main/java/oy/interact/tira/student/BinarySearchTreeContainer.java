package oy.interact.tira.student;

import java.util.Comparator;
import java.util.function.Predicate;

import oy.interact.tira.util.Pair;
import oy.interact.tira.util.TIRAKeyedOrderedContainer;
import oy.interact.tira.util.Visitor;

public class BinarySearchTreeContainer<K extends Comparable<K>, V> implements TIRAKeyedOrderedContainer<K, V> {

    private Comparator<K> comparator; // The comparator used to determine if new node will go to left or right
    private TreeNode<K, V> root; // Root node of the tree
    private int size; // Number of elements currently in the tree.

    public BinarySearchTreeContainer(Comparator<K> comparator) {
        this.comparator = comparator;
        size = 0;
        root = null;
    }

    @Override
    public void accept(Visitor<K, V> visitor) throws Exception {
        if (root != null) {
            root.accept(visitor); // Start accepting from the root
        }

    }

    @Override
    public int findIndex(Predicate<V> searcher) {
        if (searcher == null) {
            throw new IllegalArgumentException("Predicate cannot be null.");
        }

        return findIndexRecursive(root, searcher, new int[] { 0 });// Call helper method
    }

    private int findIndexRecursive(TreeNode<K, V> node, Predicate<V> searcher, int[] index) {
        // Helper method for findIndex
        if (node == null) {
            return -1; // The value is not found
        }

        // Search in the left subtree
        int leftResult = findIndexRecursive(node.left, searcher, index);
        if (leftResult != -1) {
            return leftResult; // If found in left subtree, return the index
        }

        // Check if the current node's value matches the predicate
        if (searcher.test(node.values[0])) {
            return index[0]; // Return the current index if the predicate matches the value
        }

        // Increment the index as we are visiting this node
        index[0]++;

        // Continue to search in the right subtree
        return findIndexRecursive(node.right, searcher, index);
    }

    @Override
    public Pair<K, V> getIndex(int index) throws IndexOutOfBoundsException {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds.");
        }
        return getIndexRecursive(root, index); // Call helper method
    }

    private Pair<K, V> getIndexRecursive(TreeNode<K, V> node, int index) {
        // Helper method for getIndex which uses the childCount variable of the node
        if (node == null) {
            return null; // This should not happen if index is valid
        }

        // Get the size of the left subtree
        int leftSubtreeSize = (node.left != null) ? node.left.childCount : 0;

        if (index < leftSubtreeSize) {
            // If index is in the left subtree
            return getIndexRecursive(node.left, index);
        } else if (index == leftSubtreeSize) {
            // If index matches the current node
            return new Pair<>(node.key, node.values[0]); // Return the first (simplified solution)
        } else {
            // If index is in the right subtree
            return getIndexRecursive(node.right, index - leftSubtreeSize - 1);
        }
    }

    @Override
    public int indexOf(K itemKey) {
        if (itemKey == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        return indexOfRecursive(root, itemKey, new int[] { 0 });// Call helper method
    }

    private int indexOfRecursive(TreeNode<K, V> node, K itemKey, int[] index) {
        if (node == null) {
            return -1; // Key not found in this branch
        }

        // First search in the left subtree
        int leftResult = indexOfRecursive(node.left, itemKey, index);
        if (leftResult != -1) {
            return leftResult; // If found in left subtree, return the index
        }

        // Now check if the current node's key equals the itemKey
        if (node.key.equals(itemKey)) {
            return index[0]; // Return the current index if the keys are equal
        }

        // Increment the index and search in the right subtree
        index[0]++;
        // Continue serach in the right subtree
        return indexOfRecursive(node.right, itemKey, index);
    }

    @Override
    public void add(K key, V value) throws OutOfMemoryError, IllegalArgumentException {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and value must not be null.");
        }
        root = addRecursive(root, key, value, 0);// Call helper method
    }

    private TreeNode<K, V> addRecursive(TreeNode<K, V> node, K key, V value, int depth) {
        // If the current node is null, create a new node.
        if (node == null) {
            size++;
            return new TreeNode<>(key, value, depth);
        }

        // Check if the value already exists in the tree. If so, remove the value from
        // this node
        if (isValueDuplicate(node, value)) {
            removeValueFromNode(node, value);
            size--;
        }

        int comparison = comparator.compare(key, node.key);

        if (comparison < 0) {
            // Add to left sub tree
            node.left = addRecursive(node.left, key, value, depth + 1);
        } else if (comparison > 0) {
            // Add to right subtree
            node.right = addRecursive(node.right, key, value, depth +1);
        } else {
            if (isValueDuplicate(node, value)) {
                // If the value already exists, do nothing (no duplicate)
                return node;
            } else {
                // If the value is not a duplicate, add it to the values array
                node.addValue(value);
                node.valueCount++;
                size++;
            }
        }

        // increase child count
        node.childCount = getChildCount(node.left) + getChildCount(node.right) + 1;

        return node;
    }

    // Helper method to check if a value already exists in the node's values[] array
    private boolean isValueDuplicate(TreeNode<K, V> node, V value) {
        // Check if the value is already present in the node's values[] array
        if (node.values != null && node.valueCount > 0) {
            for (int i = 0; i < node.values.length; i++) {
                if (node.values[i] != null && node.values[i].equals(value)) {
                    return true; // Duplicate value found
                }
            }
        }
        return false; // No duplicate found
    }

    private void removeValueFromNode(TreeNode<K, V> node, V value) {
        // Check the array and remove the value (shift the rest of the elements)
        for (int i = 0; i < node.valueCount; i++) {
            if (node.values[i].equals(value)) {
                // Shift remaining values to the left
                System.arraycopy(node.values, i + 1, node.values, i, node.valueCount - i - 1);
                node.values[--node.valueCount] = null; // Clear the last slot
                break;
            }
        }
    }

    // Helpermethod to get the childCount of the node
    private int getChildCount(TreeNode<K, V> node) {
        return node == null ? 0 : node.childCount;
    }

    @Override
    public int capacity() {
        return size;
    }

    @Override
    public void clear() {
        root = null; // Set the root to null, which removes all nodes.
        size = 0; // Reset the size to zero.

    }

    @Override
    public void ensureCapacity(int capacity) throws OutOfMemoryError, IllegalArgumentException {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }

        if (capacity <= size) {
            throw new IllegalArgumentException("Capacity must be greater than the current size.");
        }
        // No-op

    }

    @Override
    public V find(Predicate<V> searcher) {
        return findRecursive(root, searcher);// Call helper method
    }

    // Helper method for find()
    private V findRecursive(TreeNode<K, V> node, Predicate<V> searcher) {
        if (node == null) {
            return null; // Return null if no matching value is found in the subtree
        }

        // Iterate over all values in the node's values array and check with the
        // predicate
        if (node.values != null && node.valueCount > 0) {
            for (V value : node.values) {
                if (searcher.test(value)) {
                    return value; // Return the first matching value
                }
            }
        }

        // Search in the left subtree
        V leftResult = findRecursive(node.left, searcher);
        if (leftResult != null) {
            return leftResult; // If found in the left subtree, return it
        }

        // Search in the right subtree
        return findRecursive(node.right, searcher); // Search the right subtree
    }

    @Override
    public V get(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }
        return getRecursive(root, key);// Call helper method
    }

    // Helper method for get()
    private V getRecursive(TreeNode<K, V> node, K key) {
        if (node == null) {
            return null; // If the node is null, the key is not found
        }

        // Compare the key with the current node's key
        int comparison = comparator.compare(key, node.key);

        if (comparison < 0) {
            // If the key is smaller, search in the left subtree
            return getRecursive(node.left, key);
        } else if (comparison > 0) {
            // If the key is larger, search in the right subtree
            return getRecursive(node.right, key);
        } else {
            // If the key matches the current node's key, return node
            return node.values[0];
        }
    }

    @Override
    public V remove(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }

        TreeNode<K, V> parent = null;
        TreeNode<K, V> current = root;

        // Locate the node to remove
        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (comparator.compare(key, current.key) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        if (current == null) {
            throw new IllegalArgumentException("Key not found in the tree.");
        }
        V removedValue = current.values[0]; // Get the value to return
        size--; // Decrement size

        // Step 2: Handle the removal based on the node type
        if (current.left == null && current.right == null) {
            // Case 1: Node is a leaf
            replaceChild(parent, current, null);
        } else if (current.left == null) {
            // Case 2: Node has only a right child
            replaceChild(parent, current, current.right);
        } else if (current.right == null) {
            // Case 3: Node has only a left child
            replaceChild(parent, current, current.left);
        } else {
            // Case 4: Node has two children
            // Find the in-order successor (smallest node in the right subtree)
            TreeNode<K, V> successorParent = current;
            TreeNode<K, V> successor = current.right;

            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            // Replace current's key and values with successor's key and values
            current.key = successor.key;
            current.values = successor.values;
            current.valueCount = successor.valueCount;

            // Remove the successor node
            replaceChild(successorParent, successor, successor.right);
        }
        // Update child count of the parent node
        if (parent != null) {
            parent.childCount = getChildCount(parent.left) + getChildCount(parent.right) + 1;
        }

        return removedValue;

    }

    // Helper method for remove()
    private void replaceChild(TreeNode<K, V> parent, TreeNode<K, V> current, TreeNode<K, V> newChild) {
        if (parent == null) {
            // Removing the root node
            root = newChild;
        } else if (parent.left == current) {
            parent.left = newChild;
        } else if (parent.right == current) {
            parent.right = newChild;
        }
    }

    @Override
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    @Override
    public Pair<K, V>[] toArray() throws Exception {
        // No root, so return an empty array.
        if (null == root) {
            return (Pair<K, V>[]) new Pair[0];
        }
        // Create a visitor that visits all tree nodes in-order.
        // Visitor creates an array that can hold `size` elements.
        BSTToArrayVisitor<K, V> visitor = new BSTToArrayVisitor<>(size);
        // Ask the root node to accept the visitor to visit it (and all subtrees).
        root.accept(visitor);
        // After the visitation, return the array from the visitor,
        // having all the key-value pairs from the tree.
        return visitor.getArray();
    };

}
