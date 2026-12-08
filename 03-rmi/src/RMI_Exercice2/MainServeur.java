package RMI_Exercice2;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainServeur {
    public static void main(String[] args) throws Exception {
        BanqueImpl banque = new BanqueImpl();

        banque.ajouterClient(new Client(1, "Ahmed", 5000));
        banque.ajouterClient(new Client(2, "Fatima", 3000));
        banque.ajouterClient(new Client(3, "Youssef", 8000));

        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("Banque", banque);

        System.out.println("Serveur Banque RMI demarre !");
        System.out.println("Clients : Ahmed(5000), Fatima(3000), Youssef(8000)");
    }
}
