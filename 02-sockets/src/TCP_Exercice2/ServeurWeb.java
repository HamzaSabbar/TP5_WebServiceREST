package TCP_Exercice2;

import java.io.*;
import java.net.*;

public class ServeurWeb {

    // Q1 : réponse HTML hardcodée
    private static String getCorps() {
        return "<HTML><TITLE>Mon serveur</TITLE>"
             + "Cette page a été envoyée par mon <B>Serveur</B>"
             + "</HTML>";
    }

    // Q3 : lire le corps depuis un fichier HTML
    private static String getCorpsDepuisFichier() throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader("index.html"));
        StringBuilder sb = new StringBuilder();
        String ligne;
        while ((ligne = reader.readLine()) != null) {
            sb.append(ligne).append("\n");
        }
        reader.close();
        return sb.toString();
    }

    // Q1 & Q2 : serveur simple SANS thread
    public static void demarrer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(8000);
        System.out.println("Serveur Web démarré → http://localhost:8000");

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Navigateur connecté : " + socket.getInetAddress());

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // réponse HTTP obligatoire
            out.println("HTTP/1.0 200 OK\n");
            out.println(getCorps()); // Q1 : hardcodé
            // out.println(getCorpsDepuisFichier()); // Q3 : depuis fichier

            socket.close();
        }
    }

    // Q4 : serveur AVEC thread par connexion
    public static void demarrerAvecThread() throws IOException {
        ServerSocket serverSocket = new ServerSocket(8000);
        System.out.println("Serveur Web (multi-thread) démarré → http://localhost:8000");

        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Navigateur connecté : " + socket.getInetAddress());

            new Thread(() -> {
                try {
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                    out.println("HTTP/1.0 200 OK\n");
                    out.println(getCorps());
                    // out.println(getCorpsDepuisFichier()); // Q3
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}