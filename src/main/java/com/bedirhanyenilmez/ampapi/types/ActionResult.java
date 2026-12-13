package com.bedirhanyenilmez.ampapi.types;

import java.util.Optional;

/**
 * Generic response type for calls that return a result and a reason for failure
 *
 * @param Reason Reason for failure
 * @param Status true if successful, false if not
 * @param SupportTitle Support title
 * @param SupportURL Support URL
 * @param Result Result of the call
 * @param <T> Type of the result
 */
public record ActionResult<T>(
    String Reason, Boolean Status, String SupportTitle, String SupportURL, Optional<T> Result) {}
