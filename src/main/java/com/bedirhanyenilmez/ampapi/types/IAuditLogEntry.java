package com.bedirhanyenilmez.ampapi.types;

/**
 * An audit log entry
 *
 * @param Category The category
 * @param Id The ID
 * @param Message The message
 * @param Source The source
 * @param Timestamp The timestamp
 * @param User The user
 */
public record IAuditLogEntry(
    String Category, Integer Id, String Message, String Source, String Timestamp, String User) {}
