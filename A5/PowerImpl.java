import java.rmi.*;
import java.rmi.server.*;

public class PowerImpl extends UnicastRemoteObject implements PowerIntf {
    public PowerImpl() throws RemoteException {

    }

    public int power(int n) throws RemoteException {
        return (int) Math.pow(2, n);
    }

}