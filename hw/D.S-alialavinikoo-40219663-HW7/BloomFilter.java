import java.util.BitSet;

public class BloomFilter {

    private final int bitArraySize;
    private final int hashFunctionCount;
    private final double desiredFalsePositiveRate;
    private final int elementCount;
    private final BitSet bitSet;

    public BloomFilter(int expectedElements, double falsePositiveRate) {
        this.desiredFalsePositiveRate = falsePositiveRate;
        this.elementCount = expectedElements;
        this.bitArraySize = calculateBitArraySize(expectedElements, falsePositiveRate);
        this.hashFunctionCount = calculateHashFunctionCount(bitArraySize, expectedElements);
        this.bitSet = new BitSet(bitArraySize);
    }

    public void add(String data) {
        int primaryHash = data.hashCode();
        int secondaryHash = data.hashCode() ^ 0x7f3a21d5;

        for (int i = 0; i < hashFunctionCount; i++) {
            int combinedHash = Math.abs((primaryHash + i * secondaryHash) % bitArraySize);
            bitSet.set(combinedHash);
        }
    }

    public boolean check(String data) {
        int primaryHash = data.hashCode();
        int secondaryHash = data.hashCode() ^ 0x7f3a21d5;

        for (int i = 0; i < hashFunctionCount; i++) {
            int combinedHash = Math.abs((primaryHash + i * secondaryHash) % bitArraySize);
            if (!bitSet.get(combinedHash)) {
                return false;
            }
        }
        return true;
    }

    private int calculateBitArraySize(int elements, double falsePositiveRate) {
        return (int) Math.ceil((-elements * Math.log(falsePositiveRate)) / (Math.pow(Math.log(2), 2)));
    }
    private int calculateHashFunctionCount(int bitArraySize, int elements) {
        return (int) Math.round((bitArraySize / (double) elements) * Math.log(2));
    }

}
