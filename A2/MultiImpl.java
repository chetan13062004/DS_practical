import java.rmi.*;
import java.rmi.server.*;

public class MultiImpl extends UnicastRemoteObject implements MultiIntf {

    public MultiImpl() throws RemoteException {
    }

    public int mult(int n1, int n2) throws RemoteException {
        return n1 * n2;
    }
}
