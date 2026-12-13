package com.bedirhanyenilmez.ampapi.types;

/**
 * A listening port object
 *
 * @param IsDelayedOpen Whether the port is delayed open
 * @param Listening Whether the port is listening
 * @param Name The name
 * @param Port The port
 * @param Protocol The protocol
 * @param Required Whether the port is required
 */
public record ListeningPortSummary(
    Boolean IsDelayedOpen,
    Boolean Listening,
    String Name,
    Integer Port,
    PortProtocol Protocol,
    Boolean Required) {}
