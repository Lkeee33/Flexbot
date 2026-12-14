package com.amazon.majixplatform.util;

import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: DefaultDispatcherProvider.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/majixplatform/util/DefaultDispatcherProvider;", "Lcom/amazon/majixplatform/util/DispatcherProvider;", "<init>", "()V", "MajixAndroidPlatform_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DefaultDispatcherProvider implements DispatcherProvider {
    @Override // com.amazon.majixplatform.util.DispatcherProvider
    /* JADX INFO: renamed from: default, reason: not valid java name */
    public /* bridge */ CoroutineDispatcher mo13964default() {
        return super.mo13964default();
    }

    @Override // com.amazon.majixplatform.util.DispatcherProvider
    public /* bridge */ CoroutineDispatcher io() {
        return super.io();
    }

    @Override // com.amazon.majixplatform.util.DispatcherProvider
    public /* bridge */ CoroutineDispatcher main() {
        return super.main();
    }

    @Override // com.amazon.majixplatform.util.DispatcherProvider
    public /* bridge */ CoroutineDispatcher unconfined() {
        return super.unconfined();
    }
}
