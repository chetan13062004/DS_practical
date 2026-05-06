import java.rmi.*;

public interface EchoIntf extends Remote {
    public String Say(String name) throws RemoteException;

}