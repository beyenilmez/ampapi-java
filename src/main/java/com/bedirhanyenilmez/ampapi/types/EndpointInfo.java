package com.bedirhanyenilmez.ampapi.types;

/**
 * An application endpoint object
 *
 * @param DisplayName The display name of the endpoint
 * @param Endpoint The endpoint address
 * @param Uri The URI of the endpoint
 */
public record EndpointInfo(String DisplayName, String Endpoint, String Uri) {}
