package com.bugsnag.android.performance;

import java.util.Collection;

/* JADX INFO: compiled from: HasAttributes.kt */
/* JADX INFO: loaded from: classes27.dex */
public interface HasAttributes {
    void setAttribute(int i2, String str);

    void setAttribute(long j2, String str);

    void setAttribute(String str, double d2);

    void setAttribute(String str, String str2);

    void setAttribute(String str, Collection<? extends Object> collection);

    void setAttribute(String str, boolean z2);
}
