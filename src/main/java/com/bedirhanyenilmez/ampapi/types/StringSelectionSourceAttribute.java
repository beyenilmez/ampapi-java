package com.bedirhanyenilmez.ampapi.types;

/**
 * A string selection source object
 *
 * @param Deferred Whether the selection source is deferred
 * @param MustValidate Whether the selection source must validate
 */
public record StringSelectionSourceAttribute(Boolean Deferred, Boolean MustValidate) {}
