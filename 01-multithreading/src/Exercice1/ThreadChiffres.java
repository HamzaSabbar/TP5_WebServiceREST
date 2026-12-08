package Exercice1; 

class ThreadChiffres extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Chiffre : " + i);
        }
    }
}