
import java.io.*;
import java.net.*;

public class Process1 {

    public static void main(String[] args) throws Exception {
        String nextIp = "localhost";

        ServerSocket server = new ServerSocket(5001);

        Socket s = server.accept();

        DataInputStream in = new DataInputStream(s.getInputStream());

        if (in.readUTF().equals("token")) {
            System.out.println("P1 got");
            Thread.sleep(2000);
        }

        Socket send = new Socket(nextIp, 5000);
        DataOutputStream out = new DataOutputStream(send.getOutputStream());
        out.writeUTF("token");

        send.close();
        s.close(); // add this
        server.close();

    }
}
