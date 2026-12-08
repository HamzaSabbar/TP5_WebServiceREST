package Exercice3;

public class Main {
    public static void main(String[] args) {

        File<Integer> file = new File<>(5); // capacité max = 5

        // Créer 2 producteurs
        Thread p1 = new Thread(new Producteur(file, 1));
        Thread p2 = new Thread(new Producteur(file, 2));

        // Créer 2 consommateurs
        Thread c1 = new Thread(new Consommateur(file, 1));
        Thread c2 = new Thread(new Consommateur(file, 2));

        // Lancer tout le monde
        p1.start();
        p2.start();
        c1.start();
        c2.start();
    }
}
