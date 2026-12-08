package RMI_Exercice1;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainServeur {
    public static void main(String[] args) throws Exception {
        FibonacciImpl fibonacci = new FibonacciImpl();

        Registry registry = LocateRegistry.createRegistry(1099);

        registry.rebind("Fibonacci", fibonacci);

        System.out.println("Serveur RMI Fibonacci demarre !");
    }
}
