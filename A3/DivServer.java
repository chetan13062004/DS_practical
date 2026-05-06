import java.rmi.Naming;

public class DivServer {

    public static void main(String[] args) {

        try {
            DivImpl obj = new DivImpl();
            Naming.rebind("rmi://localhost/divservice", obj);
            System.out.println("server....");

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }

}
