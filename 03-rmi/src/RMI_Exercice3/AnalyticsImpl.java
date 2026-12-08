package RMI_Exercice3;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AnalyticsImpl extends UnicastRemoteObject implements AnalyticsInterface {
    private List<Vente> ventes = new ArrayList<>();

    public AnalyticsImpl() throws RemoteException {
        super();
    }

    @Override
    public void ajouterVente(Vente vente) throws RemoteException {
        ventes.add(vente);
        System.out.println("Vente ajoutee : " + vente);
    }

    @Override
    public double chiffreAffairesTotal() throws RemoteException {
        // additionne tous les montants
        return ventes.stream()
            .mapToDouble(Vente::getAmount)
            .sum();
    }

    @Override
    public Map<String, Double> chiffreAffairesParRegion() throws RemoteException {
        // groupe les ventes par region et additionne les montants
        Map<String, Double> result = new HashMap<>();
        for (Vente v : ventes) {
            result.put(v.getRegion(),
                result.getOrDefault(v.getRegion(), 0.0) + v.getAmount());
        }
        return result;
    }

    @Override
    public String produitLePlusVendu() throws RemoteException {
        // compte les occurrences de chaque produit
        Map<String, Long> comptage = new HashMap<>();
        for (Vente v : ventes) {
            comptage.put(v.getProduct(),
                comptage.getOrDefault(v.getProduct(), 0L) + 1);
        }

        // retourne le produit avec le plus d'occurrences
        return comptage.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("Aucune vente");
    }

    @Override
    public List<Vente> ventesSuperieuresA(double montant) throws RemoteException {
        // filtre les ventes dont le montant depasse le seuil
        return ventes.stream()
            .filter(v -> v.getAmount() > montant)
            .collect(Collectors.toList());
    }

    @Override
    public List<Vente> toutesLesVentes() throws RemoteException {
        return new ArrayList<>(ventes);
    }
}
