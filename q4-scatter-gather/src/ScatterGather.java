import java.util.Arrays;

import mpi.MPI;
import mpi.MPIException;

/**
 * Question 4 - Scatter / Gather with MPJ Express.
 *
 * Process 0 fills an array of 16 integers and scatters 4 values to every
 * process (itself included). Each process doubles its 4 values locally and
 * the results are gathered back into a new array at process 0.
 *
 * Run: mpjrun.sh -np 4 ScatterGather     (Linux)
 *      mpjrun.bat -np 4 ScatterGather    (Windows)
 */
public class ScatterGather {

    /** Rank that owns the full dataset. */
    private static final int ROOT = 0;

    /** Number of elements every process receives. */
    private static final int UNIT_SIZE = 4;

    /** The program is written for exactly four processes. */
    private static final int EXPECTED_PROCS = 4;

    public static void main(String[] args) throws MPIException {
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();

        if (size != EXPECTED_PROCS) {
            if (rank == ROOT) {
                System.out.println("ScatterGather needs " + EXPECTED_PROCS
                        + " processes, got " + size + ". Run with: mpjrun -np 4 ScatterGather");
            }
            MPI.Finalize();
            return;
        }

        int total = UNIT_SIZE * size;          // 16 elements
        int[] sendbuf = new int[total];        // full dataset (meaningful at root only)
        int[] recvbuf = new int[UNIT_SIZE];    // this process's 4-element slice
        int[] gatherbuf = new int[total];      // doubled results (filled at root only)

        if (rank == ROOT) {
            for (int i = 0; i < total; i++) {
                sendbuf[i] = i + 1;
            }
            System.out.println("Root original array : " + Arrays.toString(sendbuf));
        }

        // Scatter(sendbuf, sendoffset, sendcount, sendtype,
        //         recvbuf, recvoffset, recvcount, recvtype, root)
        MPI.COMM_WORLD.Scatter(sendbuf, 0, UNIT_SIZE, MPI.INT,
                recvbuf, 0, UNIT_SIZE, MPI.INT, ROOT);

        System.out.println("Process " + rank + " received : " + Arrays.toString(recvbuf));

        for (int i = 0; i < UNIT_SIZE; i++) {
            recvbuf[i] = recvbuf[i] * 2;
        }
        System.out.println("Process " + rank + " doubled  : " + Arrays.toString(recvbuf));

        // Gather(sendbuf, sendoffset, sendcount, sendtype,
        //        recvbuf, recvoffset, recvcount, recvtype, root)
        MPI.COMM_WORLD.Gather(recvbuf, 0, UNIT_SIZE, MPI.INT,
                gatherbuf, 0, UNIT_SIZE, MPI.INT, ROOT);

        if (rank == ROOT) {
            System.out.println("Root gathered array : " + Arrays.toString(gatherbuf));
        }

        MPI.Finalize();
    }
}
