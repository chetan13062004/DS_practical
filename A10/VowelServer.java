import java.rmi.*;

public class VowelServer {

    public static void main(String[] args) {
        try {
            VowelImpl obj = new VowelImpl();

            Naming.rebind("rmi://localhost/vowelservice", obj);

            System.out.println("Vowel Server started...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}