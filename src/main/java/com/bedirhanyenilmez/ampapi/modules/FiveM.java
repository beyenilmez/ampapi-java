package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** FiveM Module */
public class FiveM extends CommonAPI {
  /** AnalyticsPlugin plugin */
  public final AnalyticsPlugin AnalyticsPlugin;

  /** FiveMModule plugin */
  public final FiveMModule FiveMModule;

  /** LocalFileBackupPlugin plugin */
  public final LocalFileBackupPlugin LocalFileBackupPlugin;

  /**
   * Constructor
   *
   * @param authProvider The AuthProvider to use
   */
  public FiveM(AuthProvider authProvider) {
    super(authProvider);
    this.AnalyticsPlugin = new AnalyticsPlugin(authProvider);
    this.FiveMModule = new FiveMModule(authProvider);
    this.LocalFileBackupPlugin = new LocalFileBackupPlugin(authProvider);
  }
}
