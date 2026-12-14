package org.kotlincrypto.bitops.endian.internal;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: -EndianUtils.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class B0 {
    public final byte b0;

    public /* synthetic */ B0(byte b2) {
        this.b0 = b2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ B0 m23232boximpl(byte b2) {
        return new B0(b2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte m23233constructorimpl(byte b2) {
        return b2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23234equalsimpl(byte b2, Object obj) {
        return (obj instanceof B0) && b2 == ((B0) obj).b0;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23235equalsimpl0(byte b2, byte b3) {
        return b2 == b3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23236hashCodeimpl(byte b2) {
        return Byte.hashCode(b2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23237toStringimpl(byte b2) {
        return ArcMode$$ExternalSyntheticOutline0.m(')', b2, "B0(b0=");
    }

    public final boolean equals(Object obj) {
        return m23234equalsimpl(this.b0, obj);
    }

    public final int hashCode() {
        return m23236hashCodeimpl(this.b0);
    }

    public final String toString() {
        return m23237toStringimpl(this.b0);
    }
}
