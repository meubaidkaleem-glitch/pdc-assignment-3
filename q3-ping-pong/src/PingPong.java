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

    /**
     * Process 0 starts the counter at 0, sends it, then waits for the
     * incremented value. It stops once the returned value reaches LIMIT.
     */
    private static void runProcessZero() throws MPIException {
        int[] counter = {0};
        int round = 0;

        while (counter[0] < LIMIT) {
            round++;
            System.out.println("[Round " + round + "] Process 0 sends counter = "
                    + counter[0] + " to Process 1");
            MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, PROC_ONE, PING_TAG);

            MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, PROC_ONE, PONG_TAG);
            System.out.println("[Round " + round + "] Process 0 received counter = "
                    + counter[0] + " from Process 1");
        }

        System.out.println("Process 0: counter reached " + counter[0]
                + " after " + round + " round trips, stopping.");
    }

    /**
     * Process 1 keeps a local copy of the counter. Each pass it receives the
     * value, adds 1 and returns it. When the value it sends back reaches
     * LIMIT it knows process 0 will stop too, so it leaves the loop.
     */
    private static void runProcessOne() throws MPIException {
        int[] counter = {0};

        while (counter[0] < LIMIT) {
            MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, PROC_ZERO, PING_TAG);
            System.out.println("    Process 1 received counter = " + counter[0]);

            counter[0] = counter[0] + 1;
            System.out.println("    Process 1 incremented counter to " + counter[0]
                    + ", sending back");
            MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, PROC_ZERO, PONG_TAG);
        }
    }
}
