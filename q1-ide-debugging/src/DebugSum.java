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

