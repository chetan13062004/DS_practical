import java.rmi.*;
import java.util.Scanner;

class Client {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            ServerIntf obj = (ServerIntf) Naming.lookup("rmi://localhost/Server");

            System.out.print("Enter num1: ");
            int a = sc.nextInt();

            System.out.print("Enter num2: ");
            int b = sc.nextInt();

            System.out.println("Addition: " + obj.addition(a, b));
            System.out.println("Subtraction: " + obj.substraction(a, b));
            System.out.println("Multiplication: " + obj.multiplication(a, b));
            System.out.println("Division: " + obj.division(a, b));
            System.out.println("Square: " + obj.square(a));
            System.out.println("Square Root: " + obj.squareroot(b));

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}