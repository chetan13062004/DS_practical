import mpi.*;
import java.util.Random;

public class Pract {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = 8; // must be divisible by size
        int chunkSize = n / size;

        int[] send = null;
        int[] recv = new int[chunkSize];

        // Root process generates random array
        if (rank == 0) {
            send = new int[n];
            Random r = new Random();

            System.out.println("Array:");
            for (int i = 0; i < n; i++) {
                send[i] = r.nextInt(10) + 1;
                System.out.print(send[i] + " ");
            }
            System.out.println();
        } else {
            send = new int[n]; // dummy
        }

        // Scatter
        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT,
                recv, 0, chunkSize, MPI.INT, 0);

        // Local sum
        int localSum = 0;
        for (int i = 0; i < recv.length; i++) {
            localSum += recv[i];
        }

        System.out.println("Process " + rank + " Local Sum: " + localSum);

        // Reduce (sum all local sums)
        int[] globalSum = new int[1];

        MPI.COMM_WORLD.Reduce(new int[] { localSum }, 0,
                globalSum, 0,
                1, MPI.INT, MPI.SUM, 0);

        // Final average at root
        if (rank == 0) {
            double avg = (double) globalSum[0] / n;
            System.out.println("Final Average: " + avg);
        }

        MPI.Finalize();
    }
}