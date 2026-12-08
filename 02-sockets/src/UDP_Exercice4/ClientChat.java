package UDP_Exercice4;

import java.net.*;
import java.util.Scanner;

public class ClientChat {
    private static final String ADRESSE_MULTICAST = "224.0.0.1";
    private static final int PORT = 8686;

    public static void demarrer() throws Exception {
        Scanner scanner = new Scanner(System.in);

        // saisir le pseudo
        System.out.print("Entrez votre pseudo : ");
        String pseudo = scanner.nextLine();

        MulticastSocket socket = new MulticastSocket(PORT);
        InetAddress groupe = InetAddress.getByName(ADRESSE_MULTICAST);

        // s'abonner au groupe multicast
        socket.joinGroup(groupe);
        System.out.println("Connecté au chat ! Tapez vos messages :");

        // thread RECEPTION : affiche les messages reçus en arrière-plan
        new Thread(() -> {
            try {
                while (true) {
                    byte[] buffer = new byte[1024];
                    DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(paquet);

                    String message = new String(paquet.getData(), 0, paquet.getLength());
                    System.out.println(message); // ex: "Ahmed : Salam !"
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        // thread principal ENVOI : saisie au clavier
        while (scanner.hasNextLine()) {
            String texte = scanner.nextLine();
            String message = pseudo + " : " + texte;

            byte[] data = message.getBytes();
            DatagramPacket paquet = new DatagramPacket(
                data, data.length, groupe, PORT
            );
            socket.send(paquet);
        }

        socket.leaveGroup(groupe);
        socket.close();
    }
}