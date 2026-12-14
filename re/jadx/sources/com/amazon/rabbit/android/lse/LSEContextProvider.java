package com.amazon.rabbit.android.lse;

import kotlin.Metadata;

/* JADX INFO: compiled from: LSEContextProvider.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH&¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/lse/LSEContextProvider;", "Lcom/amazon/rabbit/android/lse/LSEModeStateProvider;", "Lcom/amazon/rabbit/android/lse/LSERouteLifecycleObserver;", "Lcom/amazon/rabbit/android/lse/LSEMetricsLogger;", "Lcom/amazon/rabbit/android/lse/LSEModeRefreshData;", "init", "", "source", "Lcom/amazon/rabbit/android/lse/LSERefreshSource;", "evaluateLSEMode", "bypassThrottle", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LSEContextProvider extends LSEModeStateProvider, LSERouteLifecycleObserver, LSEMetricsLogger, LSEModeRefreshData {

    /* JADX INFO: compiled from: LSEContextProvider.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void evaluateLSEMode$default(LSEContextProvider lSEContextProvider, LSERefreshSource lSERefreshSource, boolean z2, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateLSEMode");
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        lSEContextProvider.evaluateLSEMode(lSERefreshSource, z2);
    }

    void evaluateLSEMode(LSERefreshSource source, boolean bypassThrottle);

    void init(LSERefreshSource source);
}
