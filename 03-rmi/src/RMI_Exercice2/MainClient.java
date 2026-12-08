package RMI_Exercice2;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainClient {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        BanqueInterface banque = (BanqueInterface) registry.lookup("Banque");

        System.out.println("===== Consulter Solde =====");
        System.out.println("Solde Ahmed : " + banque.consulterSolde(1));
        System.out.println("Solde Fatima : " + banque.consulterSolde(2));

        System.out.println("\n===== Retrait =====");
        banque.retirer(1, 1000);
        System.out.println("Solde Ahmed apres retrait : " + banque.consulterSolde(1));

        System.out.println("\n===== Transfert =====");
        banque.transferer(3, 2, 500);
        System.out.println("Solde Fatima apres transfert : " + banque.consulterSolde(2));
        System.out.println("Solde Youssef apres transfert : " + banque.consulterSolde(3));

        System.out.println("\n===== Nom Client =====");
        System.out.println("Nom id=1 : " + banque.getNom(1));

        System.out.println("\n===== Objet Client Complet =====");
        Client client = banque.getClient(2);
        System.out.println(client);
    }
}
