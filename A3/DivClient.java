import java.rmi.*;
import java.util.Scanner;

public class DivClient {

    public static void main(String[] args) {
        try {

            String url = "rmi://localhost/divservice";
            Scanner sc = new Scanner(System.in);
            DivIntf obj = (DivIntf) Naming.lookup(url);

            System.out.print("n1");
            int n1 = sc.nextInt();

            System.out.print("n2");
            int n2 = sc.nextInt();

            int res = obj.div(n1, n2);

            System.out.print(res);

        } catch (Exception e) {

            System.out.println("Error" + e);
        }

    }

}
