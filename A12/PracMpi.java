import mpi.*;

public class PracMpi {
    public static void main(String args[]) throws Exception {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = 8; // must be divisible by size
        int chunkSize = n / size;

        int[] send = null;
        int[] recv = new int[chunkSize];

        // Root initializes array
        if (rank == 0) {
            send = new int[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        } else {
            send = new int[n]; // dummy array
        }

        // SCATTER: distribute data to all processes
        MPI.COMM_WORLD.Scatter(send, 0, chunkSize, MPI.INT,
                recv, 0, chunkSize, MPI.INT, 0);

        // Each process computes local sum
        int localSum = 0;
        for (int i = 0; i < recv.length; i++) {
            localSum += recv[i];
        }

        // Print intermediate sums
        System.out.println("Process " + rank + " Local Sum: " + localSum);

        // REDUCE: collect all local sums into global sum at root
        int[] globalSum = new int[1];

        MPI.COMM_WORLD.Reduce(new int[] { localSum }, 0,
                globalSum, 0,
                1, MPI.INT, MPI.SUM, 0);

        // Root prints final sum
        if (rank == 0) {
            System.out.println("Final Global Sum: " + globalSum[0]);
        }

        MPI.Finalize();
    }
}