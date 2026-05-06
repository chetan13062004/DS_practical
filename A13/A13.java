import mpi.*;

public class A13 {

    public static void main(String[] args) throws Exception {

        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        int n = 8;
        int chunksize = n / size;

        int[] send = null;
        int[] recv = new int[chunksize];

        if (rank == 0) {
            send = new int[] { 1, 2, 3, 4, 5, 6, 7, 8 };
        } else {
            send = new int[n];
        }

        MPI.COMM_WORLD.Scatter(send, 0, chunksize, MPI.INT, recv, 0, chunksize, MPI.INT, 0);

        int localprod = 1;
z
        for (int i = 0; i < recv.length; i++) {
            localprod *= recv[i];
        }

        System.out.println("Process " + rank + " prod " + localprod);

        int[] global = new int[1];

        MPI.COMM_WORLD.Reduce(new int[] { localprod }, 0, global, 0, 1, MPI.INT, MPI.PROD, 0);

        MPI.Finalize();

    }

}