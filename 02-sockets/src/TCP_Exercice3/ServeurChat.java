package TCP_Exercice3;

import java.io.*;
import java.net.*;
import java.util.*;

public class ServeurChat {
    private static List<PrintWriter> clients = new ArrayList<>();

    public static synchronized void diffuser(String message) {
        for (PrintWriter client : clients) {
            client.println(message);
        }
    }

    public static void demarrer() throws IOException {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Serveur Chat démarré sur le port 5000...");

        while (true) {
            Socket socket = serverSocket.accept();

            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                    );
                    PrintWriter out = new PrintWriter(
                        socket.getOutputStream(), true
                    );

                    synchronized (clients) {
                        clients.add(out);
                    }

                    String pseudo = in.readLine();
                    System.out.println(pseudo + " connecté.");
                    diffuser("*** " + pseudo + " a rejoint le chat ***");

                    String message;
                    while ((message = in.readLine()) != null) {
                        System.out.println(pseudo + " : " + message);
                        diffuser(pseudo + " : " + message);
                    }

                    diffuser("*** " + pseudo + " a quitté le chat ***");
                    synchronized (clients) {
                        clients.remove(out);
                    }
                    socket.close();

                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}