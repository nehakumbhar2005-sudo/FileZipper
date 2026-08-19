import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        try {

            // Compress
            HuffmanCompressor.compress(
                    "input.txt",
                    "compressed.huff");

            // Decompress
            HuffmanDecompressor.decompress(
                    "compressed.huff",
                    "output.txt");

            System.out.println();
            System.out.println(
                    "Decompression completed.");

        } catch (IOException e) {

            System.out.println(
                    "Error: "
                            + e.getMessage());
        }
    }
}