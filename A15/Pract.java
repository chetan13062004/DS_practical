import mpi.*;

public class Pract {

    public static void main(String[] args) {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        double[] send = new double[size]; // array size = number of processes
        double[] recv = new double[1];    // each process gets 1 element

        // Root initializes array
        if (rank == 0) {
            System.out.println("Original Array:");

            for (int i = 0; i < size; i++) {
                send[i] = i + 1; // example: 1,2,3,4...
                System.out.print(send[i] + " ");
            }
            System.out.println();
        }

        // Scatter (1 element per process)
        MPI.COMM_WORLD.Scatter(send, 0, 1, MPI.DOUBLE,
                               recv, 0, 1, MPI.DOUBLE, 0);

        // Each process computes reciprocal
        double value = recv[0];
        double reciprocal = 1.0 / value;

        System.out.println("Process " + rank +
                " received: " + value +
                " Reciprocal: " + reciprocal);

        // Gather results at root
        double[] result = new double[size];

        MPI.COMM_WORLD.Gather(new double[]{reciprocal}, 0, 1, MPI.DOUBLE,
                              result, 0, 1, MPI.DOUBLE, 0);

        // Root prints final array
        if (rank == 0) {
            System.out.println("Reciprocal Array:");

            for (int i = 0; i < size; i++) {
                System.out.print(result[i] + " ");
            }
            System.out.println();
        }

        MPI.Finalize();
    }
}