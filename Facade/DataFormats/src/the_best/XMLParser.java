package the_best;

import better.products.XMLDocument;

public class XMLParser {

    XMLDocument xmlDocument;

    XMLParser(XMLDocument xmlDocument) {
        this.xmlDocument = xmlDocument;
    }

    public void parseXml() {
        System.out.println("Reading tags...");
        System.out.println(xmlDocument.getTagNames());
        System.out.println("Parsing...");;
    }
}
