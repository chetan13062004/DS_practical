import java.io.*;
import java.net.*;

public class Process0 {

    public static void main(String[] args) throws Exception {

        String nextIp = "localhost";
        ServerSocket server = new ServerSocket(5000);
        System.out.println("P0 have token, enter in CS");
        Thread.sleep(2000);

        Socket s = new Socket(nextIp, 5001);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        out.writeUTF("token");
        s.close();

        Socket back = server.accept();

        System.out.println("P0 got token");

        server.close();

    }

}