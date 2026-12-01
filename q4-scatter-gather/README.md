# Question 4 - Collective Communication with Scatter and Gather

Program: `src/ScatterGather.java` (4 processes, unit size 4).

## 1. Collective communication

A collective call involves **every** process in the communicator. All ranks call the same method
with matching counts and types; one rank is the **root** that owns the full data (for one-to-many and
many-to-one patterns). There are no tags - the order of calls matches them up - so all ranks must
make the same collective calls in the same order.

