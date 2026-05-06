import java.rmi.*;
import java.util.*;

public class CompClient {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter s1");
            System.out.println("Enter s2");

            String s1 = sc.nextLine();
            String s2 = sc.nextLine();

            CompIntf obj = (CompIntf) Naming.lookup("rmi://localhost/compare");

            String res = obj.Check(s1, s2);

            System.out.println("result " + res);

        } catch (Exception e) {
            System.out.println("Error" + e);

        }

    }

}
