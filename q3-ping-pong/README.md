# Question 3 - MPI Lifecycle, Communicators and Point-to-Point Ping-Pong

Program: `src/PingPong.java` (2 processes).

## 1. Three-stage lifecycle of an MPI program

1. **Initialise** - `MPI.Init(args)` starts the runtime, connects the processes and creates
   `MPI.COMM_WORLD`. No other MPI call is allowed before it.
2. **Exchange data** - processes find out who they are (rank) and how many there are (size),
   then send and receive messages or join collective operations.
3. **Exit cleanly** - `MPI.Finalize()` waits for outstanding communication to complete and releases
   the runtime's resources. Every process must call it; no MPI calls are allowed afterwards.

