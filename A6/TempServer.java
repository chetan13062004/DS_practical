import java.rmi.*;

public class TempServer {

    public static void main(String[] args) {
        try {

            TempImpl obj = new TempImpl();
            Naming.rebind("rmi://localhost/convert", obj);
            System.out.println("started...");

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }
}
