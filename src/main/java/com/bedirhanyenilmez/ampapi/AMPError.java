package com.bedirhanyenilmez.ampapi;

import org.jetbrains.annotations.NotNull;

/**
 * AMPError
 *
 * @param Title The title of the error
 * @param Message The message of the error
 * @param StackTrace The stack trace of the error
 */
public record AMPError(String Title, String Message, String StackTrace) {
  @Override
  public @NotNull String toString() {
    return this.Title + ": " + this.Message + "\n" + this.StackTrace;
  }
}
