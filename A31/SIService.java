import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(targetNamespace = "http://si/")
public class SIService {

    @WebMethod
    public double calculateSI(double p, double r, double t) {
        return (p * r * t) / 100;
    }
}