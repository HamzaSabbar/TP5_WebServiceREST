package Exercice2;

import java.util.concurrent.locks.ReentrantLock;

public class JobAhmedEtFatimaLock implements Runnable {
    private final Compte compte;
    private final ReentrantLock lock = new ReentrantLock();

    public JobAhmedEtFatimaLock(Compte compte) {
        this.compte = compte;
    }

    public boolean doRetrait(int montant) {
        String nom = Thread.currentThread().getName();
        lock.lock();
        try {
            if (compte.getSolde() >= montant) {
                System.out.println(nom + " verifie le solde : " + compte.getSolde());
                Thread.sleep(200);
                compte.retirer(montant);
                System.out.println(nom + " retire " + montant + " | Solde : " + compte.getSolde());
                return compte.getSolde() > 0;
            }

            System.out.println(nom + " : solde insuffisant (" + compte.getSolde() + ")");
            return false;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted() && doRetrait(10)) {
        }
    }
}
