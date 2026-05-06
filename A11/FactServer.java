import java.rmi.*;

public class FactServer {

    public static void main(String[] args) {
        try {
            FactImpl obj = new FactImpl();

            Naming.rebind("rmi://localhost/factservice", obj);

            System.out.println("Factorial Server started...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}