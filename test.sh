#!/bin/sh
set -e
cd "$(dirname "$0")"
./build.sh >/dev/null
mkdir -p bin-test
if command -v javac >/dev/null 2>&1; then
  javac -cp bin -d bin-test test/*.java
else
  java -m jdk.compiler/com.sun.tools.javac.Main -cp bin -d bin-test test/*.java
fi
java -cp bin:bin-test EngineTests
java -cp bin:bin-test FuzzTests
