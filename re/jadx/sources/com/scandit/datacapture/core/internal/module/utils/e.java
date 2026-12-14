package com.scandit.datacapture.core.internal.module.utils;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes19.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f6930b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f6931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6932d;

    public final void a(long j2, long j3) {
        Long l2 = (Long) this.f6930b.remove(new g(j2));
        if (l2 != null) {
            long jLongValue = j3 - l2.longValue();
            if (this.f6932d) {
                this.f6931c = (0.050000000000000044d * jLongValue) + (this.f6931c * 0.95d);
            } else {
                this.f6931c = jLongValue;
                this.f6932d = true;
            }
        }
    }
}
