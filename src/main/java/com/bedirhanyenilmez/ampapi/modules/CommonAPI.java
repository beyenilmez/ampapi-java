package com.bedirhanyenilmez.ampapi.modules;

import com.bedirhanyenilmez.ampapi.AMPAPI;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.plugins.*;

/** Module containing all the common plugins. */
public class CommonAPI extends AMPAPI {
  /** Core plugin */
  public final Core Core;

  /** EmailSenderPlugin plugin */
  public final EmailSenderPlugin EmailSenderPlugin;

  /** FileManagerPlugin plugin */
  public final FileManagerPlugin FileManagerPlugin;

  /** StorePlugin plugin */
  public final StorePlugin StorePlugin;

  /** WebhookPlugin plugin */
  public final WebhookPlugin WebhookPlugin;

  public CommonAPI(AuthProvider authProvider) {
    super(authProvider);
    this.Core = new Core(authProvider);
    this.EmailSenderPlugin = new EmailSenderPlugin(authProvider);
    this.FileManagerPlugin = new FileManagerPlugin(authProvider);
    this.StorePlugin = new StorePlugin(authProvider);
    this.WebhookPlugin = new WebhookPlugin(authProvider);
  }
}
