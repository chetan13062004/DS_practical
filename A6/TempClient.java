import java.rmi.*;
import java.util.*;

public class TempClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter ");
            int n = sc.nextInt();

            TempIntf obj = (TempIntf) Naming.lookup("rmi://localhost/convert");

            double res = obj.convert(n);
            System.out.println("res=" + res);

        } catch (Exception e) {
            System.out.println("Error" + e);
        }

    }

}
