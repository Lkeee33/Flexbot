package org.kotlincrypto.bitops.endian.internal;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: -EndianUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class Lo {
    public final int lo;

    public /* synthetic */ Lo(int i2) {
        this.lo = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Lo m23238boximpl(int i2) {
        return new Lo(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m23239constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23240equalsimpl(int i2, Object obj) {
        return (obj instanceof Lo) && i2 == ((Lo) obj).lo;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23241equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23242hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23243toStringimpl(int i2) {
        return ArcMode$$ExternalSyntheticOutline0.m(')', i2, "Lo(lo=");
    }

    public final boolean equals(Object obj) {
        return m23240equalsimpl(this.lo, obj);
    }

    public final int hashCode() {
        return m23242hashCodeimpl(this.lo);
    }

    public final String toString() {
        return m23243toStringimpl(this.lo);
    }
}
