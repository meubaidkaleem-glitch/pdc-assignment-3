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

