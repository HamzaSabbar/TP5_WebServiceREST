package RMI_Exercice2;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class BanqueImpl extends UnicastRemoteObject implements BanqueInterface {
    private Map<Integer, Client> clients = new HashMap<>();

    public BanqueImpl() throws RemoteException {
        super();
    }

    public void ajouterClient(Client client) {
        clients.put(client.getId(), client);
    }

    @Override
    public double consulterSolde(int id) throws RemoteException {
        Client client = clients.get(id);
        if (client == null) return -1;
        return client.getSolde();
    }

    @Override
    public boolean retirer(int id, double montant) throws RemoteException {
        Client client = clients.get(id);
        if (client == null) return false;
        if (client.getSolde() < montant) {
            System.out.println("Solde insuffisant pour " + client.getNom());
            return false;
        }
        client.setSolde(client.getSolde() - montant);
        System.out.println(client.getNom() + " retire " + montant
            + " | Solde : " + client.getSolde());
        return true;
    }

    @Override
    public boolean transferer(int idSource, int idDest, double montant) throws RemoteException {
        Client source = clients.get(idSource);
        Client dest = clients.get(idDest);
        if (source == null || dest == null) return false;
        if (source.getSolde() < montant) {
            System.out.println("Solde insuffisant.");
            return false;
        }
        source.setSolde(source.getSolde() - montant);
        dest.setSolde(dest.getSolde() + montant);
        System.out.println("Transfert de " + montant + " : "
            + source.getNom() + " -> " + dest.getNom());
        return true;
    }

    @Override
    public String getNom(int id) throws RemoteException {
        Client client = clients.get(id);
        if (client == null) return "Introuvable";
        return client.getNom();
    }

    @Override
    public Client getClient(int id) throws RemoteException {
        return clients.get(id);
    }
}
