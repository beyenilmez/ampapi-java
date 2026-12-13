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

public final class AnalyticsPlugin extends AMPAPI {
  public AnalyticsPlugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @param PeriodDays
   * @param StartDate
   * @param Filters
   * @param PlayerCount
   * @return Object
   */
  public Result<Object, AMPError> GetAnalyticsSummary(
      @Nullable Integer PeriodDays,
      @Nullable String StartDate,
      @Nullable Map<String, String> Filters,
      @Nullable Integer PlayerCount) {
    Map<String, Object> args = new HashMap<>();
    args.put("PeriodDays", PeriodDays);
    args.put("StartDate", StartDate);
    args.put("Filters", Filters);
    args.put("PlayerCount", PlayerCount);
    Type type = new TypeToken<Object>() {}.getType();
    return this.APICall("AnalyticsPlugin/GetAnalyticsSummary", args, type);
  }

  /**
   * Name Description
   *
   * @param PeriodDays
   * @param StartDate
   * @param Filters
   * @param PlayerCount
   * @return Object
   */
  public CompletionStage<Result<Object, AMPError>> GetAnalyticsSummaryAsync(
      @Nullable Integer PeriodDays,
      @Nullable String StartDate,
      @Nullable Map<String, String> Filters,
      @Nullable Integer PlayerCount) {
    return CompletableFuture.supplyAsync(
        () -> this.GetAnalyticsSummary(PeriodDays, StartDate, Filters, PlayerCount));
  }

  /**
   * Name Description
   *
   * @param Username
   * @return Object
   */
  public Result<Object, AMPError> GetUserDetails(String Username) {
    Map<String, Object> args = new HashMap<>();
    args.put("Username", Username);
    Type type = new TypeToken<Object>() {}.getType();
    return this.APICall("AnalyticsPlugin/GetUserDetails", args, type);
  }

  /**
   * Name Description
   *
   * @param Username
   * @return Object
   */
  public CompletionStage<Result<Object, AMPError>> GetUserDetailsAsync(String Username) {
    return CompletableFuture.supplyAsync(() -> this.GetUserDetails(Username));
  }
}
