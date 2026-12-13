package com.bedirhanyenilmez.ampapi;

import com.bedirhanyenilmez.ampapi.auth.AuthProvider;
import com.github.sviperll.result4j.Result;
import java.lang.reflect.Type;
import java.util.Map;

public class AMPAPI {
  protected final AuthProvider authProvider;

  /**
   * Constructor
   *
   * @param authProvider The auth provider to use when making API calls
   */
  public AMPAPI(AuthProvider authProvider) {
    this.authProvider = authProvider;
  }

  public <T> Result<T, AMPError> APICall(
      String endpoint, Map<String, Object> args, Type returnType) {
    return this.authProvider.APICall(endpoint, args, returnType);
  }

  public <T> Result<T, AMPError> APICall(String endpoint, Type returnType) {
    return this.authProvider.APICall(endpoint, returnType);
  }
}
