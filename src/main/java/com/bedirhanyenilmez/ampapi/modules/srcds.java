package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** srcds Module */
public class srcds extends CommonAPI {
  /** AnalyticsPlugin plugin */
  public final AnalyticsPlugin AnalyticsPlugin;

  /** LocalFileBackupPlugin plugin */
  public final LocalFileBackupPlugin LocalFileBackupPlugin;

  /** RCONPlugin plugin */
  public final RCONPlugin RCONPlugin;

  /** srcdsModule plugin */
  public final srcdsModule srcdsModule;

  /** steamcmdplugin plugin */
  public final steamcmdplugin steamcmdplugin;

  /**
   * Constructor
   *
   * @param authProvider The AuthProvider to use
   */
  public srcds(AuthProvider authProvider) {
    super(authProvider);
    this.AnalyticsPlugin = new AnalyticsPlugin(authProvider);
    this.LocalFileBackupPlugin = new LocalFileBackupPlugin(authProvider);
    this.RCONPlugin = new RCONPlugin(authProvider);
    this.srcdsModule = new srcdsModule(authProvider);
    this.steamcmdplugin = new steamcmdplugin(authProvider);
  }
}
