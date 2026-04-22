package com.tictactoe.app.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class WebSocketManager_Factory implements Factory<WebSocketManager> {
  private final Provider<OkHttpClient> clientProvider;

  public WebSocketManager_Factory(Provider<OkHttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public WebSocketManager get() {
    return newInstance(clientProvider.get());
  }

  public static WebSocketManager_Factory create(Provider<OkHttpClient> clientProvider) {
    return new WebSocketManager_Factory(clientProvider);
  }

  public static WebSocketManager newInstance(OkHttpClient client) {
    return new WebSocketManager(client);
  }
}
