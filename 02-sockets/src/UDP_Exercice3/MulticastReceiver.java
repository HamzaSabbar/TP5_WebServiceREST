package UDP_Exercice3;

import java.net.*;

public class MulticastReceiver {
    private static final String ADRESSE_MULTICAST = "224.0.0.1";
    private static final int PORT = 8686;

    public static void ecouter() throws Exception {
        MulticastSocket socket = new MulticastSocket(PORT);
        InetAddress groupe = InetAddress.getByName(ADRESSE_MULTICAST);

        // s'abonner au groupe multicast
        socket.joinGroup(groupe);
        System.out.println("Receiver abonné au groupe " + ADRESSE_MULTICAST + ":" + PORT);

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquet);

            String proverbe = new String(paquet.getData(), 0, paquet.getLength());
            System.out.println("Proverbe reçu : " + proverbe);
        }
    }
}