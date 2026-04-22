package com.tictactoe.app.ui.game;

import com.tictactoe.app.data.local.TokenDataStore;
import com.tictactoe.app.data.remote.WebSocketManager;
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
public final class GameViewModel_Factory implements Factory<GameViewModel> {
  private final Provider<WebSocketManager> wsManagerProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  public GameViewModel_Factory(Provider<WebSocketManager> wsManagerProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    this.wsManagerProvider = wsManagerProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
  }

  @Override
  public GameViewModel get() {
    return newInstance(wsManagerProvider.get(), tokenDataStoreProvider.get());
  }

  public static GameViewModel_Factory create(Provider<WebSocketManager> wsManagerProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    return new GameViewModel_Factory(wsManagerProvider, tokenDataStoreProvider);
  }

  public static GameViewModel newInstance(WebSocketManager wsManager,
      TokenDataStore tokenDataStore) {
    return new GameViewModel(wsManager, tokenDataStore);
  }
}
