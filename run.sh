#!/bin/bash

# Compile all Java files
echo "Compiling Java files..."
javac interfaces/*.java ducks/*.java DuckProgram.java

echo ""
echo "Compilation complete! Running program..."
echo ""

# Run the program
java DuckProgram
