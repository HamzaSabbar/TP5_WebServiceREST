package TCP_Exercice1;

import java.io.*;
import java.net.*;

public class Client {
    public static void connecter() throws IOException {
        Socket socket = new Socket("localhost", 1234); // connexion au serveur

        // lire le proverbe reçu
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        String proverbe = in.readLine();
        System.out.println("Proverbe reçu : " + proverbe);

        socket.close();
    }
}