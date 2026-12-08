package Exercice3;

public class Producteur implements Runnable {
    private File<Integer> file;
    private int id;

    public Producteur(File<Integer> file, int id) {
        this.file = file;
        this.id = id;
    }

    @Override
    public void run() {
        int item = 0;
        while (true) {
            try {
                item++;
                System.out.println("Producteur " + id + " produit : " + item);
                file.deposer(item);
                Thread.sleep(500); // simule le temps de production
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}