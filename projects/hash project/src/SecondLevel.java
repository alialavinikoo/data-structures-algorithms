import java.util.LinkedList;
import java.util.Queue;

public class SecondLevel {

    private final Queue<ChainedEntry> chain;

    public SecondLevel() {
        this.chain = new LinkedList<>();
    }

    public void addKey(String key, String value) {
        ChainedEntry chainEntry = find(key);
        if (chainEntry == null) {
            chainEntry = new ChainedEntry(key);
            chain.add(chainEntry);
        }
        chainEntry.addValue(value);
    }

    public ChainedEntry find(String key) {
        for (ChainedEntry chainedEntry : chain) {
            if (key.equals(chainedEntry.getKey())) {
                return chainedEntry;
            }
        }
        return null;
    }

    public void remove(ChainedEntry chainedMap) {
        chain.remove(chainedMap);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (ChainedEntry chainedMap : chain) {
            sb.append(chainedMap.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}
