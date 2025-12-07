import java.util.LinkedList;
import java.util.Queue;

public class ChainedEntry {
    private String key;
    private Queue<String> values = new LinkedList<>();

    public ChainedEntry(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public String getValues() {
        String output = "";
        for (String str : values) {
            output += str;
            output += ", ";
        }
        return output;
    }

    public void addValue(String value) {
        this.values.add(value);
    }

    @Override
    public String toString() {
        return "(" + key + ": " + getValues() + ")";
    }
}
