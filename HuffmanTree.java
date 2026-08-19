import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanTree {

    // Build the Huffman Tree
    public static HuffmanNode buildTree(int[] frequency) {

        PriorityQueue<HuffmanNode> queue = new PriorityQueue<>();

        // Create a node for every byte that exists
        for (int i = 0; i < 256; i++) {

            if (frequency[i] > 0) {

                HuffmanNode node = new HuffmanNode((byte) i, frequency[i]);

                queue.add(node);
            }
        }

        // Empty file
        if (queue.isEmpty()) {
            return null;
        }

        // Only one unique byte
        if (queue.size() == 1) {
            return queue.poll();
        }

        // Build the tree
        while (queue.size() > 1) {

            HuffmanNode left = queue.poll();
            HuffmanNode right = queue.poll();

            HuffmanNode parent = new HuffmanNode(
                    left.frequency + right.frequency,
                    left,
                    right);

            queue.add(parent);
        }

        return queue.poll();
    }

    // Generate Huffman codes
    public static Map<Byte, String> generateCodes(HuffmanNode root) {

        Map<Byte, String> codes = new HashMap<>();

        if (root == null) {
            return codes;
        }

        // Special case: only one unique byte
        if (root.isLeaf()) {
            codes.put(root.data, "0");
            return codes;
        }

        generateCodesRecursive(root, "", codes);

        return codes;
    }

    // Recursive function to traverse the tree
    private static void generateCodesRecursive(
            HuffmanNode node,
            String code,
            Map<Byte, String> codes) {

        if (node == null) {
            return;
        }

        // If leaf node, store the code
        if (node.isLeaf()) {

            codes.put(node.data, code);

            return;
        }

        // Go left → add 0
        generateCodesRecursive(
                node.left,
                code + "0",
                codes);

        // Go right → add 1
        generateCodesRecursive(
                node.right,
                code + "1",
                codes);
    }
}