package org.example.ws;

import javax.xml.ws.Endpoint;

public class ServeurSOAP {
    public static void main(String[] args) {

        // URL ou le service sera publie
        String url = "http://localhost:9000/calculatrice";

        System.out.println("Demarrage du serveur SOAP...");

        // Endpoint.publish : publie le service sur l'URL donnee
        Endpoint.publish(url, new CalculatriceImp());

        System.out.println("Service SOAP demarre sur : " + url);
        System.out.println("WSDL disponible sur : " + url + "?wsdl");
    }
}
