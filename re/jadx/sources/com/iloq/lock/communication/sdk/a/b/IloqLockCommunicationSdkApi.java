package com.iloq.lock.communication.sdk.a.b;

import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes15.dex */
public final class IloqLockCommunicationSdkApi {
    public static final long getNfcDeviceType(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "");
        if ((bArr.length == 0) || bArr.length > 8) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(bArr.length, "Bytes conversion to unsigned long failed. The length must be 1..8, was ").toString());
        }
        long j2 = 0;
        for (byte b2 : bArr) {
            j2 = (j2 << 8) | (((long) b2) & 255);
        }
        return j2;
    }
}
