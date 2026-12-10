package oy.interact.tira.student;

import oy.interact.tira.util.Pair;
import oy.interact.tira.util.Visitable;
import oy.interact.tira.util.Visitor;

public class BSTToArrayVisitor<K extends Comparable<K>, V> implements Visitor<K, V> {
    private Pair<K, V>[] array;
    private int index = 0;

    // Constructor takes the size of the array
    @SuppressWarnings("unchecked")
    public BSTToArrayVisitor(int size) {
        this.array = (Pair<K, V>[]) new Pair[size];
    }

    @Override
    public void close() {
        // No-op
    }

    // Get the array of key-value pairs
    public Pair<K, V>[] getArray() {
        return array;
    }

    @Override
    public void visit(Visitable<K, V> visitable) throws Exception {

        if (visitable instanceof TreeNode) {
            // Cast the visitable to TreeNode
            TreeNode<K, V> node = (TreeNode<K, V>) visitable;

            // Iterate over the values array in the node
            for (int i = 0; i < node.values.length; i++) {
                // Create a Pair for each key-value and store it in the array
                if (node.values[i] != null && index < array.length) {
                    array[index++] = new Pair<>(node.key, node.values[i]);
                }
            }
        } else {
            throw new IllegalArgumentException("Visitable object is not of expected type.");
        }
    }

}
