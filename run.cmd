@echo off
setlocal
set PROJECT_DIR=%~dp0
set JAVA_EXE="C:\Program Files\Eclipse Adoptium\jdk-17.0.16.8-hotspot\bin\java.exe"
set CLASSPATH=%PROJECT_DIR%bin;C:\Users\Admin\.m2\repository\com\mysql\mysql-connector-j\8.3.0\mysql-connector-j-8.3.0.jar
%JAVA_EXE% -cp "%CLASSPATH%" com.Main
