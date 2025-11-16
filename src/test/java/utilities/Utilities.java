package utilities;

import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.File;
import java.io.IOException;

public class Utilities {

    public static String getData(String tagName)
            throws ParserConfigurationException, IOException, SAXException {

        String filePath = System.getProperty("user.dir") +
                "/src/test/java/utilities/config.xml";
        File xmlFile = new File(filePath);
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(xmlFile);

        doc.getDocumentElement().normalize();
        return doc.getElementsByTagName(tagName).item(0).getTextContent();
    }



}
