package com.iloq.lock.communication.sdk.a.e.b.a;

import android.nfc.FormatException;
import android.nfc.Tag;
import android.nfc.tech.NfcA;
import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes15.dex */
public final class e1 extends openLock {
    public boolean KeyData = false;
    public final Object getKeyId = new Object();
    public final readNfcDeviceInfo readNfcDeviceInfo;

    public enum IloqLockCommunicationSdkApi {
        Session((byte) -20),
        Configuration((byte) -24),
        SRAM_Begin((byte) -16),
        User_memory_Begin((byte) 4),
        UID((byte) 0);

        byte openLock;

        IloqLockCommunicationSdkApi(byte b2) {
            this.openLock = b2;
        }
    }

    public e1(Tag tag) throws IOException {
        readNfcDeviceInfo readnfcdeviceinfo = new readNfcDeviceInfo();
        NfcA nfcA = NfcA.get(tag);
        readnfcdeviceinfo.IloqLockCommunicationSdkInitializerKt = nfcA;
        nfcA.setTimeout(20);
        this.readNfcDeviceInfo = readnfcdeviceinfo;
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final Boolean IloqLockCommunicationSdkApi() throws IOException, FormatException {
        readNfcDeviceInfo readnfcdeviceinfo = this.readNfcDeviceInfo;
        readnfcdeviceinfo.getClass();
        openLock.readNfcDeviceInfo readnfcdeviceinfo2 = openLock.readNfcDeviceInfo.NC_REG;
        IloqLockCommunicationSdkApi iloqLockCommunicationSdkApi = IloqLockCommunicationSdkApi.Session;
        byte b2 = readnfcdeviceinfo.openLock(iloqLockCommunicationSdkApi.openLock)[readnfcdeviceinfo2.e1];
        byte b3 = openLock.EnumC0637openLock.PTHRU_ON_OFF.getNfcDeviceType;
        byte b4 = openLock.EnumC0637openLock.PTHRU_DIR.getNfcDeviceType;
        if ((b3 & b2) == 0 || (b2 & b4) == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf((readnfcdeviceinfo.openLock(iloqLockCommunicationSdkApi.openLock)[openLock.readNfcDeviceInfo.NS_REG.e1] & openLock.getNfcDeviceType.RF_LOCKED.openLock) != 0);
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final void IloqLockCommunicationSdkApi(byte[] bArr) throws IOException, FormatException {
        readNfcDeviceInfo readnfcdeviceinfo = this.readNfcDeviceInfo;
        readnfcdeviceinfo.getClass();
        byte b2 = IloqLockCommunicationSdkApi.SRAM_Begin.openLock;
        readnfcdeviceinfo.IloqLockCommunicationSdkApi = new byte[0];
        byte[] bArr2 = new byte[bArr.length + 3];
        readnfcdeviceinfo.readNfcDeviceInfo = bArr2;
        bArr2[0] = -90;
        bArr2[1] = b2;
        bArr2[2] = (byte) (b2 + 15);
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        NfcA nfcA = readnfcdeviceinfo.IloqLockCommunicationSdkInitializerKt;
        nfcA.setTimeout(500);
        nfcA.transceive(readnfcdeviceinfo.readNfcDeviceInfo);
        nfcA.setTimeout(20);
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final void e1(int i2) throws TimeoutException, IOException, FormatException {
        this.readNfcDeviceInfo.getClass();
        this.KeyData = false;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.iloq.lock.communication.sdk.a.e.b.a.e1.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                synchronized (e1.this.getKeyId) {
                    e1.this.KeyData = true;
                }
            }
        }, i2);
        do {
            openLock.readNfcDeviceInfo readnfcdeviceinfo = openLock.readNfcDeviceInfo.NS_REG;
            this.readNfcDeviceInfo.getClass();
            byte b2 = this.readNfcDeviceInfo.openLock(IloqLockCommunicationSdkApi.Session.openLock)[readnfcdeviceinfo.e1];
            byte b3 = openLock.getNfcDeviceType.SRAM_I2C_READY.openLock;
            if ((b2 & b3) != b3) {
                timer.cancel();
                synchronized (this.getKeyId) {
                    this.KeyData = true;
                }
                return;
            }
        } while (!this.KeyData);
        throw new TimeoutException("waitforI2Cread had a Timout");
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final byte[] e1() throws IOException, FormatException {
        readNfcDeviceInfo readnfcdeviceinfo = this.readNfcDeviceInfo;
        readnfcdeviceinfo.getClass();
        readnfcdeviceinfo.readNfcDeviceInfo = new byte[]{58, -16, -1};
        NfcA nfcA = readnfcdeviceinfo.IloqLockCommunicationSdkInitializerKt;
        nfcA.setTimeout(500);
        readnfcdeviceinfo.IloqLockCommunicationSdkApi = nfcA.transceive(readnfcdeviceinfo.readNfcDeviceInfo);
        nfcA.setTimeout(20);
        return readnfcdeviceinfo.IloqLockCommunicationSdkApi;
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final void getNfcDeviceType(int i2) throws TimeoutException, IOException, FormatException {
        this.readNfcDeviceInfo.getClass();
        this.KeyData = false;
        Timer timer = new Timer();
        timer.schedule(new TimerTask() { // from class: com.iloq.lock.communication.sdk.a.e.b.a.e1.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                synchronized (e1.this.getKeyId) {
                    e1.this.KeyData = true;
                }
            }
        }, i2);
        while (true) {
            openLock.readNfcDeviceInfo readnfcdeviceinfo = openLock.readNfcDeviceInfo.NS_REG;
            this.readNfcDeviceInfo.getClass();
            if ((this.readNfcDeviceInfo.openLock(IloqLockCommunicationSdkApi.Session.openLock)[readnfcdeviceinfo.e1] & openLock.getNfcDeviceType.SRAM_RF_READY.openLock) != 0) {
                timer.cancel();
                synchronized (this.getKeyId) {
                    this.KeyData = true;
                }
                return;
            }
            synchronized (this.getKeyId) {
                try {
                    if (this.KeyData) {
                        throw new TimeoutException("waitforI2Cwrite had a Timout");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.iloq.lock.communication.sdk.a.e.b.a.openLock
    public final void openLock() throws IOException {
        this.readNfcDeviceInfo.IloqLockCommunicationSdkInitializerKt.connect();
    }
}
