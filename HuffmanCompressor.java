import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

public class HuffmanCompressor {

    // Build frequency table
    public static int[] buildFrequencyTable(String filePath)
            throws IOException {

        int[] frequency = new int[256];

        FileInputStream input = new FileInputStream(filePath);

        int byteValue;

        while ((byteValue = input.read()) != -1) {
            frequency[byteValue]++;
        }

        input.close();

        return frequency;
    }

    // Compress file
    public static void compress(
            String inputFile,
            String outputFile) throws IOException {

        // 1. Build frequency table
        int[] frequency = buildFrequencyTable(inputFile);

        // 2. Build Huffman tree
        HuffmanNode root = HuffmanTree.buildTree(frequency);

        // 3. Generate Huffman codes
        Map<Byte, String> codes = HuffmanTree.generateCodes(root);

        // 4. Calculate original size
        long originalSize = 0;

        for (int count : frequency) {
            originalSize += count;
        }

        // 5. Create compressed file
        FileOutputStream fileOutput = new FileOutputStream(outputFile);

        DataOutputStream output = new DataOutputStream(fileOutput);

        // 6. Write header

        // Magic number
        output.writeBytes("HUF1");

        // Original file size
        output.writeLong(originalSize);

        // Frequency table
        for (int i = 0; i < 256; i++) {
            output.writeInt(frequency[i]);
        }

        // 7. Write compressed bits

        if (root != null) {

            BitWriter bitWriter = new BitWriter(output);

            FileInputStream input = new FileInputStream(inputFile);

            int byteValue;

            while ((byteValue = input.read()) != -1) {

                String code = codes.get((byte) byteValue);

                bitWriter.writeBits(code);
            }

            input.close();

            bitWriter.close();
        }

        output.close();

        // 8. Get compressed file size
        java.io.File compressedFile = new java.io.File(outputFile);

        long compressedSize = compressedFile.length();

        // 9. Display information

        System.out.println();
        System.out.println("===== Compression Result =====");

        System.out.println(
                "Original size: "
                        + originalSize
                        + " bytes");

        System.out.println(
                "Compressed size: "
                        + compressedSize
                        + " bytes");

        if (originalSize > 0) {

            double ratio = ((double) compressedSize
                    / originalSize) * 100;

            double saved = ((double) (originalSize - compressedSize)
                    / originalSize) * 100;

            System.out.printf(
                    "Compression ratio: %.2f%%%n",
                    ratio);

            System.out.printf(
                    "Space saved: %.2f%%%n",
                    saved);
        }
    }
}