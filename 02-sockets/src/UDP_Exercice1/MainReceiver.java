package UDP_Exercice1;

public class MainReceiver {
    public static void main(String[] args) throws Exception {
        // Q4 : port depuis args
        if (args.length > 0) {
            int port = Integer.parseInt(args[0]);
            Receiver.ecouterAvecPort(port);
        } else {
            // Q1 : port fixe 7676
            Receiver.ecouter();
        }
    }
}