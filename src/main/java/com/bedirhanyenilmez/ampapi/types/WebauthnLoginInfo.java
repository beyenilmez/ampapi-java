package com.bedirhanyenilmez.ampapi.types;

import java.util.List;

/**
 * Information about a WebAuthn login
 *
 * @param Challenge The challenge
 * @param Ids The IDs
 */
public record WebauthnLoginInfo(String Challenge, List<String> Ids) {}
