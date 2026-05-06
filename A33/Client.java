import convert.*;
import java.util.*;

public class Client {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter ");

        double miles = sc.nextDouble();
        ConvertServiceService service = new ConvertServiceService();
        ConvertService port = service.getConvertServicePort();

        double km = port.convert(miles);

        System.out.println("result " + km);
    }
}
