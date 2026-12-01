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

