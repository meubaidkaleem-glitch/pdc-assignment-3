#!/usr/bin/env bash
# Compile and run PingPong with 2 processes on the multicore device.
set -e
: "${MPJ_HOME:?MPJ_HOME is not set}"
cd "$(dirname "$0")/.."
mkdir -p bin
javac -cp "$MPJ_HOME/lib/mpj.jar" -d bin src/PingPong.java
cd bin
"$MPJ_HOME/bin/mpjrun.sh" -np 2 -dev multicore PingPong
