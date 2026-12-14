package org.kotlincrypto.core.digest.internal;

import java.util.Arrays;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: -Buffer.kt */
/* JADX INFO: loaded from: classes21.dex */
@JvmInline
public final class Buffer {
    public final byte[] value;

    public /* synthetic */ Buffer(byte[] bArr) {
        this.value = bArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Buffer m23244boximpl(byte[] bArr) {
        return new Buffer(bArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static byte[] m23245constructorimpl(byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return value;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m23246equalsimpl(byte[] bArr, Object obj) {
        return (obj instanceof Buffer) && Intrinsics.areEqual(bArr, ((Buffer) obj).value);
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m23247equalsimpl0(byte[] bArr, byte[] bArr2) {
        return Intrinsics.areEqual(bArr, bArr2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m23248hashCodeimpl(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m23249toStringimpl(byte[] bArr) {
        return "Buffer(value=" + Arrays.toString(bArr) + ')';
    }

    public final boolean equals(Object obj) {
        return m23246equalsimpl(this.value, obj);
    }

    public final int hashCode() {
        return m23248hashCodeimpl(this.value);
    }

    public final String toString() {
        return m23249toStringimpl(this.value);
    }
}
