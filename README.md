# PDC Lab - Assignment 3 (MPJ Express)

Parallel and Distributed Computing Lab (CS-426L), Fall 2026 - Assignment 3.
Java message-passing programs and notes using **MPJ Express**.

## Repository layout

| Folder | Question | Contents |
|---|---|---|
| `q1-ide-debugging/` | Q1 | Eclipse + MPJ Express debugger setup, `DebugSum.java` practice program |
| `q2-cluster-admin/` | Q2 | Device comparison, `nativempjdev.dll` build, machines file, daemon scripts, `RuntimeInfo.java` |
| `q3-ping-pong/` | Q3 | MPI lifecycle and communicators, `PingPong.java` |
| `q4-scatter-gather/` | Q4 | Scatter/Gather theory, `ScatterGather.java` |

## Prerequisites

- JDK 8 or newer (`JAVA_HOME` set)
- MPJ Express, with `MPJ_HOME` set and `%MPJ_HOME%\bin` (or `$MPJ_HOME/bin`) on `PATH`
- Eclipse with the MPJ Express Debugger plugin (Q1 only)

## Branches

Each program was developed on its own branch and then merged into `main`:

| Branch | Work |
|---|---|
| `q1-ide-debugging` | Question 1 |
| `q2-cluster-admin` | Question 2 |
| `q3-ping-pong` | Question 3 |
| `q4-scatter-gather` | Question 4 |

## Quick start

```
cd q3-ping-pong      && scripts\run.bat            # PingPong, 2 processes
cd q4-scatter-gather && scripts\run.bat            # ScatterGather, 4 processes
cd q1-ide-debugging  && scripts\run-multicore.bat  # DebugSum, 4 processes
cd q2-cluster-admin  && scripts\run-local.bat      # RuntimeInfo, 4 processes, -Xmx512m
```

On Linux use the matching `.sh` scripts.

## Student

- Name: ______________________
- Registration No.: ______________________
- Section: ______________________
