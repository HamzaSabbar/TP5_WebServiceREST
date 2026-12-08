package Exercice1; 

public class Main {

    static void question1() {
        System.out.println("\n===== Q1 : SÉQUENTIEL =====");
        for (int i = 1; i <= 10; i++)
            System.out.println("Chiffre : " + i);
        for (char c = 'a'; c <= 'z'; c++)
            System.out.println("Lettre : " + c);
    }

    static void question2() throws InterruptedException {
        System.out.println("\n===== Q2 : CONCURRENT (Thread) =====");
        ThreadChiffres t1 = new ThreadChiffres();
        ThreadLettres t2 = new ThreadLettres();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
    }

    static void question4() throws InterruptedException {
        System.out.println("\n===== Q4 : RUNNABLE =====");
        Thread r1 = new Thread(new RunnableChiffres());
        Thread r2 = new Thread(new RunnableLettres());
        r1.start();
        r2.start();
        r1.join();
        r2.join();
    }

    static void question6() throws InterruptedException {
        System.out.println("\n===== Q6 : PRIORITÉS =====");
        Thread p1 = new Thread(new RunnableChiffres());
        Thread p2 = new Thread(new RunnableLettres());
        p1.setPriority(Thread.MIN_PRIORITY);
        p2.setPriority(Thread.MAX_PRIORITY);
        p1.start();
        p2.start();
        p1.join();
        p2.join();
    }

    static void question7() throws InterruptedException {
        System.out.println("\n===== Q7 : JOIN =====");
        Thread j1 = new Thread(new RunnableChiffres());
        Thread j2 = new Thread(new RunnableLettres());
        j1.start();
        j1.join();
        j2.start();
        j2.join();
    }

    public static void main(String[] args) throws InterruptedException {
        question1();
        question2();
        question4();
        question6();
        question7();
        System.out.println("\n===== FIN =====");
    }
}