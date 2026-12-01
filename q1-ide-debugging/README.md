# Question 1 - Eclipse IDE Setup, MPJ Express Debugger and Multicore/Remote Debugging

This folder holds the notes and the practice program (`src/DebugSum.java`) for setting up
and debugging an MPJ Express application inside Eclipse.

## 1. System prerequisites

| Item | Requirement |
|------|-------------|
| Java | JDK 8 or newer installed, `JAVA_HOME` pointing to the JDK (not a JRE) |
| MPJ Express | Unzipped to a path without spaces, e.g. `C:\mpj` |
| `MPJ_HOME` | System environment variable set to the MPJ Express folder |
| `PATH` | Includes `%MPJ_HOME%\bin` so `mpjrun.bat` / `mpjdaemon.bat` work from any terminal |
| Eclipse | Eclipse IDE for Java Developers |
| Debugger package | The MPJ Express Debugger plugin archive |
| Rights | Administrator account (Eclipse must write into its own install folder on first plugin load) |

Quick check in a new terminal:

```
java -version
echo %MPJ_HOME%
mpjrun.bat -np 2 -dev multicore  (should print the usage / start without "not recognised")
```

## 2. Installing the MPJ Express Debugger plugin

1. **Unpack** the MPJ Express Debugger archive (right-click > Extract All). Inside it there is the
   debugger plugin `.jar` file.
2. **Close Eclipse** if it is running.
3. **Copy the JAR** into the `plugins` folder of the Eclipse installation, e.g.
   `C:\eclipse\plugins\`. (Copy the JAR itself, not the folder it came in.)
4. **Launch Eclipse as Administrator**: right-click `eclipse.exe` > *Run as administrator*.
   Eclipse scans `plugins` on start-up and registers the new launcher; without admin rights it
   may be unable to write the plugin cache under Program Files.
5. **Verify**: *Run > Run Configurations...* — the left-hand list must now contain
   **MPJ Express Application**. If it is missing, restart Eclipse with `eclipse.exe -clean` (as
   Administrator) so the plugin cache is rebuilt.

## 3. Creating the project and linking `mpj.jar`

1. *File > New > Java Project*, name it e.g. `PDC_A3`, click *Finish*.
2. Copy `src/DebugSum.java` (and the Q3/Q4 programs) into the project's `src` folder.
3. Right-click the project > *Build Path > Configure Build Path... > Libraries* tab.
4. Click *Add External JARs...* and choose `%MPJ_HOME%\lib\mpj.jar`.
5. *Apply and Close*. The red error markers on `import mpi.*` disappear.

## 4. Multicore run configuration

1. *Run > Run Configurations...*, double-click **MPJ Express Application** to make a new one.
2. **Main** tab: Project = `PDC_A3`, Main class = `DebugSum`.
3. **MPJ** tab (the plugin's settings page):
   - **MPJ_HOME / environment path**: browse to the MPJ Express folder, e.g. `C:\mpj`.
   - **Number of processes**: `4`.
   - **Device**: `multicore` (all ranks run as threads inside one JVM).
4. *Apply* then *Run*. The Console shows one "Process r of 4 started" line per rank and the
   total `5050`.

## 5. Local debugging workflow

1. Open the same configuration, go to the **MPJ Parameters** tab and add the debug port
   parameter with **value = `8000`**. The launcher starts the JVM with a JDWP agent listening
   on that port and Eclipse attaches to it automatically.
2. Set breakpoints in `DebugSum.java` by double-clicking the left margin on the lines
   marked `// BREAKPOINT`.
3. Start with *Debug* (the bug icon) instead of *Run*. Accept the prompt to switch to the
   **Debug Perspective**.
4. In the **Debug** view each MPJ rank appears as its own thread (multicore device). Select a
   thread to see that rank's stack, and its `rank`, `start`, `end`, `local` values in the
   **Variables** view.
5. Stepping controls:
   - **Step Into (F5)** on `partialSum(start, end)` enters the helper method.
   - **Step Over (F6)** runs the loop body one line at a time without entering calls.
   - **Step Return (F7)** finishes `partialSum` and returns to `main`.
   - **Resume (F8)** runs to the next breakpoint, e.g. the worker `Send` or the root `Recv`.
6. Because ranks block on `Send`/`Recv`, resume the workers before expecting the root's
   receive loop to move on.

## 6. Remote debugging: multicore vs cluster

| | Multicore mode | Cluster (distributed) mode |
|---|---|---|
| Where ranks run | Threads in one JVM on this machine | Separate JVMs on several machines (`niodev`/`hybdev`) |
| How the debugger connects | One JDWP **socket on the host**, e.g. `localhost:8000`; Eclipse attaches once and sees every rank as a thread | Each remote JVM opens its own debug port; the hosts/ports are listed in a **configuration file** (machines file) the plugin reads, and Eclipse attaches to each `host:port` |
| Setup | Only the MPJ Parameters port | Daemons running on every node (`mpjboot machines`), same `MPJ_HOME` and class files on each node, firewall open for the debug and MPJ ports |
| Manual attach | *Debug Configurations > Remote Java Application*, host `localhost`, port `8000` | Same dialog once per node, host = node name/IP, port as given in the configuration file |

Sample configuration file: `conf/machines`.

## 7. Fixing working-directory (state partition) errors in cluster runs

In cluster mode each daemon starts the JVM on its own node with a working directory taken from the
launching machine. If that path does not exist on a node (different drive letter, user folder or
project path), the ranks split into a group that starts and a group that fails, and the job hangs or
stops with a working-directory / class-not-found error.

Fixes:

1. Put the compiled classes in **the same absolute path on every node**, or on a shared/network
   folder mounted identically.
2. Pass that path explicitly: `mpjrun.bat -np 4 -dev niodev -machinesfile machines -wdir C:\pdc\bin DebugSum`.
3. Keep `MPJ_HOME` identical on all nodes and restart the daemons after any change
   (`mpjhalt machines` then `mpjboot machines`).
4. Run `mpjclean machines` to kill leftover JVMs from the failed run before trying again.
5. Check every host in `machines` resolves and responds (`ping`) and that the firewall allows the
   daemon port (10000 by default) and the MPJ ports.

## 8. Running from the command line

```
cd q1-ide-debugging
scripts\run-multicore.bat      (Windows)
./scripts/run-multicore.sh     (Linux/macOS)
```
