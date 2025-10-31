package bad.products;

import java.util.ArrayList;
import java.util.List;

public class XMLDocument {

    public final String fileType;

    XMLDocument(String fileType) {
        this.fileType = fileType;
    }

    public ArrayList<String> getTagNames() {
        return new ArrayList<>(List.of("tagName1", "tagName2", "tagName3"));
    }

}

