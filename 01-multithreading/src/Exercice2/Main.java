package Exercice2;

public class Main {

    static void sansSync() throws InterruptedException {
        System.out.println("\n===== SANS SYNCHRONISATION (probleme) =====");
        Compte compte = new Compte();
        JobAhmedEtFatima job = new JobAhmedEtFatima(compte);

        Thread ahmed = new Thread(job);
        Thread fatima = new Thread(job);

        ahmed.setName("Ahmed");
        fatima.setName("Fatima");

        ahmed.start();
        fatima.start();

        ahmed.join();
        fatima.join();

        System.out.println("Solde final : " + compte.getSolde());
    }

    static void avecSynchronized() throws InterruptedException {
        System.out.println("\n===== AVEC SYNCHRONIZED (resolu) =====");
        Compte compte = new Compte();
        JobAhmedEtFatimaSync job = new JobAhmedEtFatimaSync(compte);

        Thread ahmed = new Thread(job);
        Thread fatima = new Thread(job);

        ahmed.setName("Ahmed");
        fatima.setName("Fatima");

        ahmed.start();
        fatima.start();

        ahmed.join();
        fatima.join();

        System.out.println("Solde final : " + compte.getSolde());
    }

    static void avecLock() throws InterruptedException {
        System.out.println("\n===== AVEC REENTRANTLOCK (resolu) =====");
        Compte compte = new Compte();
        JobAhmedEtFatimaLock job = new JobAhmedEtFatimaLock(compte);

        Thread ahmed = new Thread(job);
        Thread fatima = new Thread(job);

        ahmed.setName("Ahmed");
        fatima.setName("Fatima");

        ahmed.start();
        fatima.start();

        ahmed.join();
        fatima.join();

        System.out.println("Solde final : " + compte.getSolde());
    }

    public static void main(String[] args) throws InterruptedException {
        sansSync();
        avecSynchronized();
        avecLock();
        System.out.println("\n===== FIN =====");
    }
}
