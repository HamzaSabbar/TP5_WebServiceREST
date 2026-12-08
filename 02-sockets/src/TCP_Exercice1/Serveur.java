package TCP_Exercice1;

import java.io.*;
import java.net.*;
import java.util.Random;

public class Serveur {
    // Q1 : liste de proverbes
    private static String[] proverbes = {
        "Qui sème le vent récolte la tempête.",
        "Mieux vaut tard que jamais.",
        "L'union fait la force.",
        "Petit à petit l'oiseau fait son nid.",
        "Les murs ont des oreilles.",
        "Après la pluie le beau temps."
    };

    // Q1 : choisir un proverbe aléatoire
    public static String getProverbe() {
        Random rand = new Random();
        return proverbes[rand.nextInt(proverbes.length)];
    }

    // Q1 : démarrer le serveur (sans thread)
    public static void demarrer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Serveur démarré sur le port 1234...");

        while (true) {
            Socket socket = serverSocket.accept(); // attend un client
            System.out.println("Client connecté : " + socket.getInetAddress());

            // envoyer le proverbe au client
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            out.println(getProverbe());

            socket.close();
        }
    }

    // Q4 : démarrer le serveur AVEC thread par client
    public static void demarrerAvecThread() throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Serveur (multi-thread) démarré sur le port 1234...");

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté : " + socket.getInetAddress());

            // un thread par client
            new Thread(() -> {
                try {
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                    out.println(getProverbe());
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}