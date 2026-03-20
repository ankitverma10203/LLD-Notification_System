package main.java.model;

public enum LogLevel {
  INFO(1), DEGUG(2), WARN(3), ERROR(4);

  int pirority;

  LogLevel(int priority) {
    this.priority = priority;
  }

  public int getPrioirty() {
    return this.priority;
  }
}
