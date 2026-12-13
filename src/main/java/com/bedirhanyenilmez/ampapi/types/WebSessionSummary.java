package com.bedirhanyenilmez.ampapi.types;

/**
 * A summary of a web session
 *
 * @param LastActivity The last activity
 * @param SessionID The session ID
 * @param SessionType The session type
 * @param Source The source
 * @param StartTime The start time
 * @param Username The username
 */
public record WebSessionSummary(
    String LastActivity,
    String SessionID,
    String SessionType,
    String Source,
    String StartTime,
    String Username) {}
