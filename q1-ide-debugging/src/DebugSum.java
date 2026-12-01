import mpi.MPI;
import mpi.MPIException;

/**
 * Question 1 - a small program made for practising the MPJ Express
 * debugger in Eclipse.
 *
 * Every process adds up its own slice of 1..N. Workers send their partial
 * sum to process 0, which prints the total. Good breakpoint spots are
 * marked with "BREAKPOINT" comments: the call to partialSum() is the place
 * to try Step Into, the loop inside it for Step Over, and Step Return to
 * come back to main().
 *
 * Run in Eclipse: Run Configurations > MPJ Express Application,
 *                 Processes = 4, Device = multicore.
 */
public class DebugSum {

    /** Sum the numbers 1..N. */
    private static final int N = 100;

    private static final int SUM_TAG = 7;
    private static final int ROOT = 0;

    public static void main(String[] args) throws MPIException {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        String host = MPI.Get_processor_name();

        System.out.println("Process " + rank + " of " + size + " started on " + host);

        int chunk = N / size;
        int start = rank * chunk + 1;
        int end = (rank == size - 1) ? N : start + chunk - 1;

        // BREAKPOINT: use Step Into here to enter partialSum()
        long[] local = {partialSum(start, end)};
        System.out.println("Process " + rank + " summed " + start + ".." + end
                + " = " + local[0]);

        if (rank != ROOT) {
            // BREAKPOINT: watch each worker thread reach its Send
            MPI.COMM_WORLD.Send(local, 0, 1, MPI.LONG, ROOT, SUM_TAG);
        } else {
            long total = local[0];
            long[] incoming = new long[1];
            for (int src = 1; src < size; src++) {
                MPI.COMM_WORLD.Recv(incoming, 0, 1, MPI.LONG, src, SUM_TAG);
                total += incoming[0];
            }
            // BREAKPOINT: inspect "total" in the Variables view
            System.out.println("Total of 1.." + N + " = " + total
                    + " (expected " + ((long) N * (N + 1) / 2) + ")");
        }

        MPI.Finalize();
    }

    /** Adds the integers from..to. Step Over walks this loop line by line. */
    private static long partialSum(int from, int to) {
        long sum = 0;
        for (int i = from; i <= to; i++) {
            sum += i;            // BREAKPOINT: Step Over, then Step Return
        }
        return sum;
    }
}
