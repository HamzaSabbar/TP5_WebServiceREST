package RMI_Exercice1;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class FibonacciImpl extends UnicastRemoteObject implements FibonacciInterface {

    public FibonacciImpl() throws RemoteException {
        super();
    }

    @Override
    public long fibonacci(int n) throws RemoteException {
        if (n <= 1) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
