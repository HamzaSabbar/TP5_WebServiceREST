package org.example.ws;

import javax.jws.WebService;
import java.util.*;
import java.util.stream.Collectors;

@WebService(endpointInterface = "org.example.ws.IElectroShop")
public class ElectroShopImp implements IElectroShop {

    // liste de toutes les ventes en memoire
    private List<Vente> ventes = new ArrayList<>();

    public ElectroShopImp() {
        // donnees initiales pour tester
        Calendar cal = Calendar.getInstance();

        cal.set(2024, Calendar.JANUARY, 10);
        ventes.add(new Vente("Casablanca", "Laptop", 3, 8000, cal.getTime()));

        cal.set(2024, Calendar.JANUARY, 15);
        ventes.add(new Vente("Casablanca", "Phone", 5, 3000, cal.getTime()));

        cal.set(2024, Calendar.FEBRUARY, 1);
        ventes.add(new Vente("Rabat", "Tablet", 2, 5000, cal.getTime()));

        cal.set(2024, Calendar.FEBRUARY, 10);
        ventes.add(new Vente("Casablanca", "Laptop", 2, 8000, cal.getTime()));

        cal.set(2024, Calendar.MARCH, 5);
        ventes.add(new Vente("Rabat", "Phone", 4, 3000, cal.getTime()));

        cal.set(2024, Calendar.MARCH, 15);
        ventes.add(new Vente("Casablanca", "TV", 1, 12000, cal.getTime()));
    }

    @Override
    public boolean ajouterVente(String magasin, String produit, int quantite,
                                double prixUnitaire, Date dateVente) {
        ventes.add(new Vente(magasin, produit, quantite, prixUnitaire, dateVente));
        System.out.println("Vente ajoutee : " + magasin + " - " + produit
            + " x" + quantite);
        return true;
    }

    @Override
    public double consulterCA(String magasin, Date dateDebut, Date dateFin) {
        // filtrer par magasin et par periode puis sommer les montants
        return ventes.stream()
            .filter(v -> v.getMagasin().equals(magasin))
            .filter(v -> !v.getDateVente().before(dateDebut)
                      && !v.getDateVente().after(dateFin))
            .mapToDouble(Vente::getMontantTotal)
            .sum();
    }

    @Override
    public List<String> topProduits(String magasin, Date dateDebut,
                                    Date dateFin, int n) {
        // compter les ventes par produit pour ce magasin et cette periode
        Map<String, Integer> comptage = new HashMap<>();

        ventes.stream()
            .filter(v -> v.getMagasin().equals(magasin))
            .filter(v -> !v.getDateVente().before(dateDebut)
                      && !v.getDateVente().after(dateFin))
            .forEach(v -> comptage.put(
                v.getProduit(),
                comptage.getOrDefault(v.getProduit(), 0) + v.getQuantite()
            ));

        // trier par quantite decroissante et prendre les N premiers
        return comptage.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
            .limit(n)
            .map(Map.Entry::getKey)
            .collect(Collectors.toList());
    }

    @Override
    public double predireVentes(String magasin, Date jour) {
        // recuperer les 5 derniers jours de ventes pour ce magasin
        List<Vente> historique = ventes.stream()
            .filter(v -> v.getMagasin().equals(magasin))
            .filter(v -> v.getDateVente().before(jour))
            .sorted(Comparator.comparing(Vente::getDateVente).reversed())
            .limit(5)
            .collect(Collectors.toList());

        if (historique.isEmpty()) return 0;

        // regression lineaire simple sur les 5 derniers jours
        int n = historique.size();
        double sumX = 0, sumY = 0, sumXY = 0, sumX2 = 0;

        for (int i = 0; i < n; i++) {
            double x = i + 1; // 1, 2, 3, 4, 5
            double y = historique.get(i).getMontantTotal();
            sumX += x;
            sumY += y;
            sumXY += x * y;
            sumX2 += x * x;
        }

        // formule regression lineaire : y = a*x + b
        double a = (n * sumXY - sumX * sumY) / (n * sumX2 - sumX * sumX);
        double b = (sumY - a * sumX) / n;

        // predire pour le jour suivant (x = n+1)
        double prediction = a * (n + 1) + b;
        System.out.println("Prediction pour " + magasin + " : " + prediction);
        return Math.max(prediction, 0); // pas de valeur negative
    }
}
