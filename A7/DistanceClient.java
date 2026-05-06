import java.rmi.*;
import java.util.Scanner;

public class DistanceClient {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);

            DistanceIntf obj = (DistanceIntf) Naming.lookup("rmi://localhost/distservice");

            System.out.print("Enter miles: ");
            double mile = sc.nextDouble();

            double km = obj.mileToKm(mile);

            System.out.println("Kilometers = " + km);

            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e);
        }
    }
}