package com.amazon.rabbit.android.lse;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.shared.deeplinking.DeeplinkManagerKt;
import com.amazon.texmexconfig.models.Constants;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: LseAPIFailureDetector.kt */
/* JADX INFO: loaded from: classes28.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\fJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0017\u001a\u00020\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\n\u001a&\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f \r*\u0012\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f\u0018\u00010\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/lse/LseAPIFailureDetector;", "", "<init>", "()V", "criticalEndpoints", "", "", "failures", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/atomic/AtomicInteger;", DeeplinkManagerKt.VALID_HOST, "", "Lcom/amazon/rabbit/android/lse/LSEFailureDetectionCallback;", "kotlin.jvm.PlatformType", "", "addFailureDetectionCallback", "", DeeplinkManagerKt.QUERY_PARAM_CALLBACK, "removeFailureDetectionCallback", "isCriticalEndpoint", Constants.TEXMEX_ENDPOINT_KEY_PREFIX, "recordFailure", "", AttestationMetricValue.FLOW_RESET, "Companion", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
@Singleton
public final class LseAPIFailureDetector {
    private static final int LSE_FAILURE_THRESHOLD = 5;
    public static final int $stable = 8;
    private final List<String> criticalEndpoints = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/authenticated/session", "/scheduledAssignments"});
    private final ConcurrentHashMap<String, AtomicInteger> failures = new ConcurrentHashMap<>();
    private final Set<LSEFailureDetectionCallback> callbacks = Collections.synchronizedSet(new LinkedHashSet());

    @Inject
    public LseAPIFailureDetector() {
    }

    public final boolean addFailureDetectionCallback(LSEFailureDetectionCallback callback) {
        boolean zAdd;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            zAdd = this.callbacks.add(callback);
        }
        return zAdd;
    }

    public final boolean isCriticalEndpoint(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        List<String> list = this.criticalEndpoints;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsKt.contains$default((CharSequence) endpoint, (CharSequence) it.next(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final void recordFailure(String endpoint) {
        AtomicInteger atomicIntegerPutIfAbsent;
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = this.failures;
        AtomicInteger atomicInteger = concurrentHashMap.get(endpoint);
        if (atomicInteger == null && (atomicIntegerPutIfAbsent = concurrentHashMap.putIfAbsent(endpoint, (atomicInteger = new AtomicInteger(0)))) != null) {
            atomicInteger = atomicIntegerPutIfAbsent;
        }
        atomicInteger.incrementAndGet();
        ConcurrentHashMap<String, AtomicInteger> concurrentHashMap2 = this.failures;
        if (concurrentHashMap2.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, AtomicInteger>> it = concurrentHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().get() >= 5) {
                Set<LSEFailureDetectionCallback> callbacks = this.callbacks;
                Intrinsics.checkNotNullExpressionValue(callbacks, "callbacks");
                Iterator<T> it2 = callbacks.iterator();
                while (it2.hasNext()) {
                    ((LSEFailureDetectionCallback) it2.next()).onFailureDetected();
                }
                reset();
                return;
            }
        }
    }

    public final boolean removeFailureDetectionCallback(LSEFailureDetectionCallback callback) {
        boolean zRemove;
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this) {
            zRemove = this.callbacks.remove(callback);
        }
        return zRemove;
    }

    public final void reset() {
        this.failures.clear();
    }
}
