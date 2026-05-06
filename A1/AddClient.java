import java.rmi.*;
import java.util.Scanner;

public class AddClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            // Replace with SERVER IP
            String url = "rmi://localhost/AddService";

            AddIntf obj = (AddIntf) Naming.lookup(url);

            System.out.print("Enter number 1: ");
            int a = sc.nextInt();

            System.out.print("Enter number 2: ");
            int b = sc.nextInt();

            int result = obj.add(a, b);

            System.out.println("Addition = " + result);

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}