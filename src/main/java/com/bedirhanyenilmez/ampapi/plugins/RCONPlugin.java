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

public final class RCONPlugin extends AMPAPI {
  public RCONPlugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public Result<Void, AMPError> Dummy() {
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("RCONPlugin/Dummy", type);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> DummyAsync() {
    return CompletableFuture.supplyAsync(() -> this.Dummy());
  }
}
