package com.bedirhanyenilmez.ampapi.plugins;

import com.bedirhanyenilmez.ampapi.AMPAPI;
import com.bedirhanyenilmez.ampapi.AMPError;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.types.*;
import com.github.sviperll.result4j.Result;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import org.jetbrains.annotations.Nullable;

public final class WebhookPlugin extends AMPAPI {
  public WebhookPlugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @param payload
   * @param data
   * @return Void
   */
  public Result<Void, AMPError> TriggerWebhookEvent(
      @Nullable String payload, @Nullable String data) {
    Map<String, Object> args = new HashMap<>();
    args.put("payload", payload);
    args.put("data", data);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("WebhookPlugin/TriggerWebhookEvent", args, type);
  }

  /**
   * Name Description
   *
   * @param payload
   * @param data
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> TriggerWebhookEventAsync(
      @Nullable String payload, @Nullable String data) {
    return CompletableFuture.supplyAsync(() -> this.TriggerWebhookEvent(payload, data));
  }
}
