package com.google.inject.internal.asm;

import io.ktor.util.date.GMTDateParser;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: renamed from: com.google.inject.internal.asm.$TypePath, reason: invalid class name */
/* JADX INFO: compiled from: TypePath.java */
/* JADX INFO: loaded from: classes15.dex */
public final class C$TypePath {
    public static final int ARRAY_ELEMENT = 0;
    public static final int INNER_TYPE = 1;
    public static final int TYPE_ARGUMENT = 3;
    public static final int WILDCARD_BOUND = 2;
    public final byte[] typePathContainer;
    public final int typePathOffset;

    public C$TypePath(byte[] bArr, int i2) {
        this.typePathContainer = bArr;
        this.typePathOffset = i2;
    }

    public static C$TypePath fromString(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        int length = str.length();
        C$ByteVector c$ByteVector = new C$ByteVector();
        c$ByteVector.data = new byte[length];
        c$ByteVector.putByte(0);
        int i2 = 0;
        while (i2 < length) {
            int i3 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt == '[') {
                c$ByteVector.put11(0, 0);
            } else if (cCharAt == '.') {
                c$ByteVector.put11(1, 0);
            } else if (cCharAt == '*') {
                c$ByteVector.put11(2, 0);
            } else {
                if (cCharAt < '0' || cCharAt > '9') {
                    throw new IllegalArgumentException();
                }
                int i4 = cCharAt - '0';
                while (i3 < length) {
                    int i5 = i3 + 1;
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                        if (cCharAt2 != ';') {
                            throw new IllegalArgumentException();
                        }
                        i3 = i5;
                        break;
                    }
                    i4 = ((i4 * 10) + cCharAt2) - 48;
                    i3 = i5;
                }
                c$ByteVector.put11(3, i4);
            }
            i2 = i3;
        }
        byte[] bArr = c$ByteVector.data;
        bArr[0] = (byte) (c$ByteVector.length / 2);
        return new C$TypePath(bArr, 0);
    }

    public static void put(C$TypePath c$TypePath, C$ByteVector c$ByteVector) {
        if (c$TypePath == null) {
            c$ByteVector.putByte(0);
            return;
        }
        byte[] bArr = c$TypePath.typePathContainer;
        int i2 = c$TypePath.typePathOffset;
        int i3 = (bArr[i2] * 2) + 1;
        if (c$ByteVector.length + i3 > c$ByteVector.data.length) {
            c$ByteVector.enlarge(i3);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i2, c$ByteVector.data, c$ByteVector.length, i3);
        }
        c$ByteVector.length += i3;
    }

    public final String toString() {
        byte[] bArr = this.typePathContainer;
        int i2 = this.typePathOffset;
        byte b2 = bArr[i2];
        StringBuilder sb = new StringBuilder(b2 * 2);
        for (int i3 = 0; i3 < b2; i3++) {
            int i4 = i3 * 2;
            byte b3 = bArr[i4 + i2 + 1];
            if (b3 == 0) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
            } else if (b3 == 1) {
                sb.append('.');
            } else if (b3 == 2) {
                sb.append(GMTDateParser.ANY);
            } else {
                if (b3 != 3) {
                    throw new AssertionError();
                }
                sb.append((int) bArr[i4 + i2 + 2]);
                sb.append(';');
            }
        }
        return sb.toString();
    }
}
