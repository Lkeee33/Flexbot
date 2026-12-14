package com.amazon.bivis.middleware.utils;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* JADX INFO: compiled from: MiddlewareRemoteFeatureProvider.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/amazon/bivis/middleware/utils/NoOpRemoteFeatureProvider;", "Lcom/amazon/bivis/middleware/utils/MiddlewareRemoteFeatureProvider;", "<init>", "()V", "getAdditionalApkSignatureDigests", "", "", "getAdditionalTrustedRootCertDigests", "BivisAndroidMiddleware_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NoOpRemoteFeatureProvider implements MiddlewareRemoteFeatureProvider {
    @Override // com.amazon.bivis.middleware.utils.MiddlewareRemoteFeatureProvider
    public List<String> getAdditionalApkSignatureDigests() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.amazon.bivis.middleware.utils.MiddlewareRemoteFeatureProvider
    public List<String> getAdditionalTrustedRootCertDigests() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
