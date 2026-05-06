// import java.io.*;
// import java.net.*;

// public class Process0 {
//     public static void main(String[] args) throws Exception {

//         String nextIP = "localhost"; // Process1 IP
//         ServerSocket server = new ServerSocket(5000);

//         // Start with token
//         System.out.println("P0: I have token → Enter CS");
//         Thread.sleep(2000);

//         // Send token to Process1
//         Socket s = new Socket(nextIP, 5001);
//         DataOutputStream out = new DataOutputStream(s.getOutputStream());
//         out.writeUTF("TOKEN");
//         s.close();

//         // Wait for token back
//         Socket back = server.accept();
//         System.out.println("P0: Got token back");

//         server.close();
//     }
// }

import java.io.*;
import java.net.*;

public class Process0 {
    public static void main(String[] args) throws Exception {

        String nextIP = "localhost"; // Change for real machine
        ServerSocket server = new ServerSocket(5000);

        // Start with token
        String token = "TOKEN";

        while (true) {
            System.out.println("P0: I have token → Enter CS");
            Thread.sleep(2000);

            // Send token
            Socket s = new Socket(nextIP, 5001);
            DataOutputStream out = new DataOutputStream(s.getOutputStream());
            out.writeUTF(token);
            s.close();

            // Wait for token back
            Socket back = server.accept();
            DataInputStream in = new DataInputStream(back.getInputStream());
            token = in.readUTF();
            System.out.println("P0: Received token again");
        }
    }
}