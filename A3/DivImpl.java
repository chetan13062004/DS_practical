import java.rmi.*;
import java.rmi.server.*;

public class DivImpl extends UnicastRemoteObject implements DivIntf {
    public DivImpl() throws RemoteException {
    }

    public int div(int n1, int n2) {
        if (n2 == 0) {
            System.out.println("Not possible");
        }
        return n1 / n2;
    }

}