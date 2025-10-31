import better.products.JSONDocument;
import better.products.XMLDocument;
import better.products.adapter_interface.adapters.JavaToXmlAdapter;
import the_best.JsonToXmlAdapterBest;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Let's assume the XML parser is faster since it uses only the tag names, while the JSON parser
        // is slower since it uses both keys and values...
        // we can use adapter co convert JSON to XML so we can use the faster XML parser
        // SOLUTION #1: Some kind of convertor, not really the adapter design pattern
        JSONDocument exampleJson = new JSONDocument();
        XMLDocument exampleXml = new XMLDocument();

        exampleJson.parse();
        exampleXml.parse();

        JavaToXmlAdapter javaToXmlAdapter = new JavaToXmlAdapter(exampleJson);
        XMLDocument xmlDocument = javaToXmlAdapter.convertJsonToXml();
        System.out.println("Succesfully converted document from JSON to XML");
        xmlDocument.parse();

        // best:
        System.out.println("More elegant solution by the actual adapter design pattern...");
        JsonToXmlAdapterBest jsonToXmlAdapterBest = new JsonToXmlAdapterBest(exampleJson);
        jsonToXmlAdapterBest.parse();
        // NOTE: For absolute best use also the Processor class and not the main...
    }
}