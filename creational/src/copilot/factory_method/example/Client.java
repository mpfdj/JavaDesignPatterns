package copilot.factory_method.example;

import copilot.factory_method.example.loggers.ConsoleLogger;
import copilot.factory_method.example.loggers.FileLogger;
import copilot.factory_method.example.loggers.Logger;

import java.io.IOException;

public class Client {

    public static void main(String[] args) throws IOException {

        Logger consoleLogger = new ConsoleLogger();
        consoleLogger.log("Hello!");
        consoleLogger.log("Goodbye!");

        Logger fileLogger = new FileLogger();
        fileLogger.log("Hello!");
        fileLogger.log("GoodBye!");

    }

}
