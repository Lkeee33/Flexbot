package com.iloq.lock.communication.sdk.a.e;

/* JADX INFO: loaded from: classes15.dex */
public final class IloqLockCommunicationSdkApi {
    private static final int[] getNfcDeviceType = {0, 1, 1, 0, 1, 0, 0, 1, 1, 0, 0, 1, 0, 1, 1, 0};

    public static int openLock(byte[] bArr) {
        int i2 = 0;
        for (byte b2 : bArr) {
            int i3 = b2 ^ (i2 & 255);
            int i4 = i3 & 255;
            int i5 = (i2 & 65535) >>> 8;
            int[] iArr = getNfcDeviceType;
            if ((iArr[i3 & 15] ^ iArr[i4 >>> 4]) == 1) {
                i5 ^= 49153;
            }
            i2 = (i5 ^ (i4 << 6)) ^ (i4 << 7);
        }
        return i2;
    }
}
