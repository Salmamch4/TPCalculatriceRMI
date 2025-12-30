package ServerRMI;
import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class CalculatriceImpl extends UnicastRemoteObject implements CalculatriceIntrf {
    public CalculatriceImpl() throws RemoteException{};

    public int add(int a,int b){
        return a + b;
    }
    public int sub(int a,int b){
        return a - b;
    }
    public int mul(int a,int b){
        return a * b;
    }
    public int div(int a,int b){
        return a / b;
    }
}
