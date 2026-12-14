package com.bugsnag.android.performance.internal;

import android.app.Activity;
import androidx.annotation.RestrictTo;
import com.bugsnag.android.performance.DoNotAutoInstrument;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AutoInstrumentationCache.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/AutoInstrumentationCache;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AutoInstrumentationCache {
    public final HashMap<Class<? extends Activity>, Boolean> appStartActivitiesCache = new HashMap<>();
    public final HashMap<Class<?>, Boolean> autoInstrumentCache = new HashMap<>();

    public final boolean isInstrumentationEnabled(Class<?> jclass) {
        Intrinsics.checkNotNullParameter(jclass, "jclass");
        HashMap<Class<?>, Boolean> map = this.autoInstrumentCache;
        Boolean boolValueOf = map.get(jclass);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(!jclass.isAnnotationPresent(DoNotAutoInstrument.class));
            map.put(jclass, boolValueOf);
        }
        return boolValueOf.booleanValue();
    }
}
