package org.example;

import com.example.electroshop.IElectroShop;
import com.example.electroshop.ElectroShopImpService;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.util.GregorianCalendar;
import java.util.List;

public class MainElectroShop {
    public static void main(String[] args) throws Exception {

        ElectroShopImpService service = new ElectroShopImpService();
        IElectroShop port = service.getElectroShopImpPort();

        // helper pour creer des dates XML
        DatatypeFactory dtf = DatatypeFactory.newInstance();

        // ajouter une vente
        System.out.println("===== Ajouter Vente =====");
        GregorianCalendar gc = new GregorianCalendar(2024, 3, 20);
        XMLGregorianCalendar dateVente = dtf.newXMLGregorianCalendar(gc);
        boolean ok = port.ajouterVente("Casablanca", "Phone", 3, 3000, dateVente);
        System.out.println("Vente ajoutee : " + ok);

        // consulter CA
        System.out.println("\n===== Chiffre d'Affaires =====");
        XMLGregorianCalendar debut = dtf.newXMLGregorianCalendar(
            new GregorianCalendar(2024, 0, 1));
        XMLGregorianCalendar fin = dtf.newXMLGregorianCalendar(
            new GregorianCalendar(2024, 11, 31));
        double ca = port.consulterCA("Casablanca", debut, fin);
        System.out.println("CA Casablanca 2024 : " + ca + " DH");

        // top produits
        System.out.println("\n===== Top 2 Produits =====");
        List<String> top = port.topProduits("Casablanca", debut, fin, 2);
        for (String p : top) {
            System.out.println("- " + p);
        }

        // prediction
        System.out.println("\n===== Prediction =====");
        XMLGregorianCalendar demain = dtf.newXMLGregorianCalendar(
            new GregorianCalendar(2024, 3, 21));
        double prediction = port.predireVentes("Casablanca", demain);
        System.out.println("Prediction Casablanca : " + prediction + " DH");
    }
}
