package com.bedirhanyenilmez.ampapi.types;

import java.util.List;

/**
 * Information about a schedule
 *
 * @param AvailableMethods The available methods
 * @param AvailableTriggers The available triggers
 * @param PopulatedTriggers The populated triggers
 */
public record ScheduleInfo(
    List<APIMethodInfo> AvailableMethods,
    List<TriggerInfo> AvailableTriggers,
    List<TriggerInfo> PopulatedTriggers) {}
