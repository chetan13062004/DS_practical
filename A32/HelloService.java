import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(targetNamespace = "http://hello/")

public class HelloService {
    @WebMethod
    public String say(String name) {
        return "Hello "   + name;
    }
}