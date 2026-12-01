# Question 4 - Collective Communication with Scatter and Gather

Program: `src/ScatterGather.java` (4 processes, unit size 4).

## 1. Collective communication

A collective call involves **every** process in the communicator. All ranks call the same method
with matching counts and types; one rank is the **root** that owns the full data (for one-to-many and
many-to-one patterns). There are no tags - the order of calls matches them up - so all ranks must
make the same collective calls in the same order.

## 2. Scatter

The root splits its send buffer into `size` equal, consecutive blocks of `sendcount` elements. Block
`i` goes to rank `i` (the root keeps block 0 for itself). Every rank, root included, receives its
block into `recvbuf`.

```
root sendbuf: [ 1  2  3  4 | 5  6  7  8 | 9 10 11 12 | 13 14 15 16 ]
                 rank 0       rank 1       rank 2        rank 3
```

## 3. Gather

Gather is the inverse. Every rank sends `sendcount` elements; the root places the block from rank `i`
at position `recvoffset + i * recvcount` of its receive buffer, so the blocks come back in rank order
into one array. Only the root's receive buffer is filled.

## 4. The nine parameters

`Scatter(sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, root)`
`Gather (sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, root)`

| # | Parameter | Meaning in Scatter | Meaning in Gather |
|---|---|---|---|
| 1 | `sendbuf` | Full array at the root | Each rank's local array |
| 2 | `sendoffset` | Index in `sendbuf` where the first block starts | Index where this rank's data starts |
| 3 | `sendcount` | Elements sent **to each** rank | Elements each rank sends |
| 4 | `sendtype` | Element type, e.g. `MPI.INT` | Element type |
| 5 | `recvbuf` | Each rank's receive array | Full result array at the root |
| 6 | `recvoffset` | Where to store the block | Where block 0 goes at the root |
| 7 | `recvcount` | Elements each rank receives | Elements received **from each** rank |
| 8 | `recvtype` | Element type on receive | Element type on receive |
| 9 | `root` | Rank that sends the data | Rank that collects the data |

Send-side arguments of Scatter matter only at the root; receive-side arguments of Gather matter only
at the root.

## 5. Program specification

1. Start MPI, read rank and size; stop with a message unless `size == 4`.
2. `UNIT_SIZE = 4`, so the full array has `4 * 4 = 16` elements.
3. Process 0 fills `sendbuf` with `1 .. 16`.
4. `Scatter` gives each process 4 values in `recvbuf`.
5. Each process doubles its 4 values in place.
6. `Gather` collects the four doubled blocks into a **new** array `gatherbuf` at process 0.
7. Process 0 prints the final array; everyone calls `MPI.Finalize()`.

## 6. Run and expected output

```
scripts\run.bat          (Windows)
./scripts/run.sh         (Linux)
```

```
Root original array : [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16]
Process 0 received : [1, 2, 3, 4]
Process 0 doubled  : [2, 4, 6, 8]
Process 1 received : [5, 6, 7, 8]
...
Root gathered array : [2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32]
```

The per-process lines can appear in any order because the ranks print at the same time.
