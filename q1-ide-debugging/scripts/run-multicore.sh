#!/usr/bin/env bash
# Compile and run DebugSum on the multicore device (4 processes).
set -e
: "${MPJ_HOME:?MPJ_HOME is not set}"
mkdir -p bin
javac -cp "$MPJ_HOME/lib/mpj.jar" -d bin src/DebugSum.java
cd bin
"$MPJ_HOME/bin/mpjrun.sh" -np 4 -dev multicore DebugSum
