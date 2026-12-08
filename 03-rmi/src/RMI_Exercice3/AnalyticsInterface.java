package RMI_Exercice3;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

public interface AnalyticsInterface extends Remote {
    // ajouter une vente
    void ajouterVente(Vente vente) throws RemoteException;

    // chiffre d'affaires total
    double chiffreAffairesTotal() throws RemoteException;

    // chiffre d'affaires par region
    Map<String, Double> chiffreAffairesParRegion() throws RemoteException;

    // produit le plus vendu
    String produitLePlusVendu() throws RemoteException;

    // ventes superieures a un montant
    List<Vente> ventesSuperieuresA(double montant) throws RemoteException;

    // toutes les ventes
    List<Vente> toutesLesVentes() throws RemoteException;
}
