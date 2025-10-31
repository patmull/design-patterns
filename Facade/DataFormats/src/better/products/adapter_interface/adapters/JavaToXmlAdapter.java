package better.products.adapter_interface.adapters;

import better.products.JSONDocument;
import better.products.XMLDocument;

import java.util.ArrayList;
import java.util.List;

public class JavaToXmlAdapter {

    JSONDocument jsonFormat;

    public JavaToXmlAdapter(JSONDocument jsonDocument) {
        this.jsonFormat = jsonDocument;
    }

    public XMLDocument convertJsonToXml() {
        System.out.println("Reading the JSON...");
        System.out.println("Keys:");
        System.out.println(this.jsonFormat.getKeys());
        System.out.println("Converting keys to tag names...");
        ArrayList<String> convertedTags = new ArrayList<>(List.of("key1", "key2", "key3"));
        XMLDocument xmlDocument = new XMLDocument();
        xmlDocument.setTagNames(convertedTags);
        return xmlDocument;
    }
}
