package com.bugsnag.android.performance.internal;

import com.bugsnag.android.performance.BugsnagName;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ObjectNames.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/ObjectNames;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ObjectNames {
    public final ConcurrentHashMap<Class<?>, String> cache = new ConcurrentHashMap<>();

    public final String get(Object obj) {
        String simpleName;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Class<?> cls = obj.getClass();
        ConcurrentHashMap<Class<?>, String> concurrentHashMap = this.cache;
        String str = concurrentHashMap.get(cls);
        if (str != null) {
            return str;
        }
        BugsnagName bugsnagName = (BugsnagName) cls.getAnnotation(BugsnagName.class);
        if (bugsnagName == null || (simpleName = bugsnagName.value()) == null) {
            simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "objClass.simpleName");
        }
        String strPutIfAbsent = concurrentHashMap.putIfAbsent(cls, simpleName);
        return strPutIfAbsent == null ? simpleName : strPutIfAbsent;
    }
}
