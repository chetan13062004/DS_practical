import java.net.*;
import java.io.*;

public class Master {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(6000);
        System.out.println("Waiting for slave...");

        Socket back = ss.accept();

        DataInputStream in = new DataInputStream(back.getInputStream());
        DataOutputStream out = new DataOutputStream(back.getOutputStream());

        long masterTime = System.currentTimeMillis();
        long slaveTime = in.readLong();

        long avg = (masterTime + slaveTime) / 2;

        out.writeLong(avg - slaveTime); // send adjustment to slave

        System.out.println("Master Time: " + masterTime);
        System.out.println("Slave Time: " + slaveTime);
        System.out.println("Average Time: " + avg);
        System.out.println("Updated Master Time: " + (masterTime + (avg - masterTime)));

        back.close();
        ss.close();
    }
}