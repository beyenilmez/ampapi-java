package com.bedirhanyenilmez.ampapi.types;

/**
 * Information about two-factor setup
 *
 * @param ManualKey The manual key
 * @param Url The URL
 */
public record TwoFactorSetupInfo(String ManualKey, String Url) {}
