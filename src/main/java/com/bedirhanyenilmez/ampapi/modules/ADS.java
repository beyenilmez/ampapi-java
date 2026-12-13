package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** ADS Module */
public class ADS extends CommonAPI {
  /** ADSModule plugin */
  public final ADSModule ADSModule;

  /**
   * Constructor
   *
   * @param authProvider The AuthProvider to use
   */
  public ADS(AuthProvider authProvider) {
    super(authProvider);
    this.ADSModule = new ADSModule(authProvider);
  }
}
