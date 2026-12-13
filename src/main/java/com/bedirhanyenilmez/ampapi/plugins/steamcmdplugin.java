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

public final class steamcmdplugin extends AMPAPI {
  public steamcmdplugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public Result<Void, AMPError> CancelSteamGuard() {
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("steamcmdplugin/CancelSteamGuard", type);
  }

  /**
   * Name Description
   *
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> CancelSteamGuardAsync() {
    return CompletableFuture.supplyAsync(() -> this.CancelSteamGuard());
  }

  /**
   * Name Description
   *
   * @param code
   * @return Void
   */
  public Result<Void, AMPError> SteamGuardCode(String code) {
    Map<String, Object> args = new HashMap<>();
    args.put("code", code);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("steamcmdplugin/SteamGuardCode", args, type);
  }

  /**
   * Name Description
   *
   * @param code
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SteamGuardCodeAsync(String code) {
    return CompletableFuture.supplyAsync(() -> this.SteamGuardCode(code));
  }

  /**
   * Name Description
   *
   * @param username
   * @param password
   * @return Void
   */
  public Result<Void, AMPError> SteamUsernamePassword(String username, String password) {
    Map<String, Object> args = new HashMap<>();
    args.put("username", username);
    args.put("password", password);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("steamcmdplugin/SteamUsernamePassword", args, type);
  }

  /**
   * Name Description
   *
   * @param username
   * @param password
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SteamUsernamePasswordAsync(
      String username, String password) {
    return CompletableFuture.supplyAsync(() -> this.SteamUsernamePassword(username, password));
  }
}
