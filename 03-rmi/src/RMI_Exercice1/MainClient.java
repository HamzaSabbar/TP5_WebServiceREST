package RMI_Exercice1;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainClient {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);

        FibonacciInterface fibonacci = (FibonacciInterface) registry.lookup("Fibonacci");

        System.out.println("Fibonacci(10) = " + fibonacci.fibonacci(10));
        System.out.println("Fibonacci(20) = " + fibonacci.fibonacci(20));
        System.out.println("Fibonacci(30) = " + fibonacci.fibonacci(30));
    }
}
