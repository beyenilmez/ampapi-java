package com.bedirhanyenilmez.ampapi.types;

import java.util.UUID;

/**
 * An instance status object
 *
 * @param InstanceID The instance ID
 * @param Running Whether the instance is running
 */
public record InstanceStatus(UUID InstanceID, Boolean Running) {}
