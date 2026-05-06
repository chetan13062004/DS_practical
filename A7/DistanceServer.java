import java.rmi.*;

public class DistanceServer {
    public static void main(String[] args) {
        try {
            DistanceImpl obj = new DistanceImpl();

            Naming.rebind("rmi://localhost/distservice", obj);

            System.out.println("Distance Server started...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}