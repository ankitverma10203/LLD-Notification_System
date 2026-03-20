package main.java.service;

import main.java.model.Log;

public interface LogAppender {
  void append(Log log);
}
