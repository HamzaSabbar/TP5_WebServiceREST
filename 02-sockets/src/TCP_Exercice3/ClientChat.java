package TCP_Exercice3;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientChat {
    public static void connecter() throws IOException {
        Socket socket = new Socket("localhost", 5000);
        Scanner scanner = new Scanner(System.in);

        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        System.out.print("Entrez votre pseudo : ");
        String pseudo = scanner.nextLine();
        out.println(pseudo);

        // thread pour RECEVOIR pendant la saisie
        new Thread(() -> {
            try {
                String message;
                while ((message = in.readLine()) != null) {
                    System.out.println(message);
                }
            } catch (IOException e) {
                System.out.println("Déconnecté.");
            }
        }).start();

        // thread principal : ENVOYER
        System.out.println("Tapez vos messages :");
        while (scanner.hasNextLine()) {
            out.println(scanner.nextLine());
        }

        socket.close();
    }
}