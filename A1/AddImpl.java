import java.rmi.*;
import java.rmi.server.*;

public class AddImpl extends UnicastRemoteObject implements AddIntf {

    public AddImpl() throws RemoteException {
    }

    public int add(int a, int b) throws RemoteException {
        System.out.println("Request handled by thread: " + Thread.currentThread().getName());
        return a + b;
    }
}v