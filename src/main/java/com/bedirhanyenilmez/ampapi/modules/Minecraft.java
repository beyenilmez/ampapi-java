package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** Minecraft Module */
public class Minecraft extends CommonAPI {
  /** AnalyticsPlugin plugin */
  public final AnalyticsPlugin AnalyticsPlugin;

  /** LocalFileBackupPlugin plugin */
  public final LocalFileBackupPlugin LocalFileBackupPlugin;

  /** MinecraftModule plugin */
  public final MinecraftModule MinecraftModule;

  /**
   * Constructor
   *
   * @param authProvider The AuthProvider to use
   */
  public Minecraft(AuthProvider authProvider) {
    super(authProvider);
    this.AnalyticsPlugin = new AnalyticsPlugin(authProvider);
    this.LocalFileBackupPlugin = new LocalFileBackupPlugin(authProvider);
    this.MinecraftModule = new MinecraftModule(authProvider);
  }
}
