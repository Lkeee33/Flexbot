package com.google.android.play.integrity.internal;

import org.apache.commons.math3.geometry.VectorFormat;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.2.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3304b;

    public e(int i2, long j2) {
        this.f3303a = i2;
        this.f3304b = j2;
    }

    @Override // com.google.android.play.integrity.internal.f
    public final int a() {
        return this.f3303a;
    }

    @Override // com.google.android.play.integrity.internal.f
    public final long b() {
        return this.f3304b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3303a == fVar.a() && this.f3304b == fVar.b();
    }

    public final int hashCode() {
        int i2 = this.f3303a ^ 1000003;
        long j2 = this.f3304b;
        return ((int) ((j2 >>> 32) ^ j2)) ^ (i2 * 1000003);
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.f3303a + ", eventTimestamp=" + this.f3304b + VectorFormat.DEFAULT_SUFFIX;
    }
}
