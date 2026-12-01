# Question 3 - MPI Lifecycle, Communicators and Point-to-Point Ping-Pong

Program: `src/PingPong.java` (2 processes).

## 1. Three-stage lifecycle of an MPI program

1. **Initialise** - `MPI.Init(args)` starts the runtime, connects the processes and creates
   `MPI.COMM_WORLD`. No other MPI call is allowed before it.
2. **Exchange data** - processes find out who they are (rank) and how many there are (size),
   then send and receive messages or join collective operations.
3. **Exit cleanly** - `MPI.Finalize()` waits for outstanding communication to complete and releases
   the runtime's resources. Every process must call it; no MPI calls are allowed afterwards.

## 2. The six core routines

| MPI routine | MPJ Express call | Role |
|---|---|---|
| `MPI_INIT` | `MPI.Init(args)` | Starts MPI; returns the application's own arguments |
| `MPI_COMM_SIZE` | `MPI.COMM_WORLD.Size()` | Number of processes in the communicator |
| `MPI_COMM_RANK` | `MPI.COMM_WORLD.Rank()` | This process's id, `0 .. size-1` |
| `MPI_SEND` | `MPI.COMM_WORLD.Send(buf, offset, count, type, dest, tag)` | Sends `count` items from `buf` to rank `dest` with a tag |
| `MPI_RECV` | `MPI.COMM_WORLD.Recv(buf, offset, count, type, source, tag)` | Blocks until a matching message arrives, stores it in `buf`, returns a `Status` |
| `MPI_FINALIZE` | `MPI.Finalize()` | Shuts MPI down |

Any MPI program can be written with only these six; everything else is for convenience or speed.

## 3. Point-to-point vs collective

- **Point-to-point**: exactly two processes - one sender, one receiver - matched by
  communicator, source/destination rank and tag (`Send`/`Recv`, `Isend`/`Irecv`, `Sendrecv`).
  The programmer decides the pattern.
- **Collective**: *every* process in a communicator calls the same routine (`Bcast`, `Scatter`,
  `Gather`, `Reduce`, `Barrier`, ...). There are no tags; the library chooses an efficient pattern
  (for example tree-based). If one rank skips the call, the others wait forever.

## 4. Predefined communicators

- **`MPI.COMM_WORLD`** - all processes started by `mpjrun`; ranks `0 .. np-1`. Used by default.
- **`MPI.COMM_SELF`** - a communicator holding only the calling process (size 1, rank 0). Handy for
  calling library routines that need a communicator on purely local data.
- **`MPI.COMM_NULL`** - an "invalid / no communicator" value. Returned for example by `Split` or
  `Create` for processes that are not members of the new group; it must not be used for communication.

## 5. Ping-pong design

```
Process 0                           Process 1
counter = 0
Send(counter)  --- tag 100 --->     Recv(counter)
                                    counter = counter + 1
Recv(counter)  <--- tag 200 ---     Send(counter)
... repeat while counter < 10 ...
Finalize()                          Finalize()
```

- Process 0 owns the counter and starts at 0.
- Process 1 adds 1 each time and sends the value back.
- Both loops use the same condition `counter < 10`. When process 1 sends back `10` its loop
  ends; when process 0 receives `10` its loop ends too, so neither side is left waiting and both
  reach `MPI.Finalize()` (10 round trips).
- Different tags for the two directions make the messages easy to tell apart in the debugger.
- The program checks that it runs with exactly 2 processes and exits cleanly otherwise.

## 6. Run and expected output

```
scripts\run.bat          (Windows)
./scripts/run.sh         (Linux)
```

```
[Round 1] Process 0 sends counter = 0 to Process 1
    Process 1 received counter = 0
    Process 1 incremented counter to 1, sending back
[Round 1] Process 0 received counter = 1 from Process 1
...
[Round 10] Process 0 received counter = 10 from Process 1
Process 0: counter reached 10 after 10 round trips, stopping.
```
