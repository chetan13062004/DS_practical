import java.rmi.*;
import java.rmi.server.*;

public class DistanceImpl extends UnicastRemoteObject implements DistanceIntf {

    public DistanceImpl() throws RemoteException {
    }

    public double mileToKm(double mile) throws RemoteException {
        System.out.println("Handled by: " + Thread.currentThread().getName());
        return mile * 1.60934; // conversion formula
    }
}