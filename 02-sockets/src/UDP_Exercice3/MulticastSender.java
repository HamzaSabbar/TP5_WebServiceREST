package UDP_Exercice3;

import java.net.*;
import java.util.Random;

public class MulticastSender {
    private static final String ADRESSE_MULTICAST = "224.0.0.1";
    private static final int PORT = 8686;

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

    public static void envoyer() throws Exception {
        MulticastSocket socket = new MulticastSocket();

        Random rand = new Random();
        String proverbe = proverbes[rand.nextInt(proverbes.length)];

        byte[] data = proverbe.getBytes();
        InetAddress groupe = InetAddress.getByName(ADRESSE_MULTICAST);
        DatagramPacket paquet = new DatagramPacket(data, data.length, groupe, PORT);

        socket.send(paquet);
        System.out.println("Proverbe envoyé au groupe : " + proverbe);
        socket.close();
    }
}