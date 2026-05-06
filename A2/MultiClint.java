import java.rmi.*;
import java.util.Scanner;

public class MultiClint {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            String url = "rmi://localhost/multservice";

            MultiIntf obj = (MultiIntf) Naming.lookup(url);

            System.out.print("Enter n1");
            int n1 = sc.nextInt();

            System.out.print("Enter n2");
            int n2 = sc.nextInt();

            int res = obj.mult(n1, n2);

            System.out.print(res);

        } catch (Exception e) {
            System.out.println("ERROR" + e);
        }

    }

}