import java.rmi.*;
import java.util.Scanner;

public class PowerClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            PowerIntf obj = (PowerIntf) Naming.lookup("rmi://localhost/powerservice");

            System.out.println("Enter n");
            int n = sc.nextInt();
            int res = obj.power(n);

            System.out.println("Result==" + res);

        } catch (Exception e) {
            System.out.println("error" + e);
        }

    }
}
