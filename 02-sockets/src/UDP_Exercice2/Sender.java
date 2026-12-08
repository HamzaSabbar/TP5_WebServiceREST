package UDP_Exercice2;

import java.net.*;
import java.util.Random;

public class Sender {
    private static String[] proverbes = {
        "Qui sème le vent récolte la tempête.",
        "Mieux vaut tard que jamais.",
        "L'union fait la force.",
        "Petit à petit l'oiseau fait son nid.",
        "Les murs ont des oreilles.",
        "Après la pluie le beau temps.",
        "Il ne faut pas vendre la peau de l'ours.",
        "Mieux vaut prévenir que guérir."
    };

    public static void envoyerProverbe(int port) throws Exception {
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