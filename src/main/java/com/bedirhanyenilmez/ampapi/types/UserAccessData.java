package com.bedirhanyenilmez.ampapi.types;

import java.util.List;

/**
 * User access data
 *
 * @param OPList The OP list
 * @param Whitelist The whitelist
 */
public record UserAccessData(List<OPEntry> OPList, List<WhitelistEntry> Whitelist) {}
