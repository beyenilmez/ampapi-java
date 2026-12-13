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

public final class GenericModule extends AMPAPI {
  public GenericModule(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @param filename
   * @return Map&lt;String, Object&gt;
   */
  public Result<Map<String, Object>, AMPError> ImportConfig(String filename) {
    Map<String, Object> args = new HashMap<>();
    args.put("filename", filename);
    Type type = new TypeToken<Map<String, Object>>() {}.getType();
    return this.APICall("GenericModule/ImportConfig", args, type);
  }

  /**
   * Name Description
   *
   * @param filename
   * @return Map&lt;String, Object&gt;
   */
  public CompletionStage<Result<Map<String, Object>, AMPError>> ImportConfigAsync(String filename) {
    return CompletableFuture.supplyAsync(() -> this.ImportConfig(filename));
  }

  /**
   * Name Description
   *
   * @param fieldName
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> RefreshRemoteOptions(String fieldName) {
    Map<String, Object> args = new HashMap<>();
    args.put("fieldName", fieldName);
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("GenericModule/RefreshRemoteOptions", args, type);
  }

  /**
   * Name Description
   *
   * @param fieldName
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> RefreshRemoteOptionsAsync(
      String fieldName) {
    return CompletableFuture.supplyAsync(() -> this.RefreshRemoteOptions(fieldName));
  }

  /**
   * Name Description
   *
   * @param fieldName
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> RefreshToolDiscovery(String fieldName) {
    Map<String, Object> args = new HashMap<>();
    args.put("fieldName", fieldName);
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("GenericModule/RefreshToolDiscovery", args, type);
  }

  /**
   * Name Description
   *
   * @param fieldName
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> RefreshToolDiscoveryAsync(
      String fieldName) {
    return CompletableFuture.supplyAsync(() -> this.RefreshToolDiscovery(fieldName));
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public Result<Void, AMPError> ReloadGenericConfig() {
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("GenericModule/ReloadGenericConfig", type);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> ReloadGenericConfigAsync() {
    return CompletableFuture.supplyAsync(() -> this.ReloadGenericConfig());
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public Result<Void, AMPError> RequestServerInfo() {
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("GenericModule/RequestServerInfo", type);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> RequestServerInfoAsync() {
    return CompletableFuture.supplyAsync(() -> this.RequestServerInfo());
  }
}
