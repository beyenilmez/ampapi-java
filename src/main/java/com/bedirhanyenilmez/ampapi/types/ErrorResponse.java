package com.bedirhanyenilmez.ampapi.types;

/**
 * An error object
 *
 * @param Message The error message
 * @param StackTrace The stack trace of the error
 * @param Title The title of the error
 */
public record ErrorResponse(String Message, String StackTrace, String Title) {}
