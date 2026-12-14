package com.bugsnag.android.performance.internal;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;

/* JADX INFO: compiled from: Encodings.kt */
/* JADX INFO: loaded from: classes27.dex */
public final class EncodingUtils {
    private static final int LONG_ID_STRING_LENGTH = 16;
    private static final int UUID_ID_STRING_LENGTH = 32;

    public static final StringBuilder appendHexLong(StringBuilder sb, long j2) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        sb.ensureCapacity(sb.length() + 16);
        return appendHexPair(appendHexPair(appendHexPair(appendHexPair(appendHexPair(appendHexPair(appendHexPair(appendHexPair(sb, (int) ((j2 >>> 56) & 255)), (int) ((j2 >>> 48) & 255)), (int) ((j2 >>> 40) & 255)), (int) ((j2 >>> 32) & 255)), (int) ((j2 >>> 24) & 255)), (int) ((j2 >>> 16) & 255)), (int) ((j2 >>> 8) & 255)), (int) (j2 & 255));
    }

    public static final StringBuilder appendHexPair(StringBuilder sb, int i2) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        if (i2 < 16) {
            sb.append('0');
        }
        String string = Integer.toString(i2, CharsKt__CharJVMKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        Intrinsics.checkNotNullExpressionValue(sb, "append(b.toString(16))");
        return sb;
    }

    public static final StringBuilder appendHexString(StringBuilder sb, byte[] bytes) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        sb.ensureCapacity((bytes.length * 2) + sb.length());
        for (byte b2 : bytes) {
            appendHexPair(sb, b2 & 255);
        }
        return sb;
    }

    public static final StringBuilder appendHexUUID(StringBuilder sb, UUID uuid) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        sb.ensureCapacity(sb.length() + 32);
        return appendHexLong(appendHexLong(sb, uuid.getMostSignificantBits()), uuid.getLeastSignificantBits());
    }

    public static final long parseUnsignedLong(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Long.parseUnsignedLong(str, 16);
    }

    public static final String toHexString(long j2) {
        String string = appendHexLong(new StringBuilder(16), j2).toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(LONG_ID_ST…this)\n        .toString()");
        return string;
    }

    public static final String toHexString(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<this>");
        String string = appendHexUUID(new StringBuilder(32), uuid).toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder(UUID_ID_ST…this)\n        .toString()");
        return string;
    }
}
