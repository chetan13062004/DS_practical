import java.util.Scanner;

public class BullyAlgorithmSimple {

    int n;
    boolean[] alive;
    int messageCount = 0;

    public static void main(String[] args) {
        BullyAlgorithmSimple obj = new BullyAlgorithmSimple();
        obj.startElection();
    }

    void startElection() {

        Scanner sc = new Scanner(System.in);

        // Input number of processes
        System.out.print("Enter number of processes: ");
        n = sc.nextInt();

        alive = new boolean[n];

        // Initially all alive
        for (int i = 0; i < n; i++) {
            alive[i] = true;
        }

        // Input failed process
        System.out.print("Enter failed process ID: ");
        int failed = sc.nextInt();
        alive[failed] = false;

        // Input initiator
        System.out.print("Enter initiator process ID: ");
        int initiator = sc.nextInt();

        System.out.println("\nProcess P" + initiator + " starts election\n");

        elect(initiator);

        System.out.println("\nTotal messages exchanged: " + messageCount);

        System.out.println("Time Complexity: O(n^2)");

        sc.close();
    }

    void elect(int id) {

        boolean higherAlive = false;

        for (int i = id + 1; i < n; i++) {

            System.out.println("Election message: P" + id + " -> P" + i);
            messageCount++;

            if (alive[i]) {

                System.out.println("OK message: P" + i + " -> P" + id);
                messageCount++;

                higherAlive = true;

                elect(i);
                return;
            }
        }

        if (!higherAlive) {

            System.out.println("\n*** Process P" + id + " becomes LEADER ***\n");

            for (int i = 0; i < n; i++) {
                if (i != id && alive[i]) {
                    System.out.println("Coordinator message: P" + id + " -> P" + i);
                    messageCount++;
                }
            }
        }
    }
}