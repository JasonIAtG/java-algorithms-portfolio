package oy.interact.tira.student;

import oy.interact.tira.util.Visitable;
import oy.interact.tira.util.Visitor;

// HELPER CLASS for BSTContainer
public class TreeNode<K extends Comparable<K>, V> implements Visitable<K, V> {
    K key;
    V[] values; // Value array
    int valueCount; // Count of values in the array
    TreeNode<K, V> left, right;
    int childCount; // counter for childnotes used in fast implementation of getIndex
    int depth;

    @SuppressWarnings("unchecked")
    public TreeNode(K key, V value, int depth) {
        this.key = key;
        this.values = (V[]) new Object[1];
        this.values[0] = value;
        this.valueCount = 1;
        this.left = null;
        this.right = null;
        this.childCount = 1;
        this.depth = depth;
    }

    public void addValue(V value) {
        if (valueCount >= values.length) {
            // if space ran out expand array
            expandValues();
        }
        values[valueCount++] = value; // Lisätään arvo ja kasvatetaan laskuria
    }

    private void expandValues() {
        int newSize = (values == null || values.length == 0) ? 1 : values.length * 2;
        @SuppressWarnings("unchecked")
        V[] newValues = (V[]) new Object[newSize];
        if (values != null) {
            // Copy old array contents to the new array
            System.arraycopy(values, 0, newValues, 0, values.length);
        }
        // Replace array
        values = newValues;
    }

    @Override
    public void accept(Visitor<K, V> visitor) throws Exception {
        if (left != null) {
            left.accept(visitor); // Visit left subtree first
        }
        visitor.visit(this); // Then visit the current node
        if (right != null) {
            right.accept(visitor); // Finally visit the right subtree
        }
    }
}