package com.apollographql.apollo3.api;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.apollographql.apollo3.api.-AdapterContext, reason: invalid class name */
/* JADX INFO: compiled from: AdapterContext.kt */
/* JADX INFO: loaded from: classes26.dex */
public final class AdapterContext {
    public static final CustomScalarAdapters withDeferredFragmentIds(CustomScalarAdapters customScalarAdapters, Set<DeferredFragmentIdentifier> deferredFragmentIds) {
        Intrinsics.checkNotNullParameter(customScalarAdapters, "<this>");
        Intrinsics.checkNotNullParameter(deferredFragmentIds, "deferredFragmentIds");
        CustomScalarAdapters.Builder builderNewBuilder = customScalarAdapters.newBuilder();
        C2873AdapterContext.Builder builderNewBuilder2 = customScalarAdapters.adapterContext.newBuilder();
        builderNewBuilder2.mergedDeferredFragmentIds = deferredFragmentIds;
        C2873AdapterContext adapterContext = builderNewBuilder2.build();
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        builderNewBuilder.adapterContext = adapterContext;
        return builderNewBuilder.build();
    }
}
