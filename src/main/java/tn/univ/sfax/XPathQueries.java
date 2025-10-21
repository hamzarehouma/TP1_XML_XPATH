package tn.univ.sfax;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.*;
import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class XPathQueries {
    public static void queryXML(String xmlPath) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlPath);

            XPathFactory xPathfactory = XPathFactory.newInstance();
            XPath xpath = xPathfactory.newXPath();

            XPathExpression expr1 = xpath.compile("//film/titre/text()");
            NodeList titres = (NodeList) expr1.evaluate(doc, XPathConstants.NODESET);
            System.out.println("Liste des films :");
            for (int i = 0; i < titres.getLength(); i++) {
                System.out.println("- " + titres.item(i).getNodeValue());
            }

            XPathExpression expr2 = xpath.compile("//film[realisateur='Christopher Nolan']/titre/text()");
            NodeList filmsNolan = (NodeList) expr2.evaluate(doc, XPathConstants.NODESET);
            System.out.println("\n Films réalisés par Christopher Nolan :");
            for (int i = 0; i < filmsNolan.getLength(); i++) {
                System.out.println("- " + filmsNolan.item(i).getNodeValue());
            }

        } catch (Exception e) {
            System.out.println("Erreur XPath : " + e.getMessage());
        }
    }

}
