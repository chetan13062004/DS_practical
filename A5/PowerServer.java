import java.rmi.*;

public class PowerServer {

    public static void main(String[] args) {

        try {
            PowerImpl obj = new PowerImpl();
            Naming.rebind("rmi://localhost/powerservice", obj);
            System.out.println("Started...");

        } catch (Exception e) {
            System.out.println("error" + e);
        }
    }
}
