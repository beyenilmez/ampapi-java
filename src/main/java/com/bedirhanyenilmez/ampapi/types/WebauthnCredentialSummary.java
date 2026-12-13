package com.bedirhanyenilmez.ampapi.types;

/**
 * A summary of a WebAuthn credential
 *
 * @param CreatedUTC The created time
 * @param Description The description
 * @param ID The ID
 * @param LastUsedUTC The last used time
 */
public record WebauthnCredentialSummary(
    String CreatedUTC, String Description, Integer ID, String LastUsedUTC) {}
