package org.example.ws;

import javax.xml.ws.Endpoint;

public class ServeurElectroShop {
    public static void main(String[] args) {
        String url = "http://localhost:9002/electroshop";

        System.out.println("Demarrage du serveur ElectroShop SOAP...");
        Endpoint.publish(url, new ElectroShopImp());
        System.out.println("Service ElectroShop demarre sur : " + url);
        System.out.println("WSDL disponible sur : " + url + "?wsdl");
    }
}
