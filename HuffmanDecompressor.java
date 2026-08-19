import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class HuffmanDecompressor {

    public static void decompress(
            String inputFile,
            String outputFile) throws IOException {

        FileInputStream fileInput = new FileInputStream(inputFile);

        DataInputStream input = new DataInputStream(fileInput);

        // -----------------------------
        // STEP 1: Read magic number
        // -----------------------------

        byte[] magic = new byte[4];

        input.readFully(magic);

        String magicNumber = new String(magic);

        if (!magicNumber.equals("HUF1")) {

            input.close();

            throw new IOException(
                    "Invalid Huffman file.");
        }

        // -----------------------------
        // STEP 2: Read original size
        // -----------------------------

        long originalSize = input.readLong();

        // -----------------------------
        // STEP 3: Read frequency table
        // -----------------------------

        int[] frequency = new int[256];

        for (int i = 0; i < 256; i++) {

            frequency[i] = input.readInt();
        }

        // -----------------------------
        // STEP 4: Handle empty file
        // -----------------------------

        if (originalSize == 0) {

            input.close();

            FileOutputStream output = new FileOutputStream(outputFile);

            output.close();

            return;
        }

        // -----------------------------
        // STEP 5: Rebuild Huffman Tree
        // -----------------------------

        HuffmanNode root = HuffmanTree.buildTree(frequency);

        // -----------------------------
        // STEP 6: Create BitReader
        // -----------------------------

        BitReader reader = new BitReader(input);

        // -----------------------------
        // STEP 7: Create output file
        // -----------------------------

        FileOutputStream output = new FileOutputStream(outputFile);

        // -----------------------------
        // STEP 8: Decode bits
        // -----------------------------

        HuffmanNode current = root;

        long bytesWritten = 0;

        while (bytesWritten < originalSize) {

            int bit = reader.readBit();

            if (bit == -1) {

                input.close();
                output.close();

                throw new IOException(
                        "Unexpected end of compressed file.");
            }

            if (bit == 0) {

                current = current.left;

            } else {

                current = current.right;
            }

            // We reached a leaf
            if (current.isLeaf()) {

                output.write(current.data);

                bytesWritten++;

                current = root;
            }
        }

        // -----------------------------
        // STEP 9: Close files
        // -----------------------------

        output.close();
        input.close();
    }
}