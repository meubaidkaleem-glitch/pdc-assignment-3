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

