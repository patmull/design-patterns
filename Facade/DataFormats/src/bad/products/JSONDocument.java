package bad.products;

import java.util.ArrayList;
import java.util.List;

public class JSONDocument {

    String fileType;

    public JSONDocument(String fileType) {
        this.fileType = fileType;
    }

    public ArrayList<String> getKeys() {
        return new ArrayList<>(List.of("key1", "key2"));
    }

    public ArrayList<String> getValues() {
        return new ArrayList<>(List.of("value1", "value2"));
    }
}
