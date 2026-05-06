import java.net.*;
import java.io.*;

public class Slave {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 6000);

        DataInputStream in = new DataInputStream(s.getInputStream());
        DataOutputStream out = new DataOutputStream(s.getOutputStream());

        long myTime = System.currentTimeMillis() + 2000; // skew
        out.writeLong(myTime);

        long adjust = in.readLong();

        System.out.println("Slave Time: " + myTime);
        System.out.println("Adjustment: " + adjust);
        System.out.println("Updated Time: " + (myTime + adjust));

        s.close();
    }
}