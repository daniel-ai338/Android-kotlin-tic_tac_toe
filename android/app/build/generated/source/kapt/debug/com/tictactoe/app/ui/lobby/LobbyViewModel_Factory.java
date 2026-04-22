package com.tictactoe.app.ui.lobby;

import com.tictactoe.app.data.remote.ApiService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class LobbyViewModel_Factory implements Factory<LobbyViewModel> {
  private final Provider<ApiService> apiProvider;

  public LobbyViewModel_Factory(Provider<ApiService> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public LobbyViewModel get() {
    return newInstance(apiProvider.get());
  }

  public static LobbyViewModel_Factory create(Provider<ApiService> apiProvider) {
    return new LobbyViewModel_Factory(apiProvider);
  }

  public static LobbyViewModel newInstance(ApiService api) {
    return new LobbyViewModel(api);
  }
}
