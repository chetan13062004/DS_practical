import javax.jws.WebService;
import javax.jws.WebMethod;

@WebService(targetNamespace = "http://convert/")
public class ConvertService {
    @WebMethod
    public double convert(double miles) {
        return miles * 1.609;
    }
}