package com.bedirhanyenilmez.ampapi.types;

import java.util.List;

/**
 * Information about an API method
 *
 * @param Consumes The parameters
 * @param Description The description
 * @param DisplayFormat The display format
 * @param Id The ID
 * @param Name The name
 */
public record APIMethodInfo(
    List<ScheduleTaskParameter> Consumes,
    String Description,
    String DisplayFormat,
    String Id,
    String Name) {}
