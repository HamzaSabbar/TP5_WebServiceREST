package UDP_Exercice1;

import java.net.*;
import java.util.Random;
import java.util.Scanner;

public class Sender {

    private static String[] proverbes = {
        "Qui sème le vent récolte la tempête.",
        "Mieux vaut tard que jamais.",
        "L'union fait la force.",
        "Petit à petit l'oiseau fait son nid.",
        "Les murs ont des oreilles.",
        "Après la pluie le beau temps."
    };

    // Q2 : envoyer message fixe
    public static void envoyer() throws Exception {
        DatagramSocket socket = new DatagramSocket();
        String message = "Bonjour tout le monde";

        byte[] data = message.getBytes();
        InetAddress adresse = InetAddress.getByName("localhost");
        DatagramPacket paquet = new DatagramPacket(data, data.length, adresse, 7676);

        socket.send(paquet);
        System.out.println("Message envoyé : " + message);
        socket.close();
    }

    // Q5 : envoyer proverbe aléatoire vers port saisi au clavier
    public static void envoyerProverbe() throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le port du Receiver : ");
        int port = scanner.nextInt();

        DatagramSocket socket = new DatagramSocket();

        Random rand = new Random();
        String proverbe = proverbes[rand.nextInt(proverbes.length)];

        byte[] data = proverbe.getBytes();
        InetAddress adresse = InetAddress.getByName("localhost");
        DatagramPacket paquet = new DatagramPacket(data, data.length, adresse, port);

        socket.send(paquet);
        System.out.println("Proverbe envoyé : " + proverbe);
        socket.close();
    }
}