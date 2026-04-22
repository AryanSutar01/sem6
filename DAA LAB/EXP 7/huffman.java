import java.util.*;

public class huffman {
    // Node class for Huffman tree
    static class Node implements Comparable<Node> {
        char ch;
        int freq;
        Node left, right;

        Node(char ch, int freq) {
            this.ch = ch;
            this.freq = freq;
            this.left = this.right = null;
        }

        public int compareTo(Node other) {
            return this.freq - other.freq;
        }
    }

    // Function to build Huffman tree
    public static Node buildHuffmanTree(char[] charArray, int[] charFreq) {
        PriorityQueue<Node> pq = new PriorityQueue<>();

        // Create a leaf node for each character and add it to the priority queue
        for (int i = 0; i < charArray.length; i++) {
            pq.add(new Node(charArray[i], charFreq[i]));
        }

        // While there is more than one node in the queue
        while (pq.size() > 1) {
            // Remove the two nodes with the smallest frequency
            Node left = pq.poll();
            Node right = pq.poll();

            // Create a new internal node with frequency equal to the sum of the two nodes
            Node newNode = new Node('\0', left.freq + right.freq);
            newNode.left = left;
            newNode.right = right;

            // Add the new node to the priority queue
            pq.add(newNode);
        }

        // The remaining node is the root of the Huffman tree
        return pq.poll();
    }

    // Function to print Huffman codes
    public static void printCodes(Node root, String code, Map<Character, String> huffmanCode) {
        if (root == null) {
            return;
        }

        // If this is a leaf node, it contains one of the input characters
        if (root.left == null && root.right == null) {
            huffmanCode.put(root.ch, code);
            return;
        }

        // Traverse left
        printCodes(root.left, code + "0", huffmanCode);
        // Traverse right
        printCodes(root.right, code + "1", huffmanCode);
    }

    public static void main(String[] args) {
        // Example characters and their frequencies
        char[] charArray = {'a', 'b', 'c', 'd', 'e', 'f'};
        int[] charFreq = {5, 9, 12, 13, 16, 45};

        // Build Huffman tree
        Node root = buildHuffmanTree(charArray, charFreq);

        // Print Huffman codes
        Map<Character, String> huffmanCode = new HashMap<>();
        printCodes(root, "", huffmanCode);

        System.out.println("Huffman Codes:");
        for (Map.Entry<Character, String> entry : huffmanCode.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}