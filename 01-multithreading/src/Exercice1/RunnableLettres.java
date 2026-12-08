package Exercice1; 
class RunnableLettres implements Runnable {
    @Override
    public void run() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.println("Lettre : " + c);
        }
    }
}