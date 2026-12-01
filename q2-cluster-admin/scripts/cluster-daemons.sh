#!/usr/bin/env bash
# Manage MPJ Express daemons on every host in conf/machines.
# Usage: ./scripts/cluster-daemons.sh boot|status|clean|halt
set -e
: "${MPJ_HOME:?MPJ_HOME is not set}"
MACHINES="$(dirname "$0")/../conf/machines"
