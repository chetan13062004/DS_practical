import java.rmi.*;
import java.rmi.server.*;

public class TempImpl extends UnicastRemoteObject implements TempIntf {
    public TempImpl() throws RemoteException {
    }

    public double convert(int n) {
        return (n * 9 / 5) + 32;
    }

}