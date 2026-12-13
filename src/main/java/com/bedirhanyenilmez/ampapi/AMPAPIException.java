package com.bedirhanyenilmez.ampapi;

public class AMPAPIException extends RuntimeException {
  public AMPAPIException(AMPError err) {
    super(err.toString());
  }
}
