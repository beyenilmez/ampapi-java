package com.bedirhanyenilmez.ampapi.plugins;

import com.bedirhanyenilmez.ampapi.AMPAPI;
import com.bedirhanyenilmez.ampapi.AMPError;
import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.bedirhanyenilmez.ampapi.types.*;
import com.github.sviperll.result4j.Result;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import org.jetbrains.annotations.Nullable;

public final class StorePlugin extends AMPAPI {
  public StorePlugin(AuthProvider authprovider) {
    super(authprovider);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> ClearStoreData(String StoreName) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("StorePlugin/ClearStoreData", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> ClearStoreDataAsync(String StoreName) {
    return CompletableFuture.supplyAsync(() -> this.ClearStoreData(StoreName));
  }

  /**
   * Name Description
   *
   * @return List&lt;Map&lt;String, Object&gt;&gt;
   */
  public Result<List<Map<String, Object>>, AMPError> GetAvailableStores() {
    Map<String, Object> args = new HashMap<>();
    Type type = new TypeToken<List<Map<String, Object>>>() {}.getType();
    return this.APICall("StorePlugin/GetAvailableStores", args, type);
  }

  /**
   * Name Description
   *
   * @return List&lt;Map&lt;String, Object&gt;&gt;
   */
  public CompletionStage<Result<List<Map<String, Object>>, AMPError>> GetAvailableStoresAsync() {
    return CompletableFuture.supplyAsync(() -> this.GetAvailableStores());
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return List&lt;Map&lt;String, Object&gt;&gt;
   */
  public Result<List<Map<String, Object>>, AMPError> GetStoreCategories(String StoreName) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    Type type = new TypeToken<List<Map<String, Object>>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreCategories", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return List&lt;Map&lt;String, Object&gt;&gt;
   */
  public CompletionStage<Result<List<Map<String, Object>>, AMPError>> GetStoreCategoriesAsync(
      String StoreName) {
    return CompletableFuture.supplyAsync(() -> this.GetStoreCategories(StoreName));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param CategoryId
   * @param CategoryType
   * @param page
   * @param pageSize
   * @return PagedRecords&lt;Map&lt;String, Object&gt;&gt;
   */
  public Result<PagedRecords<Map<String, Object>>, AMPError> GetStoreEntriesForCategory(
      String StoreName,
      String CategoryId,
      @Nullable String CategoryType,
      @Nullable Integer page,
      @Nullable Integer pageSize) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("CategoryId", CategoryId);
    args.put("CategoryType", CategoryType);
    args.put("page", page);
    args.put("pageSize", pageSize);
    Type type = new TypeToken<PagedRecords<Map<String, Object>>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreEntriesForCategory", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param CategoryId
   * @param CategoryType
   * @param page
   * @param pageSize
   * @return PagedRecords&lt;Map&lt;String, Object&gt;&gt;
   */
  public CompletionStage<Result<PagedRecords<Map<String, Object>>, AMPError>>
      GetStoreEntriesForCategoryAsync(
          String StoreName,
          String CategoryId,
          @Nullable String CategoryType,
          @Nullable Integer page,
          @Nullable Integer pageSize) {
    return CompletableFuture.supplyAsync(
        () -> this.GetStoreEntriesForCategory(StoreName, CategoryId, CategoryType, page, pageSize));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return Map&lt;String, Object&gt;
   */
  public Result<Map<String, Object>, AMPError> GetStoreEntry(String StoreName, String EntryId) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    Type type = new TypeToken<Map<String, Object>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreEntry", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return Map&lt;String, Object&gt;
   */
  public CompletionStage<Result<Map<String, Object>, AMPError>> GetStoreEntryAsync(
      String StoreName, String EntryId) {
    return CompletableFuture.supplyAsync(() -> this.GetStoreEntry(StoreName, EntryId));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return List&lt;String&gt;
   */
  public Result<List<String>, AMPError> GetStoreFilterKeys(String StoreName) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    Type type = new TypeToken<List<String>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreFilterKeys", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return List&lt;String&gt;
   */
  public CompletionStage<Result<List<String>, AMPError>> GetStoreFilterKeysAsync(String StoreName) {
    return CompletableFuture.supplyAsync(() -> this.GetStoreFilterKeys(StoreName));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return Map&lt;String, String&gt;
   */
  public Result<Map<String, String>, AMPError> GetStoreFilterSelections(String StoreName) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    Type type = new TypeToken<Map<String, String>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreFilterSelections", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return Map&lt;String, String&gt;
   */
  public CompletionStage<Result<Map<String, String>, AMPError>> GetStoreFilterSelectionsAsync(
      String StoreName) {
    return CompletableFuture.supplyAsync(() -> this.GetStoreFilterSelections(StoreName));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param FilterKey
   * @return List&lt;String&gt;
   */
  public Result<List<String>, AMPError> GetStoreFilterValues(String StoreName, String FilterKey) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("FilterKey", FilterKey);
    Type type = new TypeToken<List<String>>() {}.getType();
    return this.APICall("StorePlugin/GetStoreFilterValues", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param FilterKey
   * @return List&lt;String&gt;
   */
  public CompletionStage<Result<List<String>, AMPError>> GetStoreFilterValuesAsync(
      String StoreName, String FilterKey) {
    return CompletableFuture.supplyAsync(() -> this.GetStoreFilterValues(StoreName, FilterKey));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return RunningTask
   */
  public Result<RunningTask, AMPError> InstallStoreEntry(String StoreName, String EntryId) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    Type type = new TypeToken<RunningTask>() {}.getType();
    return this.APICall("StorePlugin/InstallStoreEntry", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return RunningTask
   */
  public CompletionStage<Result<RunningTask, AMPError>> InstallStoreEntryAsync(
      String StoreName, String EntryId) {
    return CompletableFuture.supplyAsync(() -> this.InstallStoreEntry(StoreName, EntryId));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param SearchQuery
   * @param page
   * @param pageSize
   * @return PagedRecords&lt;Map&lt;String, Object&gt;&gt;
   */
  public Result<PagedRecords<Map<String, Object>>, AMPError> SearchStore(
      String StoreName, String SearchQuery, @Nullable Integer page, @Nullable Integer pageSize) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("SearchQuery", SearchQuery);
    args.put("page", page);
    args.put("pageSize", pageSize);
    Type type = new TypeToken<PagedRecords<Map<String, Object>>>() {}.getType();
    return this.APICall("StorePlugin/SearchStore", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param SearchQuery
   * @param page
   * @param pageSize
   * @return PagedRecords&lt;Map&lt;String, Object&gt;&gt;
   */
  public CompletionStage<Result<PagedRecords<Map<String, Object>>, AMPError>> SearchStoreAsync(
      String StoreName, String SearchQuery, @Nullable Integer page, @Nullable Integer pageSize) {
    return CompletableFuture.supplyAsync(
        () -> this.SearchStore(StoreName, SearchQuery, page, pageSize));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @param AutoUpdate
   * @return Void
   */
  public Result<Void, AMPError> SetStoreEntryAutoUpdate(
      String StoreName, String EntryId, Boolean AutoUpdate) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    args.put("AutoUpdate", AutoUpdate);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("StorePlugin/SetStoreEntryAutoUpdate", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @param AutoUpdate
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SetStoreEntryAutoUpdateAsync(
      String StoreName, String EntryId, Boolean AutoUpdate) {
    return CompletableFuture.supplyAsync(
        () -> this.SetStoreEntryAutoUpdate(StoreName, EntryId, AutoUpdate));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @param Disabled
   * @return Void
   */
  public Result<Void, AMPError> SetStoreEntryDisabled(
      String StoreName, String EntryId, Boolean Disabled) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    args.put("Disabled", Disabled);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("StorePlugin/SetStoreEntryDisabled", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @param Disabled
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SetStoreEntryDisabledAsync(
      String StoreName, String EntryId, Boolean Disabled) {
    return CompletableFuture.supplyAsync(
        () -> this.SetStoreEntryDisabled(StoreName, EntryId, Disabled));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param Filters
   * @return Void
   */
  public Result<Void, AMPError> SetStoreFilterSelections(
      String StoreName, Map<String, String> Filters) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("Filters", Filters);
    Type type = new TypeToken<Void>() {}.getType();
    return this.APICall("StorePlugin/SetStoreFilterSelections", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param Filters
   * @return Void
   */
  public CompletionStage<Result<Void, AMPError>> SetStoreFilterSelectionsAsync(
      String StoreName, Map<String, String> Filters) {
    return CompletableFuture.supplyAsync(() -> this.SetStoreFilterSelections(StoreName, Filters));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return ActionResult
   */
  public Result<ActionResult, AMPError> UninstallStoreEntry(String StoreName, String EntryId) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    Type type = new TypeToken<ActionResult>() {}.getType();
    return this.APICall("StorePlugin/UninstallStoreEntry", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return ActionResult
   */
  public CompletionStage<Result<ActionResult, AMPError>> UninstallStoreEntryAsync(
      String StoreName, String EntryId) {
    return CompletableFuture.supplyAsync(() -> this.UninstallStoreEntry(StoreName, EntryId));
  }

  /**
   * Name Description
   *
   * @return RunningTask
   */
  public Result<RunningTask, AMPError> UpdateEverything() {
    Type type = new TypeToken<RunningTask>() {}.getType();
    return this.APICall("StorePlugin/UpdateEverything", type);
  }

  /**
   * Name Description
   *
   * @return RunningTask
   */
  public CompletionStage<Result<RunningTask, AMPError>> UpdateEverythingAsync() {
    return CompletableFuture.supplyAsync(() -> this.UpdateEverything());
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return RunningTask
   */
  public Result<RunningTask, AMPError> UpdateStoreEntries(String StoreName) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    Type type = new TypeToken<RunningTask>() {}.getType();
    return this.APICall("StorePlugin/UpdateStoreEntries", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @return RunningTask
   */
  public CompletionStage<Result<RunningTask, AMPError>> UpdateStoreEntriesAsync(String StoreName) {
    return CompletableFuture.supplyAsync(() -> this.UpdateStoreEntries(StoreName));
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return RunningTask
   */
  public Result<RunningTask, AMPError> UpdateStoreEntry(String StoreName, String EntryId) {
    Map<String, Object> args = new HashMap<>();
    args.put("StoreName", StoreName);
    args.put("EntryId", EntryId);
    Type type = new TypeToken<RunningTask>() {}.getType();
    return this.APICall("StorePlugin/UpdateStoreEntry", args, type);
  }

  /**
   * Name Description
   *
   * @param StoreName
   * @param EntryId
   * @return RunningTask
   */
  public CompletionStage<Result<RunningTask, AMPError>> UpdateStoreEntryAsync(
      String StoreName, String EntryId) {
    return CompletableFuture.supplyAsync(() -> this.UpdateStoreEntry(StoreName, EntryId));
  }
}
