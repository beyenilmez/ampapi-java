package com.bedirhanyenilmez.ampapi.types;

/**
 * A security check result
 *
 * @param Description The description
 * @param Hidden Whether the check is hidden
 * @param Pass Whether the check passed
 * @param Resolution The resolution
 * @param Severity The severity
 * @param Title The title
 */
public record SecurityCheckResult(
    String Description,
    Boolean Hidden,
    Boolean Pass,
    String Resolution,
    Integer Severity,
    String Title) {}
