package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes15.dex */
public final class ByteMatrix {
    public final byte[][] bytes;
    public final int height;
    public final int width;

    public ByteMatrix(int i2, int i3) {
        this.bytes = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, i2);
        this.width = i2;
        this.height = i3;
    }

    public final byte get(int i2, int i3) {
        return this.bytes[i3][i2];
    }

    public final void set(int i2, int i3, int i4) {
        this.bytes[i3][i2] = (byte) i4;
    }

    public final void set(int i2, int i3, boolean z2) {
        this.bytes[i3][i2] = z2 ? (byte) 1 : (byte) 0;
    }

    public final String toString() {
        int i2 = this.width;
        int i3 = this.height;
        StringBuilder sb = new StringBuilder((i2 * 2 * i3) + 2);
        for (int i4 = 0; i4 < i3; i4++) {
            for (int i5 = 0; i5 < i2; i5++) {
                byte b2 = this.bytes[i4][i5];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
