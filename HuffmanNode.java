public class HuffmanNode implements Comparable<HuffmanNode> {

    byte data;
    int frequency;

    HuffmanNode left;
    HuffmanNode right;

    // Constructor for a leaf node
    public HuffmanNode(byte data, int frequency) {
        this.data = data;
        this.frequency = frequency;
    }

    // Constructor for an internal node
    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {
        this.frequency = frequency;
        this.left = left;
        this.right = right;
    }

    // Check whether this node is a leaf
    public boolean isLeaf() {
        return left == null && right == null;
    }

    // Used by PriorityQueue
    @Override
    public int compareTo(HuffmanNode other) {
        return Integer.compare(this.frequency, other.frequency);
    }
}