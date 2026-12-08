package Exercice3;

import java.util.LinkedList;

public class File<T> {
    private LinkedList<T> buffer = new LinkedList<>();
    private int capacite;

    public File(int capacite) {
        this.capacite = capacite;
    }

    // Producteur dépose un item
    public synchronized void deposer(T item) throws InterruptedException {
        while (buffer.size() == capacite) {
            System.out.println("File pleine - Producteur attend...");
            wait(); // attend qu'un consommateur retire un item
        }
        buffer.add(item);
        System.out.println("Produit : " + item + " | Taille file : " + buffer.size());
        notifyAll(); // réveille les consommateurs
    }

    // Consommateur retire un item
    public synchronized T retirer() throws InterruptedException {
        while (buffer.isEmpty()) {
            System.out.println("File vide - Consommateur attend...");
            wait(); // attend qu'un producteur dépose un item
        }
        T item = buffer.poll();
        System.out.println("Consommé : " + item + " | Taille file : " + buffer.size());
        notifyAll(); // réveille les producteurs
        return item;
    }
}