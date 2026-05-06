import java.rmi.*;
import java.rmi.server.*;

public class CompImpl extends UnicastRemoteObject implements CompIntf {

    public CompImpl() throws RemoteException {
    }

    public String Check(String s1, String s2) {
        if (s1.compareTo(s2) > 0) {
            return s1;
        } else if (s1.compareTo(s2) < 0) {
            return s2;
        } else {
            return "both equal";
        }

    }

}