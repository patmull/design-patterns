package better.products;

import better.products.adapter_interface.DataFormat;

import java.util.ArrayList;
import java.util.List;

public class XMLDocument implements DataFormat {

    ArrayList<String> tagNames;

    public XMLDocument() {
    }

    public void setTagNames(ArrayList<String> tagNames) {
        this.tagNames = tagNames;
    }

    public ArrayList<String> getTagNames() {
        return new ArrayList<>(List.of("tagName1", "tagName2", "tagName3"));
    }

    @Override
    public void parse() {
        System.out.println("Reading tags...");
        System.out.println(this.getTagNames());
        System.out.println("Parsing...");
    }
}

