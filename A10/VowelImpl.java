import java.rmi.*;
import java.rmi.server.*;

public class VowelImpl extends UnicastRemoteObject implements VowelIntf {

    public VowelImpl() throws RemoteException {}

    public int countVowels(String str) throws RemoteException {
        System.out.println("Handled by: " + Thread.currentThread().getName());

        int count = 0;
        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }
        }

        return count;
    }
}