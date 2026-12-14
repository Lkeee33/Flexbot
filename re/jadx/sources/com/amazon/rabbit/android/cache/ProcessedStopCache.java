package com.amazon.rabbit.android.cache;

import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProcessedStopCache.kt */
/* JADX INFO: loaded from: classes28.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\u000e\u001a\u00020\nRN\u0010\u0004\u001aB\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b \u0007* \u0012\f\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u0007*\u0004\u0018\u00010\b0\b\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/android/cache/ProcessedStopCache;", "", "<init>", "()V", "processedStops", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "", "kotlin.jvm.PlatformType", "", "add", "", "stopKey", "contains", "remove", "clear", "RabbitAdaptiveGuardrails-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ProcessedStopCache {
    private final ConcurrentHashMap.KeySetView<String, Boolean> processedStops = ConcurrentHashMap.newKeySet();

    @Inject
    public ProcessedStopCache() {
    }

    public final void add(String stopKey) {
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        this.processedStops.add(stopKey);
    }

    public final void clear() {
        this.processedStops.clear();
    }

    public final boolean contains(String stopKey) {
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        return this.processedStops.contains(stopKey);
    }

    public final boolean remove(String stopKey) {
        Intrinsics.checkNotNullParameter(stopKey, "stopKey");
        return this.processedStops.remove(stopKey);
    }
}
