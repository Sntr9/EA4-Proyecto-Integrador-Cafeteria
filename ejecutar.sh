#!/bin/sh
# Compila y ejecuta la aplicación en Linux o macOS (requiere JDK 11 o superior)
cd "$(dirname "$0")"
mkdir -p bin
javac -encoding UTF-8 -cp lib/sqlite-jdbc-3.47.1.0.jar -d bin $(find src -name "*.java") || exit 1
java -cp "bin:lib/sqlite-jdbc-3.47.1.0.jar" cafeteria.App
