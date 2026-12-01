# Question 2 - Cluster Execution, Device Drivers, Native Compilation and Daemon Administration

Files in this folder:

- `src/RuntimeInfo.java` - prints rank, host, application arguments and heap limit per process
- `conf/machines` - sample cluster machines file
- `scripts/` - daemon administration and cluster run scripts
- `native/BUILD-NATIVE.md` - Visual Studio steps for `nativempjdev.dll`

## 1. Communication devices compared

| | `niodev` | `hybdev` | `native` |
|---|---|---|---|
| Built on | Java New I/O (`java.nio`) socket channels | `smpdev` (shared memory threads) **+** `niodev` | JNI wrapper over a native MPI library (MS-MPI, MPICH, Open MPI) |
| Pure Java? | Yes | Yes | No - needs `nativempjdev` library and an installed MPI |
| Inside one node | TCP over loopback between JVMs | Threads in one JVM per node exchange data through shared memory | Whatever the native MPI uses (shared memory) |
| Between nodes | TCP sockets, non-blocking selectors, eager protocol for small messages and rendezvous for large ones | `niodev` between the per-node JVMs | Native MPI transport (TCP, InfiniBand, ...) |
| Processes | One JVM per rank, started by the daemons | One JVM per node, ranks are threads inside it | One JVM per rank, started by the native `mpiexec` |
| Launch | `mpjrun -dev niodev -machinesfile machines` | `mpjrun -dev hybdev -machinesfile machines` | `mpjrun -dev native` (no MPJ daemons needed) |
| Best for | Portable clusters of single-core or mixed machines | Clusters of multicore nodes | Getting native MPI speed / fast interconnects from Java |

## 2. The machines configuration file

A plain text file (usually called `machines`) placed in the folder you launch from or passed
with `-machinesfile`:

- one host name or IP address per line;
- the order of lines decides which ranks go where (rank 0 on the first host, ...); with more ranks
  than lines the list is reused round-robin;
- every host must be reachable and run the MPJ daemon (except for `-dev native` and `multicore`).

See `conf/machines` for an example.

## 3. Managing the daemons

The MPJ daemon on each node listens on port 10000 by default and starts JVMs for `mpjrun`.

| Task | Linux (`$MPJ_HOME/bin`) | Windows |
|------|-----------|---------|
| Boot daemons on all nodes | `mpjboot machines` | `mpjdaemon.bat -boot` on each node (or install it as a service with `installmpjd-windows.bat`) |
| Check status | `mpjstatus machines` | `mpjdaemon.bat -status` |
| Kill left-over MPJ processes | `mpjclean machines` | `mpjdaemon.bat -clean` |
| Halt daemons | `mpjhalt machines` | `mpjdaemon.bat -halt` |

`scripts/cluster-daemons.sh` wraps these commands. The Linux scripts log in to the nodes over SSH, so
password-less SSH from the head node is needed.

## 4. JVM memory parameters and application arguments

Heap and other JVM options are passed with `-jvmargs`:

```
mpjrun.sh -np 4 -dev niodev -machinesfile machines -jvmargs "-Xms256m -Xmx1024m" RuntimeInfo alpha beta
```

Every rank's JVM starts with these options; `RuntimeInfo` prints `Runtime.maxMemory()` to prove it.

Arguments after the class name go to the program. MPJ Express adds its own arguments too, so
the program must use the array **returned by `MPI.Init(args)`**, which contains only the application
arguments (`alpha`, `beta` above).

## 5. Logging

MPJ Express uses log4j. Logging is switched on in `$MPJ_HOME/conf/mpjexpress.conf`, which has
separate log-level entries for:

- the **runtime / launch scripts** (`mpjrun`),
- the **daemon** (`mpjdaemon`),
- the **core libraries** (the communication device layers).

Set the level (e.g. `DEBUG` or `INFO` instead of `OFF`) for the part you want to trace; use the exact
key names from the file in your installation. Log files are written to `$MPJ_HOME/logs`. Restart the
daemons (`mpjhalt` then `mpjboot`) so they pick up the new level.

## 6. Running

```
./scripts/cluster-daemons.sh boot         # start daemons on every host in conf/machines
./scripts/run-cluster.sh                  # compile and run RuntimeInfo on niodev with -Xmx512m
./scripts/cluster-daemons.sh halt         # stop daemons
```
