import javax.xml.ws.Endpoint;

public class Server {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8000/hello", new HelloService());
        System.out.println("Started...");
    }
}
