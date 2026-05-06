import java.rmi.*;

public interface MultiIntf extends Remote {
    int mult(int n1,  int n2) throws RemoteException;
}
