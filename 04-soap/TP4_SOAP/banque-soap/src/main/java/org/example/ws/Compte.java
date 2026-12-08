package org.example.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlTransient;
import java.util.Date;

// XmlAccessorType : controle la serialisation XML
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {
    private int id;
    private double solde;

    // @XmlTransient : ignore ce champ dans la serialisation XML (Java <-> XML)
    @XmlTransient
    private Date dateCreation;

    public Compte() {}

    public Compte(int id, double solde, Date dateCreation) {
        this.id = id;
        this.solde = solde;
        this.dateCreation = dateCreation;
    }

    public int getId() { return id; }
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public Date getDateCreation() { return dateCreation; }

    @Override
    public String toString() {
        return "Compte{id=" + id + ", solde=" + solde
            + ", dateCreation=" + dateCreation + "}";
    }
}
