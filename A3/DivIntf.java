import java.rmi.*;

public interface DivIntf extends Remote {
    public int div(int n1,  int n2) throws RemoteException;
}