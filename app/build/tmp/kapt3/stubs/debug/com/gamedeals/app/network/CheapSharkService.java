package com.gamedeals.app.network;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J?\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\u00062\b\b\u0003\u0010\b\u001a\u00020\u00062\b\b\u0003\u0010\t\u001a\u00020\u0006H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b"}, d2 = {"Lcom/gamedeals/app/network/CheapSharkService;", "", "getDeals", "", "Lcom/gamedeals/app/models/Game;", "storeID", "", "upperPrice", "pageSize", "onSale", "(IIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CheapSharkService {
    
    @retrofit2.http.GET(value = "deals")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getDeals(@retrofit2.http.Query(value = "storeID")
    int storeID, @retrofit2.http.Query(value = "upperPrice")
    int upperPrice, @retrofit2.http.Query(value = "pageSize")
    int pageSize, @retrofit2.http.Query(value = "onSale")
    int onSale, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.gamedeals.app.models.Game>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}