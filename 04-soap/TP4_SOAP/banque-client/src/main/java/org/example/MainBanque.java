package org.example;

import com.example.banque.IBanque;
import com.example.banque.BanqueImpService;
import com.example.banque.Compte;

public class MainBanque {
    public static void main(String[] args) {

        BanqueImpService service = new BanqueImpService();
        IBanque port = service.getBanqueImpPort();

        // consulter solde
        System.out.println("===== Consulter Solde =====");
        System.out.println("Solde compte 1 : " + port.consulterSolde(1));
        System.out.println("Solde compte 2 : " + port.consulterSolde(2));

        // retrait
        System.out.println("\n===== Retrait =====");
        boolean ok = port.retirer(1, 1000);
        System.out.println("Retrait 1000 du compte 1 : " + ok);
        System.out.println("Solde apres retrait : " + port.consulterSolde(1));

        // depot
        System.out.println("\n===== Depot =====");
        port.deposer(2, 500);
        System.out.println("Solde apres depot : " + port.consulterSolde(2));

        // objet compte complet
        System.out.println("\n===== Objet Compte =====");
        Compte compte = port.getCompte(3);
        System.out.println("Compte 3 : id=" + compte.getId()
            + " solde=" + compte.getSolde());
    }
}
