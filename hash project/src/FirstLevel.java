import java.util.*;

public class FirstLevel {

    private final int secondarySize = 13;

    private String key;
    private String value;
    private SecondLevel[] secondaryTable;

    public FirstLevel(String key, String value) {
        this.key = key;
        this.value = value;
        this.secondaryTable = new SecondLevel[secondarySize];
    }

    private int hashFunction2(int key) {
        return key % secondarySize;
    }

    public void secondLevelInsert(String key, String value) {
        int index = hashFunction2(Integer.parseInt(key));
        if (secondaryTable[index] == null) {
            secondaryTable[index] = new SecondLevel();
        }
        secondaryTable[index].addKey(key, value);
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean secondLevelDelete(String key) {
        int index = hashFunction2(Integer.parseInt(key));
        if (secondaryTable[index] != null) {
            ChainedEntry target = secondaryTable[index].find(key);
            if (target != null) {
                secondaryTable[index].remove(target);
                return true;
            }
        }
        return false;
    }

    public String secondLevelSearch(String key) {
        int index = hashFunction2(Integer.parseInt(key));
        if (secondaryTable[index] != null) {
            ChainedEntry target = secondaryTable[index].find(key);
            if (target != null) {
                return target.getValues();
            }
        }
        return "not found";
    }

    public String displaySecondLevel() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < secondarySize; i++) {
            if (secondaryTable[i] != null) {
                sb.append("Index " + i + ": ");
                sb.append(secondaryTable[i].toString()).append("\n");
            }
        }
        return sb.length() == 0 ? "Empty" : sb.toString();
    }
}
