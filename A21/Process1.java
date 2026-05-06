import java.io.*;
import java.net.*;

public class Process1 {
    public static void main(String[] args) throws Exception {

        String nextIP = "localhost"; // Process0 IP
        ServerSocket server = new ServerSocket(5001);

        while (true) {

            // Receive token
            Socket s = server.accept();
            DataInputStream in = new DataInputStream(s.getInputStream());

            if (in.readUTF().equals("TOKEN")) {
                System.out.println("P1: Got token → Enter CS");
                Thread.sleep(2000);
            }

            // Send back to Process0
            Socket send = new Socket(nextIP, 5000);
            DataOutputStream out = new DataOutputStream(send.getOutputStream());
            out.writeUTF("TOKEN");
            send.close();
        }
    }
}