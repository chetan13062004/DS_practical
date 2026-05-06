import si.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double p = sc.nextDouble();

        System.out.print("Enter Rate: ");
        double r = sc.nextDouble();

        System.out.print("Enter Time: ");
        double t = sc.nextDouble();

        SIServiceService service = new SIServiceService();
        SIService port = service.getSIServicePort();

        double result = port.calculateSI(p, r, t);

        System.out.println("Simple Interest: " + result);
    }
}