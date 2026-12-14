package com.iloq.lock.communication.sdk.a.e.b.a;

import android.nfc.FormatException;
import android.nfc.tech.NfcA;
import java.io.IOException;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: loaded from: classes15.dex */
public final class readNfcDeviceInfo {
    public byte[] IloqLockCommunicationSdkApi;
    public NfcA IloqLockCommunicationSdkInitializerKt;
    public byte[] readNfcDeviceInfo;

    public final byte[] openLock(byte b2) throws IOException, FormatException {
        byte[] bArr = {ISO7816.INS_DECREASE, b2};
        this.readNfcDeviceInfo = bArr;
        byte[] bArrTransceive = this.IloqLockCommunicationSdkInitializerKt.transceive(bArr);
        this.IloqLockCommunicationSdkApi = bArrTransceive;
        return bArrTransceive;
    }
}
