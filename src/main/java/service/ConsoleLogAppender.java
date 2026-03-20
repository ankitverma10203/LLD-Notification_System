package main.java.service;

import main.java.model.Log;

public class ConsoleLogAppender implements LogAppender {

  @Override
  public void append(Log log) {
    System.out.println(log.format());
  }
}
