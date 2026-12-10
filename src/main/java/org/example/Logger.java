package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class Logger {

    private static final String ERROR_LOG = "error.log";
    private static final String INFO_LOG = "info.log";


    public enum Level{
        INFO,
        ERROR;
    }

    public static void log(Level level, String message){
        String messageType = LocalDateTime.now() + " - " + level + " - " + message;
        String messageLevel = (level == Level.ERROR)? ERROR_LOG : INFO_LOG;
        try(FileWriter writer = new FileWriter(messageLevel, true)){
            writer.write(messageType + System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void info(String message){
        log(Level.INFO, message);
    }

    public static void error(String message){
        log(Level.ERROR, message);
    }
}
