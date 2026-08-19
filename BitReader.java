import java.io.IOException;
import java.io.InputStream;

public class BitReader {

    private InputStream input;

    private int currentByte;
    private int bitCount;

    public BitReader(InputStream input) {

        this.input = input;

        currentByte = 0;
        bitCount = 0;
    }

    // Read one bit
    public int readBit() throws IOException {

        // If all 8 bits have been used,
        // read a new byte
        if (bitCount == 0) {

            currentByte = input.read();

            // End of file
            if (currentByte == -1) {
                return -1;
            }

            bitCount = 8;
        }

        // Get the leftmost bit
        int bit = (currentByte >> (bitCount - 1)) & 1;

        bitCount--;

        return bit;
    }
}