package RMI_Exercice1;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface FibonacciInterface extends Remote {
    long fibonacci(int n) throws RemoteException;
}
