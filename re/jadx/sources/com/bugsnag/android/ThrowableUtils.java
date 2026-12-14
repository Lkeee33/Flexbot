package com.bugsnag.android;

import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ThrowableExtensions.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class ThrowableUtils {
    private static final int MAX_CAUSE_COUNT = 100;

    public static final boolean anyCauseMatches(Throwable th, Function1<? super Throwable, Boolean> function1) {
        Throwable cause = th;
        boolean z2 = false;
        for (int i2 = 0; th != null && i2 < 100; i2++) {
            if (function1.invoke(th).booleanValue()) {
                return true;
            }
            th = th.getCause();
            if (z2) {
                cause = cause != null ? cause.getCause() : null;
                if (th == cause) {
                    return false;
                }
            }
            z2 = !z2;
        }
        return false;
    }

    public static final List<Throwable> safeUnrollCauses(Throwable th) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (th != null && linkedHashSet.add(th)) {
            th = th.getCause();
        }
        return CollectionsKt___CollectionsKt.toList(linkedHashSet);
    }
}
