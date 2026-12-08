package org.example.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import java.util.Date;

@XmlAccessorType(XmlAccessType.FIELD)
public class Vente {
    private String magasin;
    private String produit;
    private int quantite;
    private double prixUnitaire;
    private double montantTotal;
    private Date dateVente;

    public Vente() {}

    public Vente(String magasin, String produit, int quantite,
                 double prixUnitaire, Date dateVente) {
        this.magasin = magasin;
        this.produit = produit;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
        this.montantTotal = quantite * prixUnitaire;
        this.dateVente = dateVente;
    }

    public String getMagasin() { return magasin; }
    public String getProduit() { return produit; }
    public int getQuantite() { return quantite; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public double getMontantTotal() { return montantTotal; }
    public Date getDateVente() { return dateVente; }

    @Override
    public String toString() {
        return "Vente{magasin=" + magasin + ", produit=" + produit
            + ", quantite=" + quantite + ", montantTotal=" + montantTotal
            + ", date=" + dateVente + "}";
    }
}
