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

    public static void main(String[] args) throws MPIException {
        // MPJ Express passes its own arguments in args. MPI.Init() strips
        // them and returns only the arguments meant for the application.
        String[] appArgs = MPI.Init(args);

        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        String host = MPI.Get_processor_name();

        Runtime rt = Runtime.getRuntime();
        long maxMb = rt.maxMemory() / (1024 * 1024);
        long totalMb = rt.totalMemory() / (1024 * 1024);

        System.out.println("Rank " + rank + "/" + size
                + " host=" + host
                + " appArgs=" + Arrays.toString(appArgs)
                + " maxHeap=" + maxMb + "MB"
                + " currentHeap=" + totalMb + "MB");

        MPI.COMM_WORLD.Barrier();
        MPI.Finalize();
    }
}
