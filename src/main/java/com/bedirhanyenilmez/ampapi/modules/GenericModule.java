package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** GenericModule Module */
public class GenericModule extends CommonAPI {
  /** AnalyticsPlugin plugin */
  public final AnalyticsPlugin AnalyticsPlugin;

  /** GenericModule plugin */
  public final GenericModule GenericModule;

  /** LocalFileBackupPlugin plugin */
  public final LocalFileBackupPlugin LocalFileBackupPlugin;

  /** RCONPlugin plugin */
  public final RCONPlugin RCONPlugin;

  /** steamcmdplugin plugin */
  public final steamcmdplugin steamcmdplugin;

  /**
   * Constructor
   *
   * @param authProvider The AuthProvider to use
   */
  public GenericModule(AuthProvider authProvider) {
    super(authProvider);
    this.AnalyticsPlugin = new AnalyticsPlugin(authProvider);
    this.GenericModule = new GenericModule(authProvider);
    this.LocalFileBackupPlugin = new LocalFileBackupPlugin(authProvider);
    this.RCONPlugin = new RCONPlugin(authProvider);
    this.steamcmdplugin = new steamcmdplugin(authProvider);
  }
}
