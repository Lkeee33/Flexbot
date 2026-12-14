package com.bugsnag.android.performance.internal;

import androidx.annotation.RestrictTo;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Attributes.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/bugsnag/android/performance/internal/Attributes;", "", "<init>", "()V", "bugsnag-android-performance-impl_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class Attributes {
    public final LinkedHashMap content = new LinkedHashMap();

    public final boolean contains(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.content.containsKey(name);
    }

    public final void set(long j2, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.content.put(name, Long.valueOf(j2));
    }

    public final void set(String name, double d2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.content.put(name, Double.valueOf(d2));
    }

    public final void set(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = this.content;
        if (str != null) {
            linkedHashMap.put(name, str);
        } else {
            linkedHashMap.remove(name);
        }
    }

    public final void set(String name, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.content.put(name, Boolean.valueOf(z2));
    }

    public final void set(String name, double[] dArr) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = this.content;
        if (dArr != null) {
            linkedHashMap.put(name, dArr);
        } else {
            linkedHashMap.remove(name);
        }
    }

    public final void set(String name, long[] jArr) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashMap linkedHashMap = this.content;
        if (jArr != null) {
            linkedHashMap.put(name, jArr);
        } else {
            linkedHashMap.remove(name);
        }
    }
}
