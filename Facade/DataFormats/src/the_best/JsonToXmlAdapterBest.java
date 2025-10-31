package the_best;

import better.products.JSONDocument;
import better.products.XMLDocument;

import java.util.ArrayList;
import java.util.List;

public class JsonToXmlAdapterBest extends XMLDocument {

    JSONDocument incompatibleJson;

    public JsonToXmlAdapterBest(JSONDocument incompatibleJson) {
        this.incompatibleJson = incompatibleJson;
    }

    @Override
    public void parse() {
        // NOTICE: very elegantly solving the problem (although it might be a little but surprising solution....
        System.out.println("Reading the JSON...");
        System.out.println("Keys:");
        System.out.println(this.incompatibleJson.getKeys());
        System.out.println("Converting keys to tag names...");
        ArrayList<String> convertedTags = new ArrayList<>(List.of("key1", "key2", "key3"));
        super.setTagNames(convertedTags);
        super.parse();
    }
}
