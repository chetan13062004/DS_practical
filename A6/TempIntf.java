
import java.rmi.*;

public interface TempIntf extends Remote {

    public double convert(int n) throws RemoteException;
}