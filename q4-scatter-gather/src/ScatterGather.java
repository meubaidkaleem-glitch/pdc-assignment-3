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

