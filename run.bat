@echo off
set JAVAFX=C:\Users\shahe\Downloads\openjfx-21.0.2_windows-x64_bin-sdk\javafx-sdk-21.0.2\lib

javac --module-path %JAVAFX% --add-modules javafx.controls,javafx.fxml,javafx.graphics -d bin src/application/*.java

java --module-path %JAVAFX% --add-modules javafx.controls,javafx.fxml,javafx.graphics -cp bin application.Main