package com.amazon.rabbit.android.log.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedTimers.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/log/metrics/SharedTimers;", "", "<init>", "()V", "timers", "", "", "", "measure", "key", "start", "", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SharedTimers {
    public static final SharedTimers INSTANCE = new SharedTimers();
    private static final Map<String, Long> timers = new LinkedHashMap();
    public static final int $stable = 8;

    private SharedTimers() {
    }

    public final long measure(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Long l2 = timers.get(key);
        if (l2 == null) {
            return -1L;
        }
        return System.currentTimeMillis() - l2.longValue();
    }

    public final void start(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        timers.put(key, Long.valueOf(System.currentTimeMillis()));
    }
}
