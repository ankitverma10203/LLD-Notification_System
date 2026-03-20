package main.java.service;

import main.java.model.Log;
import main.java.model.LogLevel;

public class Logger {

  private static Logger instance;
  private LogLevel currLogLevel;
  private List<LogAppender> logAppenders;

  private Logger() {
    this.currLogLevel = LogLevel.DEGUG;
    this.logAppenders = new ArrayList<>();
  }

  public static synchronized Logger getInstance() {
    if (instance == null) {
      instance = new Logger();
    }

    return instance;
  }

  public void setLogLevel(LogLevel logLevel) {
    this.currLogLevel = logLevel;
  }

  public void addAppender(LogAppender appender) {
    this.logAppenders.add(appender);
  }

  public void log(String message, LogLevel logLevel) {

    if (this.currLogLevel.getPrioirty() < logLevel.getPrioirty())
      return;

    Log log = new Log(message, logLevel, Thread.currentThread().getName());
    for (LogAppender appender : logAppenders) {
      appender.append(log);
    }
  }
}
