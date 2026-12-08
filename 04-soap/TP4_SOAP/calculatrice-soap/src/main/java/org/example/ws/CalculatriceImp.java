package org.example.ws;

import javax.jws.WebService;

// endpointInterface : lie l'implementation a l'interface
@WebService(endpointInterface = "org.example.ws.ICalculatrice")
public class CalculatriceImp implements ICalculatrice {

    @Override
    public double add(double x, double y) {
        System.out.println("Addition : " + x + " + " + y);
        return x + y;
    }

    @Override
    public double multiply(double x, double y) {
        System.out.println("Multiplication : " + x + " * " + y);
        return x * y;
    }

    @Override
    public double subtract(double x, double y) {
        System.out.println("Soustraction : " + x + " - " + y);
        return x - y;
    }

    @Override
    public double divide(double x, double y) throws ArithmeticException {
        // Q5 : gestion division par zero
        if (y == 0) {
            throw new ArithmeticException("Division par zero impossible !");
        }
        System.out.println("Division : " + x + " / " + y);
        return x / y;
    }
}
