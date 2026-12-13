package com.bedirhanyenilmez.ampapi.plugins;

import com.bedirhanyenilmez.ampapi.AMPAPI;
import com.bedirhanyenilmez.ampapi.AMPError;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.types.*;
import com.github.sviperll.result4j.Result;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

public final class EmailSenderPlugin extends AMPAPI {
  public EmailSenderPlugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> TestSMTPSettings() {
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("EmailSenderPlugin/TestSMTPSettings", type);
  }

  /**
   * Name Description
   *
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> TestSMTPSettingsAsync() {
    return CompletableFuture.supplyAsync(() -> this.TestSMTPSettings());
  }
}
