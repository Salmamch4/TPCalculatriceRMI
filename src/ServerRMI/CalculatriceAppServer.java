package ServerRMI;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;

public class CalculatriceAppServer {
    public static void main(String args[]) throws RemoteException {
        try{
            LocateRegistry.createRegistry(1099);
            CalculatriceImpl od = new CalculatriceImpl();

            String url = "rmi://localhost/od";
            Naming.rebind(url,od);
            System.out.println("Serveur prêt");
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
