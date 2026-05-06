import calculator.*;

public class Client {
    public static void main(String[] args) {

        CalculatorServiceService service = new CalculatorServiceService();
        CalculatorService port = service.getCalculatorServicePort();

        System.out.println("Add: " + port.add(10, 5));
        System.out.println("Sub: " + port.sub(10, 5));
        System.out.println("Mul: " + port.mul(10, 5));
        System.out.println("Div: " + port.div(10, 5));
    }
}