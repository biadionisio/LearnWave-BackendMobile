@echo off
set MAVEN_HOME=%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.6\apache-maven-3.9.6\bin
if not exist "%MAVEN_HOME%\mvn.cmd" (
    echo Maven nao encontrado em %MAVEN_HOME%
    exit /b 1
)
"%MAVEN_HOME%\mvn.cmd" %*
