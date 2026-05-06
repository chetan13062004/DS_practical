import java.rmi.*;

public interface PowerIntf extends Remote {
    int power(int n) throws RemoteException;
}
