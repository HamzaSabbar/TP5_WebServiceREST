package UDP_Exercice2;

import java.net.*;

public class Receiver {
    public static void ecouter(int port) throws Exception {
        DatagramSocket socket = new DatagramSocket(port);
        System.out.println("Receiver en écoute sur le port " + port + "...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquet);

            String proverbe = new String(paquet.getData(), 0, paquet.getLength());
            System.out.println("Proverbe reçu depuis "
                + paquet.getAddress() + " : " + proverbe);
        }
    }
}