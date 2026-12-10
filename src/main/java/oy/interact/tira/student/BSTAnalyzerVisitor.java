package oy.interact.tira.student;

import oy.interact.tira.util.Visitable;
import oy.interact.tira.util.Visitor;

public class BSTAnalyzerVisitor<K extends Comparable<K>, V> implements Visitor<K, V> {

    private int elementCount = 0;
    private int leafNodeCount = 0;
    private int minDepth = Integer.MAX_VALUE;
    private int maxDepth = 0;
    private int totalDepth = 0;

    @Override
    public void visit(Visitable<K, V> visitable) throws Exception {
        if (visitable instanceof TreeNode<?, ?>) {
            TreeNode<K, V> node = (TreeNode<K, V>) visitable;

            // Update element count
            elementCount++;

            // Check if node is a leaf
            if (node.left == null && node.right == null) {
                leafNodeCount++;

                // Update the minimum depth for leaf nodes
                if (minDepth == Integer.MAX_VALUE || node.depth < minDepth) {
                    minDepth = node.depth;
                }
            }

            // Update maximum depth encountered in the tree
            if (node.depth > maxDepth) {
                maxDepth = node.depth;
            }

            // Accumulate depth for average calculation
            totalDepth += node.depth;
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("Unimplemented method 'close'");
    }

    @Override
    public String toString() {
        // Calculate average depth
        double averageDepth = elementCount > 0 ? (double) totalDepth / elementCount : 0;

        // Calculate ideal depth for a balanced BST
        int idealDepth = elementCount > 0 ? (int) (Math.log(elementCount) / Math.log(2)) : 0;

        return String.format(
                "Tree analytics:\n" +
                        "- Tree has %d elements\n" +
                        "- And %d leaf nodes\n" +
                        "- Min depth is %d\n" +
                        "- Max depth is %d\n" +
                        "- Average depth is %.2f\n" +
                        "- Ideal depth for balanced BST would be %d",
                elementCount, leafNodeCount, minDepth, maxDepth, averageDepth, idealDepth);
    }

}
