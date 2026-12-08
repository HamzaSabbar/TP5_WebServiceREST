package org.example;

import com.example.client.ICalculatrice;
import com.example.client.CalculatriceImpService;

public class Main {
    public static void main(String[] args) {

        // creer le service -> se connecte au serveur SOAP
        CalculatriceImpService service = new CalculatriceImpService();

        // recuperer le port -> proxy vers le serveur
        ICalculatrice port = service.getCalculatriceImpPort();

        // appeler les methodes a distance
        System.out.println("Addition 50 + 40 = " + port.add(50, 40));
        System.out.println("Multiplication 6 * 7 = " + port.multiply(6, 7));
        System.out.println("Soustraction 100 - 30 = " + port.subtract(100, 30));
        System.out.println("Division 100 / 4 = " + port.divide(100, 4));

        // test division par zero
        try {
            System.out.println("Division 10 / 0 = " + port.divide(10, 0));
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
