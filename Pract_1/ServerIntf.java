import java.rmi.*;

public interface ServerIntf extends Remote {

    int addition(int a, int b) throws RemoteException;

    int substraction(int a, int b) throws RemoteException;

    int multiplication(int a, int b) throws RemoteException;

    int division(int a, int b) throws RemoteException;

    int square(int a) throws RemoteException;

    int squareroot(int a) throws RemoteException;

    void palindrome(String str) throws RemoteException;

    void isequalstring(String s1, String s2) throws RemoteException;
}