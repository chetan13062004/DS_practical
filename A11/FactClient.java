import java.rmi.*;
import java.util.Scanner;

public class FactClient {

    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            FactIntf obj = (FactIntf) Naming.lookup("rmi://localhost/factservice");

            System.out.print("Enter number: ");
            int n = sc.nextInt();

            long result = obj.factorial(n);

            System.out.println("Factorial = " + result);

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}