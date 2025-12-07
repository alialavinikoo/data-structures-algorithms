
public class HashProject {
    private final int primarySize = 23;

    public final FirstLevel[] primaryTable;

    public HashProject() {
        this.primaryTable = new FirstLevel[primarySize];
    }

    private int hashFunction1(int key) {
        return key % primarySize;
    }

    public void insert(String key, String value) {
        int index = hashFunction1(Integer.parseInt(key));

        if (primaryTable[index] == null) {
            primaryTable[index] = new FirstLevel(key, value);
            return;
        }
        if (primaryTable[index].getKey().isEmpty()) {
            primaryTable[index].setKey(key);
            primaryTable[index].setValue(value);
        }

        primaryTable[index].secondLevelInsert(key, value);
    }

    public boolean delete(String key) {
        int index = hashFunction1(Integer.parseInt(key));
        if (primaryTable[index] == null) {
            return false;
        }
        if (primaryTable[index].getKey().equals(key)) {
            primaryTable[index].setKey("");
            primaryTable[index].setValue("");
            return true;
        }

        return primaryTable[index].secondLevelDelete(key);
    }

    public boolean firstLeveDelete(String key) {
        int index = hashFunction1(Integer.parseInt(key));
        if (primaryTable[index] == null) {
            return false;
        }
        if (primaryTable[index].getKey().equals(key)) {
            primaryTable[index].setKey("");
            primaryTable[index].setValue("");
            return true;
        }
        return false;
    }

    public boolean secondLevelDelete(String key) {
        int index = hashFunction1(Integer.parseInt(key));
        if (primaryTable[index] == null) {
            return false;
        }
        return primaryTable[index].secondLevelDelete(key);
    }

    public String search(String key) {
        int index = hashFunction1(Integer.parseInt(key));

        if (primaryTable[index] != null) {
            if (primaryTable[index].getKey().equals(key)) {
                return primaryTable[index].getValue();
            }
        }

        return primaryTable[index].secondLevelSearch(key);
    }

}