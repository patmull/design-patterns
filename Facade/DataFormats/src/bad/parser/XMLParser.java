package bad.parser;

import bad.products.XMLDocument;

public class XMLParser {
    public void parseXML(XMLDocument xmlDocument) throws Exception {
        // Notice I cannot make it more universal now...
        if (xmlDocument.fileType.equals("xml")) {
            System.out.println("parsingXML");
        } else {
            throw new Exception("File is not valid XML file");
        }
    }
}