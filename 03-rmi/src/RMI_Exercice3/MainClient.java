package RMI_Exercice3;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Map;

public class MainClient {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        AnalyticsInterface analytics = (AnalyticsInterface) registry.lookup("Analytics");

        // ajouter une vente depuis le client
        System.out.println("===== Ajouter une vente =====");
        analytics.ajouterVente(new Vente(7, "Phone", "Nord", 7500, "2024-04-01"));

        // chiffre d'affaires total
        System.out.println("\n===== Chiffre d'affaires total =====");
        System.out.println("CA Total : " + analytics.chiffreAffairesTotal() + " DH");

        // chiffre d'affaires par region
        System.out.println("\n===== CA par region =====");
        Map<String, Double> caRegion = analytics.chiffreAffairesParRegion();
        for (Map.Entry<String, Double> entry : caRegion.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " DH");
        }

        // produit le plus vendu
        System.out.println("\n===== Produit le plus vendu =====");
        System.out.println("Produit : " + analytics.produitLePlusVendu());

        // ventes superieures a 10000
        System.out.println("\n===== Ventes > 10000 DH =====");
        List<Vente> ventesFiltrees = analytics.ventesSuperieuresA(10000);
        for (Vente v : ventesFiltrees) {
            System.out.println(v);
        }

        // toutes les ventes
        System.out.println("\n===== Toutes les ventes =====");
        List<Vente> toutes = analytics.toutesLesVentes();
        for (Vente v : toutes) {
            System.out.println(v);
        }
    }
}
