
import java.io.*;
import java.net.*;

public class Pract0 {

    public static void main(String[] args) throws Exception {

        String nextIp = "localhost";
        ServerSocket server = new ServerSocket(6000);

        String token = "TOKEN";

        while (true) {
            System.out.println("P0 have token");
            Thread.sleep(3000);

            Socket send = new Socket(nextIp, 6001);
            DataOutputStream out = new DataOutputStream(send.getOutputStream());
            out.writeUTF(token);

            Socket back = server.accept();
            DataInputStream in = new DataInputStream(back.getInputStream());
            token = in.readUTF();

            System.out.println("p0 got again");

        }

    }

}