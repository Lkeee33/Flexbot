package org.jetbrains.kotlinx.multik.ndarray.data;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: Slice.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class RInt implements Indexing {
    public final int data;

    public /* synthetic */ RInt(int i2) {
        this.data = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ RInt m23184boximpl(int i2) {
        return new RInt(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m23185constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: div-NPMiDX8, reason: not valid java name */
    public static final int m23186divNPMiDX8(int i2, int i3) {
        return m23185constructorimpl(i2 / i3);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23187equalsimpl(int i2, Object obj) {
        return (obj instanceof RInt) && i2 == ((RInt) obj).data;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23188equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23189hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: minus-NPMiDX8, reason: not valid java name */
    public static final int m23190minusNPMiDX8(int i2, int i3) {
        return m23185constructorimpl(i2 - i3);
    }

    /* JADX INFO: renamed from: plus-NPMiDX8, reason: not valid java name */
    public static final int m23191plusNPMiDX8(int i2, int i3) {
        return m23185constructorimpl(i2 + i3);
    }

    /* JADX INFO: renamed from: rangeTo-6zGF8tM, reason: not valid java name */
    public static final Slice m23192rangeTo6zGF8tM(int i2, int i3) {
        return new Slice(i2, i3, 1);
    }

    /* JADX INFO: renamed from: rangeTo-impl, reason: not valid java name */
    public static final Slice m23193rangeToimpl(int i2, int i3) {
        return new Slice(i2, i3, 1);
    }

    /* JADX INFO: renamed from: times-NPMiDX8, reason: not valid java name */
    public static final int m23194timesNPMiDX8(int i2, int i3) {
        return m23185constructorimpl(i2 * i3);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23195toStringimpl(int i2) {
        return ArcMode$$ExternalSyntheticOutline0.m(')', i2, "RInt(data=");
    }

    /* JADX INFO: renamed from: until-6zGF8tM, reason: not valid java name */
    public static final Slice m23196until6zGF8tM(int i2, int i3) {
        return new Slice(i2, i3 - 1, 1);
    }

    /* JADX INFO: renamed from: until-impl, reason: not valid java name */
    public static final Slice m23197untilimpl(int i2, int i3) {
        return new Slice(i2, i3 - 1, 1);
    }

    public final boolean equals(Object obj) {
        return m23187equalsimpl(this.data, obj);
    }

    public final int hashCode() {
        return m23189hashCodeimpl(this.data);
    }

    public final String toString() {
        return m23195toStringimpl(this.data);
    }
}
