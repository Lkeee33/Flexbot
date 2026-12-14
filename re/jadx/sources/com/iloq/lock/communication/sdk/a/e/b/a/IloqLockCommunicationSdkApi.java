package com.iloq.lock.communication.sdk.a.e.b.a;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes15.dex */
public final class IloqLockCommunicationSdkApi {
    public final byte IloqLockCommunicationSdkApi;
    public final byte IloqLockCommunicationSdkInitializerKt;
    public final byte openLock;
    public final byte readNfcDeviceInfo;
    public static final IloqLockCommunicationSdkApi getNfcDeviceType = new IloqLockCommunicationSdkApi(new byte[]{0, 4, 4, 5, 1, 1, 19, 3});
    public static final IloqLockCommunicationSdkApi e1 = new IloqLockCommunicationSdkApi(new byte[]{0, 4, 4, 5, 1, 1, Ascii.NAK, 3});

    public enum getNfcDeviceType {
        NTAG_I2C_1k(888),
        NTAG_I2C_2k(1904),
        Unknown(0);

        private int readNfcDeviceInfo;

        getNfcDeviceType(int i2) {
            this.readNfcDeviceInfo = i2;
        }
    }

    public IloqLockCommunicationSdkApi(byte[] bArr) {
        this.IloqLockCommunicationSdkApi = bArr[1];
        this.openLock = bArr[2];
        this.readNfcDeviceInfo = bArr[3];
        byte b2 = bArr[4];
        byte b3 = bArr[5];
        this.IloqLockCommunicationSdkInitializerKt = bArr[6];
        byte b4 = bArr[7];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj.getClass() != IloqLockCommunicationSdkApi.class) {
            return false;
        }
        IloqLockCommunicationSdkApi iloqLockCommunicationSdkApi = (IloqLockCommunicationSdkApi) obj;
        return iloqLockCommunicationSdkApi.IloqLockCommunicationSdkApi == this.IloqLockCommunicationSdkApi && iloqLockCommunicationSdkApi.openLock == this.openLock && iloqLockCommunicationSdkApi.readNfcDeviceInfo == this.readNfcDeviceInfo && iloqLockCommunicationSdkApi.IloqLockCommunicationSdkInitializerKt == this.IloqLockCommunicationSdkInitializerKt;
    }
}
