package Server;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
public class Process {


    public String Read(String string) throws IOException, InterruptedException {

        String xml = string;
        xml=xml.trim();  // Trims the xml string of anything "extra"

        String paymentState = null;
        String paymentCardNumber = null;
        String paymentCardType = null;
        String bonusCardNumber = null;
        String bonusState = null;
        String goodThruYear = null;
        String goodThruMonth = null;

        try {
            // Convert the string into an InputStream
            ByteArrayInputStream inputStream = new ByteArrayInputStream(xml.getBytes());

            // Create DocumentBuilderFactory and DocumentBuilder
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Parse the input stream into a Document
            Document document = builder.parse(inputStream);

            // Get the root element ("result")
            Element rootElement = document.getDocumentElement();

            // Extract elements by their tag names
            bonusCardNumber = getElementValue(rootElement, "bonusCardNumber");
            bonusState = getElementValue(rootElement, "bonusState");
            paymentCardNumber = getElementValue(rootElement, "paymentCardNumber");
            goodThruMonth = getElementValue(rootElement, "goodThruMonth");
            goodThruYear = getElementValue(rootElement, "goodThruYear");
            paymentState = getElementValue(rootElement, "paymentState");
            paymentCardType = getElementValue(rootElement, "paymentCardType");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return paymentState;
    }

    private static String getElementValue(Element parent, String tagName) { //Finds the value for the given element in the xml string, if not found returns null
        NodeList nodeList = parent.getElementsByTagName(tagName);
        if (nodeList.getLength() > 0 && nodeList.item(0).getFirstChild() != null) {
            return nodeList.item(0).getFirstChild().getNodeValue();
        }
        return null;
    }

}
