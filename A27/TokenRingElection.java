import java.util.*;

public class TokenRingElection {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int[] process = new int[n];

        // Input process IDs
        System.out.println("Enter process IDs:");
        for (int i = 0; i < n; i++) {
            process[i] = sc.nextInt();
        }

        System.out.print("Enter initiator process index (0 to " + (n - 1) + "): ");
        int initiator = sc.nextInt();

        List<Integer> token = new ArrayList<>();

        System.out.println("\n--- Token Passing Messages ---");

        int i = initiator;

        do {
            System.out.println("Process " + process[i] + " sends token");
            token.add(process[i]);  // add ID to token

            i = (i + 1) % n; // move to next process in ring

        } while (i != initiator);

        // Print collected IDs
        System.out.println("\nToken contains IDs: " + token);

        // Find leader (max ID)
        int leader = Collections.max(token);

        System.out.println("\nLeader elected is Process " + leader);
    }
}