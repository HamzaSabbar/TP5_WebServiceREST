package RMI_Exercice3;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainServeur {
    public static void main(String[] args) throws Exception {
        AnalyticsImpl analytics = new AnalyticsImpl();

        // ajouter quelques ventes exemples
        analytics.ajouterVente(new Vente(1, "Laptop", "Nord", 15000, "2024-01-10"));
        analytics.ajouterVente(new Vente(2, "Phone", "Sud", 8000, "2024-01-15"));
        analytics.ajouterVente(new Vente(3, "Laptop", "Est", 12000, "2024-02-01"));
        analytics.ajouterVente(new Vente(4, "Tablet", "Nord", 5000, "2024-02-10"));
        analytics.ajouterVente(new Vente(5, "Phone", "Ouest", 9000, "2024-03-01"));
        analytics.ajouterVente(new Vente(6, "Laptop", "Sud", 11000, "2024-03-15"));

        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("Analytics", analytics);

        System.out.println("Serveur Analytics RMI demarre !");
    }
}
