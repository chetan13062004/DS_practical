import java.rmi.*;

public class EchoServer {
    public static void main(String[] args) {
        try {
            EchoImpl obj = new EchoImpl();
            Naming.rebind("rmi://localhost/echoservice", obj);
            System.out.println("Serve...");

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }

}
