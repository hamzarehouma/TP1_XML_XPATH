package tn.univ.sfax;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class Main {
    public static void main(String[] args) {
        String xmlPath = "src/main/resources/films.xml";
        String xsdPath = "src/main/resources/films.xsd";

        ValidateXML.validateXMLSchema(xsdPath, xmlPath);

        XPathQueries.queryXML(xmlPath);
    }
}
