import java.util.Arrays;

import mpi.MPI;
import mpi.MPIException;

/**
 * Question 2 - shows what each process sees at runtime:
 * the application arguments returned by MPI.Init(), the host it runs on,
 * and the heap limit set with -Xmx through mpjrun's -jvmargs option.
 *
 * Example:
 *   mpjrun.sh -np 4 -dev niodev -machinesfile machines \
 *             -jvmargs -Xmx512m RuntimeInfo alpha beta
 */
public class RuntimeInfo {

