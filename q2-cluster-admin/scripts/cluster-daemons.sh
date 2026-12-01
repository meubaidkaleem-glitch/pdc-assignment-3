#!/usr/bin/env bash
# Manage MPJ Express daemons on every host in conf/machines.
# Usage: ./scripts/cluster-daemons.sh boot|status|clean|halt
set -e
: "${MPJ_HOME:?MPJ_HOME is not set}"
MACHINES="$(dirname "$0")/../conf/machines"
case "$1" in
  boot)   "$MPJ_HOME/bin/mpjboot"   "$MACHINES" ;;
  status) "$MPJ_HOME/bin/mpjstatus" "$MACHINES" ;;
  clean)  "$MPJ_HOME/bin/mpjclean"  "$MACHINES" ;;
  halt)   "$MPJ_HOME/bin/mpjhalt"   "$MACHINES" ;;
  *) echo "usage: $0 boot|status|clean|halt"; exit 1 ;;
esac
