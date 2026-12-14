package com.google.crypto.tink.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.subtle.Hex;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
public final class Bytes {
    public final byte[] data;

    public Bytes(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        this.data = bArr2;
        System.arraycopy(bArr, i2, bArr2, 0, i3);
    }

    public static Bytes copyFrom(byte[] bArr) {
        if (bArr != null) {
            return copyFrom(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public static Bytes copyFrom(byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            return new Bytes(bArr, i2, i3);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Bytes) {
            return Arrays.equals(((Bytes) obj).data, this.data);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.data);
    }

    public final String toString() {
        return "Bytes(" + Hex.encode(this.data) + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
