package org.jetbrains.kotlinx.multik.ndarray.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Dimensions.kt */
/* JADX INFO: loaded from: classes21.dex */
public final class DN implements Dimension {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9618d;

    public DN(int i2) {
        this.f9618d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DN.class != obj.getClass()) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.jetbrains.kotlinx.multik.ndarray.data.DN");
        return this.f9618d == ((DN) obj).f9618d;
    }

    @Override // org.jetbrains.kotlinx.multik.ndarray.data.Dimension
    public final int getD() {
        return this.f9618d;
    }

    public final int hashCode() {
        return this.f9618d * 31;
    }

    public final String toString() {
        return "dimension: " + this.f9618d;
    }
}
