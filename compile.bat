@echo off
REM Script de compilation pour Cabinet Dentaire (Windows)

echo Compilation du projet Cabinet Dentaire...

REM Créer le répertoire bin
if not exist bin mkdir bin

REM Compiler tous les fichiers Java
javac -d bin -cp src src\*.java src\model\*.java src\controller\*.java src\view\*.java src\dao\*.java src\dao\impl\*.java 2>&1

if %ERRORLEVEL% EQU 0 (
    echo Compilation reussie!
    echo Pour demarrer: java -cp bin Main
) else (
    echo Erreur de compilation. Verifiez le code source.
    exit /b 1
)
