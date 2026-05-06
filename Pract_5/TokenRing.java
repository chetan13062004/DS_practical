import java.util.*;

public class TokenRing {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes you want in the ring: ");
        int n = sc.nextInt();

        // Ring formation
        System.out.print("Ring formed is as below: ");
        for (int i = 0; i < n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        int choice;

        do {
            System.out.print("\nEnter sender: ");
            int sender = sc.nextInt();

            System.out.print("Enter receiver: ");
            int receiver = sc.nextInt();

            System.out.print("Enter data to send: ");
            int data = sc.nextInt();

            int token = sender;

            // Token passing
            System.out.print("\nToken passing: ");
            for (int i = sender; i < n; i++) {
                System.out.print(i + " ");
            }
            for (int i = 0; i < sender; i++) {
                System.out.print(i + " ");
            }
            System.out.println();

            // Sending data
            System.out.println("\nSender " + sender + " sending data: " + data);

            // Forwarding using FOR LOOP (same structure)
            for (int i = sender; i != receiver; i = (i + 1) % n) {
                System.out.println("Data " + data + " forwarded by " + ((i + 1) % n));
            }

            System.out.println("\nReceiver " + receiver + " received data: " + data);

            token = sender;

            System.out.print("\nDo you want to send data again? If YES enter 1, else 0: ");
            choice = sc.nextInt();

        } while (choice == 1);

        sc.close();
    }
}