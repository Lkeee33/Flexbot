package io.ktor.utils.io.core.internal;

import androidx.compose.animation.core.ArcMode$$ExternalSyntheticOutline0;
import kotlin.UShort;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: EncodeResult.kt */
/* JADX INFO: loaded from: classes19.dex */
@JvmInline
public final class EncodeResult {
    public final int value;

    public /* synthetic */ EncodeResult(int i2) {
        this.value = i2;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ EncodeResult m21519boximpl(int i2) {
        return new EncodeResult(i2);
    }

    /* JADX INFO: renamed from: component1-Mh2AYeg, reason: not valid java name */
    public static final short m21520component1Mh2AYeg(int i2) {
        return m21527getCharactersMh2AYeg(i2);
    }

    /* JADX INFO: renamed from: component2-Mh2AYeg, reason: not valid java name */
    public static final short m21521component2Mh2AYeg(int i2) {
        return m21526getBytesMh2AYeg(i2);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m21522constructorimpl(int i2) {
        return i2;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m21523constructorimpl(short s2, short s3) {
        return m21522constructorimpl(((s2 & 65535) << 16) | (s3 & 65535));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m21524equalsimpl(int i2, Object obj) {
        return (obj instanceof EncodeResult) && i2 == ((EncodeResult) obj).value;
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m21525equalsimpl0(int i2, int i3) {
        return i2 == i3;
    }

    /* JADX INFO: renamed from: getBytes-Mh2AYeg, reason: not valid java name */
    public static final short m21526getBytesMh2AYeg(int i2) {
        return UShort.m21768constructorimpl((short) (i2 & 65535));
    }

    /* JADX INFO: renamed from: getCharacters-Mh2AYeg, reason: not valid java name */
    public static final short m21527getCharactersMh2AYeg(int i2) {
        return UShort.m21768constructorimpl((short) (i2 >>> 16));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m21528hashCodeimpl(int i2) {
        return Integer.hashCode(i2);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m21529toStringimpl(int i2) {
        return ArcMode$$ExternalSyntheticOutline0.m(')', i2, "EncodeResult(value=");
    }

    public final boolean equals(Object obj) {
        return m21524equalsimpl(this.value, obj);
    }

    public final int hashCode() {
        return m21528hashCodeimpl(this.value);
    }

    public final String toString() {
        return m21529toStringimpl(this.value);
    }
}
