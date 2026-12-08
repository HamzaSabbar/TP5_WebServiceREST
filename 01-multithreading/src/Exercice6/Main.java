package Exercice6;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {

    // Q1 : Version séquentielle
    static void sequentiel() {
        System.out.println("\n===== Q1 : SÉQUENTIEL =====");
        long debut = System.currentTimeMillis();

        for (int i = 0; i <= 5000; i++) {
            System.out.println("sqrt(" + i + ") = " + Math.sqrt(i));
        }

        long fin = System.currentTimeMillis();
        System.out.println("Temps séquentiel : " + (fin - debut) + " ms");
    }

    // Q2 & Q3 : Version parallèle avec Runnable
    static void parallelRunnable() throws InterruptedException {
        System.out.println("\n===== Q3 : PARALLÈLE (Runnable) =====");
        long debut = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5); // 5 threads

        int total = 5001;
        int tranche = 100; // chaque thread calcule 100 racines

        for (int i = 0; i < total; i += tranche) {
            final int start = i;
            final int end = Math.min(i + tranche, total);

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    for (int j = start; j < end; j++) {
                        System.out.println("sqrt(" + j + ") = " + Math.sqrt(j));
                    }
                }
            });
        }

        // Q4 : shutdown
        executor.shutdown();
        while (!executor.isTerminated()) {
            Thread.sleep(100);
        }

        long fin = System.currentTimeMillis();
        System.out.println("Temps parallèle (Runnable) : " + (fin - debut) + " ms");
    }

    // Q5 & Q6 : Version parallèle avec Callable + Future (résultats dans l'ordre)
    static void parallelCallable() throws Exception {
        System.out.println("\n===== Q5 : PARALLÈLE (Callable + Future) =====");
        long debut = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        int total = 5001;
        int tranche = 100;

        // Stocker les futures dans une liste pour garder l'ordre
        List<Future<double[]>> futures = new ArrayList<>();

        for (int i = 0; i < total; i += tranche) {
            int end = Math.min(i + tranche, total);
            futures.add(executor.submit(new RootTask(i, end)));
        }

        executor.shutdown();

        // Parcourir les futures dans l'ordre → affichage ordonné
        for (int i = 0; i < futures.size(); i++) {
            double[] resultats = futures.get(i).get(); // bloque jusqu'à résultat
            int start = i * tranche;
            for (int j = 0; j < resultats.length; j++) {
                System.out.println("sqrt(" + (start + j) + ") = " + resultats[j]);
            }
        }

        long fin = System.currentTimeMillis();
        System.out.println("Temps parallèle (Callable) : " + (fin - debut) + " ms");
    }

    public static void main(String[] args) throws Exception {
        sequentiel();
        parallelRunnable();
        parallelCallable();
        System.out.println("\n===== FIN =====");
    }
}