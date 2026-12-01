import mpi.MPI;
import mpi.MPIException;

/**
 * Question 3 - Point-to-point ping-pong between two MPJ Express processes.
 *
 * Process 0 owns an integer counter. It sends the counter to process 1,
 * process 1 adds 1 and sends it back. The exchange repeats until the
 * counter reaches LIMIT (10), then both processes leave the loop and
 * call MPI.Finalize().
 *
 * Run: mpjrun.sh -np 2 PingPong     (Linux)
 *      mpjrun.bat -np 2 PingPong    (Windows)
 */
public class PingPong {

    /** Counter value at which the exchange stops. */
    private static final int LIMIT = 10;

    /** Tag for messages going 0 -> 1 ("ping"). */
    private static final int PING_TAG = 100;

    /** Tag for messages going 1 -> 0 ("pong"). */
    private static final int PONG_TAG = 200;

    private static final int PROC_ZERO = 0;
    private static final int PROC_ONE = 1;

    public static void main(String[] args) throws MPIException {
        // ---- Stage 1: initialise the MPI environment ----
        MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();   // MPI_COMM_RANK
        int size = MPI.COMM_WORLD.Size();   // MPI_COMM_SIZE

        if (size != 2) {
            if (rank == PROC_ZERO) {
                System.out.println("PingPong needs exactly 2 processes, got " + size
                        + ". Run with: mpjrun -np 2 PingPong");
            }
            MPI.Finalize();
            return;
        }

        // ---- Stage 2: exchange data ----
        if (rank == PROC_ZERO) {
            runProcessZero();
        } else {
            runProcessOne();
        }

        // ---- Stage 3: shut down cleanly ----
        System.out.println("Process " + rank + " finished, calling MPI.Finalize()");
        MPI.Finalize();
    }

