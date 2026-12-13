package com.bedirhanyenilmez.ampapi.types;

import java.util.Map;

/**
 * Type for the result of Core.GetStatus
 *
 * @param Metrics The metrics
 * @param State The state of the instance
 * @param Uptime The uptime of the instance
 */
public record StatusResponse(
    Map<String, MetricInfo> Metrics, ApplicationState State, String Uptime) {}
