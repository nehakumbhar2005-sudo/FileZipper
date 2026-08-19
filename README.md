# FileZipper 🗜️

A Java-based file compression and decompression tool built using the **Huffman Coding Algorithm**. This project efficiently compresses text and binary files, reducing their size while ensuring zero data loss during decompression.

## 🚀 Features
* **Lossless Compression:** Safely compresses and decompresses files without losing any original data.
* **Custom Bit-level I/O:** Uses custom `BitReader` and `BitWriter` classes to manipulate files at the bit level for maximum efficiency.
* **Huffman Tree Implementation:** Builds a frequency map, generates a priority queue, and constructs a Huffman Tree to assign optimal binary codes.

## 🛠️ Technologies Used
* **Language:** Java
* **Concepts:** Data Structures (Trees, Priority Queues, Hash Maps), File Handling, Bit Manipulation, Greedy Algorithms.

## ⚙️ How It Works
1. **Frequency Calculation:** Reads the input file and counts the frequency of each character.
2. **Tree Generation:** Creates a Huffman Tree where characters with higher frequencies get shorter binary codes.
3. **Compression:** Converts the input file into a compressed binary format (`.huff`).
4. **Decompression:** Reads the compressed `.huff` file, rebuilds the tree, and decodes the bits back to the original format.

## 💻 How to Run Locally

### Prerequisites
Make sure you have [Java JDK](https://www.oracle.com/java/technologies/downloads/) installed on your system.

### 1. Compile the code
```bash
javac Main.java
