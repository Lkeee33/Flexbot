package com.iloq.lock.communication.sdk.a.e.b.a;

import android.nfc.FormatException;
import android.nfc.Tag;
import android.nfc.tech.NfcA;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import java.io.IOException;
import java.util.concurrent.TimeoutException;
import net.sf.scuba.smartcards.ISO7816;

/* JADX INFO: loaded from: classes15.dex */
public abstract class openLock {

    public enum getNfcDeviceType {
        RF_FIELD_PRESENT((byte) 1),
        EEPROM_WR_BUSY((byte) 2),
        EEPROM_WR_ERR((byte) 4),
        SRAM_RF_READY((byte) 8),
        SRAM_I2C_READY((byte) 16),
        RF_LOCKED((byte) 32),
        I2C_LOCKED((byte) 64),
        NDEF_DATA_READ((byte) -128);

        byte openLock;

        getNfcDeviceType(byte b2) {
            this.openLock = b2;
        }
    }

    /* JADX INFO: renamed from: com.iloq.lock.communication.sdk.a.e.b.a.openLock$openLock, reason: collision with other inner class name */
    public enum EnumC0637openLock {
        PTHRU_DIR((byte) 1),
        SRAM_MIRROR_ON_OFF((byte) 2),
        FD_ON((byte) 12),
        FD_OFF(ISO7816.INS_DECREASE),
        PTHRU_ON_OFF((byte) 64),
        I2C_RST_ON_OFF((byte) -128);

        byte getNfcDeviceType;

        EnumC0637openLock(byte b2) {
            this.getNfcDeviceType = b2;
        }
    }

    public enum readNfcDeviceInfo {
        NC_REG((byte) 0),
        LAST_NDEF_PAGE((byte) 1),
        SM_REG((byte) 2),
        WDT_LS((byte) 3),
        WDT_MS((byte) 4),
        I2C_CLOCK_STR((byte) 5),
        NS_REG((byte) 6),
        FIXED((byte) 7);

        byte e1;

        readNfcDeviceInfo(byte b2) {
            this.e1 = b2;
        }
    }

    public static openLock IloqLockCommunicationSdkApi(Tag tag) throws InterruptedException, IOException {
        IloqLockCommunicationSdkApi.getNfcDeviceType getnfcdevicetype;
        NfcA nfcA = NfcA.get(tag);
        nfcA.setTimeout(20);
        if (nfcA.getTimeout() >= 50) {
            return null;
        }
        try {
            nfcA.connect();
            IloqLockCommunicationSdkApi iloqLockCommunicationSdkApi = new IloqLockCommunicationSdkApi(nfcA.transceive(new byte[]{CBORConstants.BYTE_EMPTY_STRING}));
            if (iloqLockCommunicationSdkApi.equals(IloqLockCommunicationSdkApi.getNfcDeviceType)) {
                getnfcdevicetype = IloqLockCommunicationSdkApi.getNfcDeviceType.NTAG_I2C_1k;
            } else {
                getnfcdevicetype = iloqLockCommunicationSdkApi.equals(IloqLockCommunicationSdkApi.e1) ? IloqLockCommunicationSdkApi.getNfcDeviceType.NTAG_I2C_2k : IloqLockCommunicationSdkApi.getNfcDeviceType.Unknown;
            }
            nfcA.close();
            if (getnfcdevicetype == IloqLockCommunicationSdkApi.getNfcDeviceType.NTAG_I2C_1k || getnfcdevicetype == IloqLockCommunicationSdkApi.getNfcDeviceType.NTAG_I2C_2k) {
                return new e1(tag);
            }
            return null;
        } catch (Exception unused) {
            nfcA.close();
            try {
                nfcA.connect();
                nfcA.transceive(new byte[]{-62, -1});
                nfcA.close();
                return new e1(tag);
            } catch (Exception unused2) {
                nfcA.close();
                return null;
            }
        }
    }

    public abstract Boolean IloqLockCommunicationSdkApi() throws IOException, FormatException;

    public abstract void IloqLockCommunicationSdkApi(byte[] bArr) throws IOException, FormatException;

    public abstract void e1(int i2) throws TimeoutException, IOException, FormatException;

    public abstract byte[] e1() throws IOException, FormatException;

    public abstract void getNfcDeviceType(int i2) throws TimeoutException, IOException, FormatException;

    public abstract void openLock() throws IOException;
}
