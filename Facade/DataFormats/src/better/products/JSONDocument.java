package better.products;

import better.products.adapter_interface.DataFormat;

import java.util.ArrayList;
import java.util.List;

public class JSONDocument implements DataFormat {

    public ArrayList<String> getKeys() {
        return new ArrayList<>(List.of("key1", "key2"));
    }

    public ArrayList<String> getValues() {
        return new ArrayList<>(List.of("value1", "value2"));
    }

    @Override
    public void parse() {
        System.out.println("Reading keys...");
        System.out.println(this.getKeys());
        System.out.println("Reading values...");
        System.out.println(this.getValues());
        System.out.println("Parsing...");
    }

}
