import java.io.IOException;
import java.io.OutputStream;

public class BitWriter {

    private OutputStream output;

    private int currentByte;
    private int bitCount;

    public BitWriter(OutputStream output) {

        this.output = output;

        currentByte = 0;
        bitCount = 0;
    }

    // Write one bit
    public void writeBit(int bit) throws IOException {

        currentByte = (currentByte << 1) | bit;

        bitCount++;

        // Once we have 8 bits, write the byte
        if (bitCount == 8) {

            output.write(currentByte);

            currentByte = 0;
            bitCount = 0;
        }
    }

    // Write a Huffman code
    public void writeBits(String code)
            throws IOException {

        for (int i = 0; i < code.length(); i++) {

            if (code.charAt(i) == '0') {

                writeBit(0);

            } else {

                writeBit(1);
            }
        }
    }

    // Finish writing
    public void close() throws IOException {

        if (bitCount > 0) {

            currentByte = currentByte << (8 - bitCount);

            output.write(currentByte);
        }

        output.flush();
    }
}