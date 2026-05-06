import java.rmi.Naming;

public class MultiServer {
    public MultiServer() {
    }

    public static void main(String[] args) {
        try {
            MultiImpl mp = new MultiImpl();
            Naming.rebind("rmi://localhost/multservice", mp);
            System.out.println("server....");

        } catch (Exception e) {
            System.out.println("ERROR");
        }

    }

}