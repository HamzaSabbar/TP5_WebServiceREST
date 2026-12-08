package UDP_Exercice1;

import java.net.*;

public class Receiver {

    // Q1 : port fixe
    public static void ecouter() throws Exception {
        DatagramSocket socket = new DatagramSocket(7676);
        System.out.println("Receiver en écoute sur le port 7676...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquet); // attend un paquet UDP

            String message = new String(paquet.getData(), 0, paquet.getLength());
            System.out.println("Message reçu : " + message);
        }
    }

    // Q4 : port depuis les arguments main
    public static void ecouterAvecPort(int port) throws Exception {
        DatagramSocket socket = new DatagramSocket(port);
        System.out.println("Receiver en écoute sur le port " + port + "...");

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
            socket.receive(paquet);

            String message = new String(paquet.getData(), 0, paquet.getLength());
            System.out.println("Message reçu : " + message);
        }
    }
}