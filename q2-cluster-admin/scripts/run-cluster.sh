#!/usr/bin/env bash
# Compile RuntimeInfo and run it on the cluster with niodev.
set -e
: "${MPJ_HOME:?MPJ_HOME is not set}"
cd "$(dirname "$0")/.."
mkdir -p bin
javac -cp "$MPJ_HOME/lib/mpj.jar" -d bin src/RuntimeInfo.java
