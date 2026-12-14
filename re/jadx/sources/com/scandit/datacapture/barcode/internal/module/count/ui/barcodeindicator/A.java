package com.scandit.datacapture.barcode.internal.module.count.ui.barcodeindicator;

import androidx.media3.common.audio.DefaultGainProvider$$ExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes19.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4265b;

    public A(boolean z2, boolean z3) {
        this.f4264a = z2;
        this.f4265b = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f4264a == a2.f4264a && this.f4265b == a2.f4265b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4265b) + (Boolean.hashCode(this.f4264a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClusterLoadingStatus(isLoading=");
        sb.append(this.f4264a);
        sb.append(", animate=");
        return DefaultGainProvider$$ExternalSyntheticLambda0.m(')', sb, this.f4265b);
    }
}
