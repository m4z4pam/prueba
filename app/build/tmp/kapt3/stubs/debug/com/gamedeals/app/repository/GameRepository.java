package com.gamedeals.app.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0011"}, d2 = {"Lcom/gamedeals/app/repository/GameRepository;", "", "()V", "api", "Lcom/gamedeals/app/network/CheapSharkService;", "checkCompatibility", "Lcom/gamedeals/app/models/Game;", "game", "specs", "Lcom/gamedeals/app/models/SystemSpecs;", "getGameRequirements", "Lcom/gamedeals/app/models/GameRequirements;", "title", "", "getGames", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class GameRepository {
    @org.jetbrains.annotations.NotNull
    private final com.gamedeals.app.network.CheapSharkService api = null;
    
    public GameRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getGames(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.gamedeals.app.models.Game>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.gamedeals.app.models.Game checkCompatibility(@org.jetbrains.annotations.NotNull
    com.gamedeals.app.models.Game game, @org.jetbrains.annotations.NotNull
    com.gamedeals.app.models.SystemSpecs specs) {
        return null;
    }
    
    private final com.gamedeals.app.models.GameRequirements getGameRequirements(java.lang.String title) {
        return null;
    }
}