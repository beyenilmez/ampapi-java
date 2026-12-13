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

public final class MinecraftModule extends AMPAPI {
  public MinecraftModule(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @return Boolean
   */
  public Result<Boolean, AMPError> AcceptEULA() {
    Type type = new TypeToken<Boolean>() {}.getType();
    return this.APICall("MinecraftModule/AcceptEULA", type);
  }

  /**
   * Name Description
   *
   * @return Boolean
   */
  public CompletionStage<Result<Boolean, AMPError>> AcceptEULAAsync() {
    return CompletableFuture.supplyAsync(() -> this.AcceptEULA());
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public Result<Void, AMPError> BanUserByID(String ID) {
    Map<String, Object> args = new HashMap<>();
    args.put("ID", ID);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/BanUserByID", args, type);
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> BanUserByIDAsync(String ID) {
    return CompletableFuture.supplyAsync(() -> this.BanUserByID(ID));
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public Result<Void, AMPError> ClearInventoryByID(String ID) {
    Map<String, Object> args = new HashMap<>();
    args.put("ID", ID);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/ClearInventoryByID", args, type);
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> ClearInventoryByIDAsync(String ID) {
    return CompletableFuture.supplyAsync(() -> this.ClearInventoryByID(ID));
  }

  /**
   * Name Description
   *
   * @return String
   */
  public Result<String, AMPError> GetFailureReason() {
    Type type = new TypeToken<String>() {}.getType();
    return this.APICall("MinecraftModule/GetFailureReason", type);
  }

  /**
   * Name Description
   *
   * @return String
   */
  public CompletionStage<Result<String, AMPError>> GetFailureReasonAsync() {
    return CompletableFuture.supplyAsync(() -> this.GetFailureReason());
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public Result<Void, AMPError> KickUserByID(String ID) {
    Map<String, Object> args = new HashMap<>();
    args.put("ID", ID);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/KickUserByID", args, type);
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> KickUserByIDAsync(String ID) {
    return CompletableFuture.supplyAsync(() -> this.KickUserByID(ID));
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public Result<Void, AMPError> KillByID(String ID) {
    Map<String, Object> args = new HashMap<>();
    args.put("ID", ID);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/KillByID", args, type);
  }

  /**
   * Name Description
   *
   * @param ID
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> KillByIDAsync(String ID) {
    return CompletableFuture.supplyAsync(() -> this.KillByID(ID));
  }

  /**
   * Name Description
   *
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> RefreshVersionLists() {
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("MinecraftModule/RefreshVersionLists", type);
  }

  /**
   * Name Description
   *
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> RefreshVersionListsAsync() {
    return CompletableFuture.supplyAsync(() -> this.RefreshVersionLists());
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public Result<Void, AMPError> RefreshVersionListsIfStale() {
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/RefreshVersionListsIfStale", type);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> RefreshVersionListsIfStaleAsync() {
    return CompletableFuture.supplyAsync(() -> this.RefreshVersionListsIfStale());
  }

  /**
   * Name Description
   *
   * @return Boolean
   */
  public Result<Boolean, AMPError> RejectEULA() {
    Type type = new TypeToken<Boolean>() {}.getType();
    return this.APICall("MinecraftModule/RejectEULA", type);
  }

  /**
   * Name Description
   *
   * @return Boolean
   */
  public CompletionStage<Result<Boolean, AMPError>> RejectEULAAsync() {
    return CompletableFuture.supplyAsync(() -> this.RejectEULA());
  }

  /**
   * Strike a player with lightning Name Description
   *
   * @param ID
   * @return Void
   */
  public Result<Void, AMPError> SmiteByID(String ID) {
    Map<String, Object> args = new HashMap<>();
    args.put("ID", ID);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("MinecraftModule/SmiteByID", args, type);
  }

  /**
   * Strike a player with lightning Name Description
   *
   * @param ID
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SmiteByIDAsync(String ID) {
    return CompletableFuture.supplyAsync(() -> this.SmiteByID(ID));
  }
}
