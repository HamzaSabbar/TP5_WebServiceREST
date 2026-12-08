package Exercice3;

public class Consommateur implements Runnable {
    private File<Integer> file;
    private int id;

    public Consommateur(File<Integer> file, int id) {
        this.file = file;
        this.id = id;
    }

    @Override
    public void run() {
        while (true) {
            try {
                int item = file.retirer();
                System.out.println("Consommateur " + id + " consomme : " + item);
                Thread.sleep(1000); // simule le temps de consommation
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}