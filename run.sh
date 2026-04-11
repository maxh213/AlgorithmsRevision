#!/bin/bash
set -e
cd "$(dirname "$0")/src"
echo "Compiling..."
javac *.java
echo "Launching Sorting Algorithm Visualizer..."
java Main
