import hello.*;
import java.util.*;

public class Client {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
        String name = sc.nextLine();

        HelloServiceService service = new HelloServiceService();
        HelloService port = service.getHelloServicePort();

        String res = port.say(name);

        System.out.println(res);
    }

}
