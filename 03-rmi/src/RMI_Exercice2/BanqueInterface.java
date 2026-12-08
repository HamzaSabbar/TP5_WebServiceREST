package RMI_Exercice2;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BanqueInterface extends Remote {
    double consulterSolde(int id) throws RemoteException;

    boolean retirer(int id, double montant) throws RemoteException;

    boolean transferer(int idSource, int idDest, double montant) throws RemoteException;

    String getNom(int id) throws RemoteException;

    Client getClient(int id) throws RemoteException;
}
