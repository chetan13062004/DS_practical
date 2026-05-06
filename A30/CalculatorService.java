import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(targetNamespace = "http://calculator/")
public class CalculatorService {

    @WebMethod
    public int add(int a, int b) {
        return a + b;
    }

    @WebMethod
    public int sub(int a, int b) {
        return a - b;
    }

    @WebMethod
    public int mul(int a, int b) {
        return a * b;
    }

    @WebMethod
    public int div(int a, int b) {
        return a / b;
    }
}