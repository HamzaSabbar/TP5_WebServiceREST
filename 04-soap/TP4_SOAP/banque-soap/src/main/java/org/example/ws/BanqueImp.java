package org.example.ws;

import javax.jws.WebService;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@WebService(endpointInterface = "org.example.ws.IBanque")
public class BanqueImp implements IBanque {
    private Map<Integer, Compte> comptes = new HashMap<>();

    public BanqueImp() {
        // initialiser quelques comptes
        comptes.put(1, new Compte(1, 5000, new Date()));
        comptes.put(2, new Compte(2, 3000, new Date()));
        comptes.put(3, new Compte(3, 8000, new Date()));
    }

    @Override
    public double consulterSolde(int id) {
        Compte compte = comptes.get(id);
        if (compte == null) return -1;
        System.out.println("Consultation solde compte " + id
            + " : " + compte.getSolde());
        return compte.getSolde();
    }

    @Override
    public boolean retirer(int id, double montant) {
        Compte compte = comptes.get(id);
        if (compte == null) return false;
        if (compte.getSolde() < montant) {
            System.out.println("Solde insuffisant pour compte " + id);
            return false;
        }
        compte.setSolde(compte.getSolde() - montant);
        System.out.println("Retrait " + montant
            + " du compte " + id
            + " | Solde : " + compte.getSolde());
        return true;
    }

    @Override
    public boolean deposer(int id, double montant) {
        Compte compte = comptes.get(id);
        if (compte == null) return false;
        compte.setSolde(compte.getSolde() + montant);
        System.out.println("Depot " + montant
            + " sur compte " + id
            + " | Solde : " + compte.getSolde());
        return true;
    }

    @Override
    public Compte getCompte(int id) {
        return comptes.get(id);
    }
}
