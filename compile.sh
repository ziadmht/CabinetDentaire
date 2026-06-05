#!/bin/bash

# Script de compilation pour Cabinet Dentaire

echo "🚧 Compilation du projet Cabinet Dentaire..."

# Créer le répertoire bin
mkdir -p bin

# Compiler tous les fichiers Java
javac -d bin -cp src src/**/*.java 2>&1

if [ $? -eq 0 ]; then
    echo "✅ Compilation réussie!"
    echo "🚀 Pour démarrer: java -cp bin Main"
else
    echo "❌ Erreur de compilation. Vérifiez le code source."
    exit 1
fi
