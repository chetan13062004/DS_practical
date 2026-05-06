
import java.io.*;
import java.net.*;

public class Pract1 {

    public static void main(String[] args) throws Exception {

        String nextIp = "localhost";
        ServerSocket server = new ServerSocket(6001);

        while (true) {
            Socket back = server.accept();
            DataInputStream in = new DataInputStream(back.getInputStream());

            if (in.readUTF().equals("TOKEN")) {
                System.out.println("P1 got");
                Thread.sleep(2000);
            }

            Socket send = new Socket(nextIp, 6000);
            DataOutputStream out = new DataOutputStream(send.getOutputStream());
            out.writeUTF("TOKEN");

        }
    }

}