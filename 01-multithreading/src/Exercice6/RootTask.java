package Exercice6;

import java.util.concurrent.Callable;

public class RootTask implements Callable<double[]> {
    private int debut;
    private int fin;

    public RootTask(int debut, int fin) {
        this.debut = debut;
        this.fin = fin;
    }

    @Override
    public double[] call() {
        double[] resultats = new double[fin - debut];
        for (int i = debut; i < fin; i++) {
            resultats[i - debut] = Math.sqrt(i);
        }
        return resultats;
    }
}