package main.java.model;

import java.time.Instant;

public class Log {

  private final String message;
  private final LogLevel logLevel;
  private final Long timestamp;
  private final String thread;

  public Log(String message, LogLevel logLevel, String thread) {
    this.message = message;
    this.logLevel = logLevel;
    this.thread = thread;
    this.timestamp = Instant.now().toEpochMilli();
  }

  public String format() {
    return String.format("[%s] [%s] %s - %s", this.logLevel, this.thread, this.timestamp, this.message);
  }

}
