#!/bin/sh
set -e
cd "$(dirname "$0")"
rm -rf bin && mkdir -p bin
FILES=$(find src -name '*.java')
if command -v javac >/dev/null 2>&1; then
  javac -d bin $FILES
else
  java -m jdk.compiler/com.sun.tools.javac.Main -d bin $FILES
fi
echo "Compilado em ./bin"
