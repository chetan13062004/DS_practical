import java.rmi.*;

public interface DistanceIntf extends Remote {
    double mileToKm(double mile) throws RemoteException;
}