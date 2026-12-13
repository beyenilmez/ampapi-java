package com.bedirhanyenilmez.ampapi.types;

import java.util.UUID;

/**
 * A summary of an authenticated user
 *
 * @param ID The ID
 * @param Name The name
 */
public record AuthUserSummary(UUID ID, String Name) {}
