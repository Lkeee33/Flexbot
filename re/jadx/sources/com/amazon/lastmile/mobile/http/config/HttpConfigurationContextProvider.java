package com.amazon.lastmile.mobile.http.config;

import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: HttpConfiguration.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/mobile/http/config/HttpConfigurationContextProvider;", "", "context", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/amazon/lastmile/mobile/http/config/TypedMap;", "getContext", "()Lkotlinx/coroutines/flow/SharedFlow;", "public_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface HttpConfigurationContextProvider {
    SharedFlow<TypedMap> getContext();
}
