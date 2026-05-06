import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(targetNamespace = "http://cal/")
public class CalculatorService {
    @WebMethod
    public int add(int a, int b) {
        return a + b;
    }

    @WebMethod
    public int sub(int a, int b) {
        return a - b;
    }

}