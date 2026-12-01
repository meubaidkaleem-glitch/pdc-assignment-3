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

