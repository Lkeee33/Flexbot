package com.amazon.geospatial.poi;

import com.amazon.geo.mapsv2.auth.AuthenticationProvider;
import com.amazon.lmmaps.poisearch.AuthTokenProvider;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PoiLoaderBuilder.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/amazon/geospatial/poi/AuthTokenProviderAdapter;", "Lcom/amazon/lmmaps/poisearch/AuthTokenProvider;", "delegate", "Lcom/amazon/geo/mapsv2/auth/AuthenticationProvider;", "<init>", "(Lcom/amazon/geo/mapsv2/auth/AuthenticationProvider;)V", "getAuthToken", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GeospatialAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
final class AuthTokenProviderAdapter implements AuthTokenProvider {
    private final AuthenticationProvider delegate;

    public AuthTokenProviderAdapter(AuthenticationProvider delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.amazon.lmmaps.poisearch.AuthTokenProvider
    public Object getAuthToken(Continuation<? super String> continuation) {
        return this.delegate.getAuthenticatedToken(continuation);
    }
}
