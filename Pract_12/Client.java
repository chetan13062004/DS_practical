import convert.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        CalculatorServiceService service = new CalculatorServiceService();
        CalculatorService port = service.getCalculatorServicePort();

        System.out.println("ADDITION " + port.add(a, b));
        System.out.println("Sub " + port.sub(a, b));
    }

}
