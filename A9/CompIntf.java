import java.rmi.*;

public interface CompIntf extends Remote{

	public String Check(String s1,String s2) throws RemoteException;
}