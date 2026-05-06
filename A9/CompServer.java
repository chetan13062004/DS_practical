import java.rmi.*;

public class CompServer {

    public static void main(String[] args) {
        try {
            CompImpl obj = new CompImpl();
            Naming.rebind("rmi://localhost/compare", obj);
            System.out.println("Server...");

        } catch (Exception e) {
            System.out.println("Error" + e);

        }

    }

}
