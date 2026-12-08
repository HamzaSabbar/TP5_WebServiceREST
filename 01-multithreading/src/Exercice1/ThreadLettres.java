package Exercice1; 
class ThreadLettres extends Thread {
    @Override
    public void run() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.println("Lettre : " + c);
        }
    }
}