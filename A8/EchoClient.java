import java.rmi.*;
import java.util.*;

public class EchoClient {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            EchoIntf obj = (EchoIntf) Naming.lookup("rmi://localhost/echoservice");

            System.out.println("Enter your name");
            String name = sc.nextLine();

            String res = obj.Say(name);

            System.out.println(res);

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }

}
