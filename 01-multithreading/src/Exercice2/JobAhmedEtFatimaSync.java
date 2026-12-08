package Exercice2;

public class JobAhmedEtFatimaSync implements Runnable {
    private final Compte compte;

    public JobAhmedEtFatimaSync(Compte compte) {
        this.compte = compte;
    }

    public synchronized boolean doRetrait(int montant) {
        String nom = Thread.currentThread().getName();

        if (compte.getSolde() >= montant) {
            System.out.println(nom + " verifie le solde : " + compte.getSolde());
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
            compte.retirer(montant);
            System.out.println(nom + " retire " + montant + " | Solde : " + compte.getSolde());
            return compte.getSolde() > 0;
        }

        System.out.println(nom + " : solde insuffisant (" + compte.getSolde() + ")");
        return false;
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted() && doRetrait(10)) {
        }
    }
}
