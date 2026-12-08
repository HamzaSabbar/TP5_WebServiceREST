package Exercice2;

public class Compte {
    private int solde;

    public Compte() {
        this(1000);
    }

    public Compte(int soldeInitial) {
        this.solde = soldeInitial;
    }

    public int getSolde() {
        return solde;
    }

    public void retirer(int montant) {
        solde -= montant;
    }
}
