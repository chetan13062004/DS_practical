import java.rmi.*;

class Server {
    public static void main(String[] args) {
        try {
            ServerImpl obj = new ServerImpl();
            Naming.rebind("rmi://localhost/Server", obj);
            System.out.println("Server started...");
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}