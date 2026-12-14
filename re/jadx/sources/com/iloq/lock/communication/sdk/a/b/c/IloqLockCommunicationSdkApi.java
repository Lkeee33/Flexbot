package com.iloq.lock.communication.sdk.a.b.c;

import com.iloq.lock.communication.sdk.a.e.e1;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes15.dex */
public final class IloqLockCommunicationSdkApi {
    private static final byte[] IloqLockCommunicationSdkApi;
    private static final IvParameterSpec readNfcDeviceInfo;
    public final Cipher IloqLockCommunicationSdkInitializerKt;
    public ByteArrayOutputStream getIloqLockCommunicationSdkInstance;
    public SecretKey getNfcDeviceType;
    private static final byte[] openLock = e1.openLock("00000000000000000000000000000000");
    private static final byte[] e1 = e1.openLock("00000000000000000000000000000087");

    static {
        byte[] bArrOpenLock = e1.openLock("00000000000000000000000000000000");
        IloqLockCommunicationSdkApi = bArrOpenLock;
        readNfcDeviceInfo = new IvParameterSpec(bArrOpenLock);
    }

    public IloqLockCommunicationSdkApi() {
        this.IloqLockCommunicationSdkInitializerKt = null;
        try {
            this.IloqLockCommunicationSdkInitializerKt = Cipher.getInstance("AES/CBC/NOPADDING");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static byte[] readNfcDeviceInfo(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length];
        byte b2 = 0;
        for (int length = bArr.length - 1; length >= 0; length--) {
            byte b3 = (byte) (bArr[length] << 1);
            bArr2[length] = b3;
            bArr2[length] = (byte) (b2 | b3);
            b2 = (bArr[length] & 128) != 0 ? (byte) 1 : (byte) 0;
        }
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[LOOP:0: B:28:0x008f->B:29:0x0091, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[LOOP:5: B:39:0x00c0->B:40:0x00c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x00db  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e5 A[LOOP:2: B:45:0x00e3->B:46:0x00e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0100 A[LOOP:3: B:49:0x00fd->B:51:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    public final byte[] getNfcDeviceType(SecretKey secretKey, byte[] bArr) throws IOException {
        byte[] nfcDeviceInfo;
        byte[] nfcDeviceInfo2;
        boolean z2;
        int i2;
        int i3;
        int length;
        byte[] bArr2;
        byte[] bArr3;
        int i4;
        byte[] bArr4;
        int i5;
        byte[] bArr5;
        byte[] bArrOpenLock;
        byte[] bArr6;
        int i6;
        byte[] bArr7;
        int i7;
        byte[] bArrOpenLock2;
        byte[] bArr8;
        byte[] bArr9;
        int i8;
        byte[] bArr10;
        int i9;
        this.getNfcDeviceType = secretKey;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        this.getIloqLockCommunicationSdkInstance = byteArrayOutputStream;
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byte[] bArrOpenLock3 = openLock(this.getNfcDeviceType, openLock);
        if ((bArrOpenLock3[0] & 128) == 0) {
            nfcDeviceInfo = readNfcDeviceInfo(bArrOpenLock3);
        } else {
            byte[] nfcDeviceInfo3 = readNfcDeviceInfo(bArrOpenLock3);
            byte[] bArr11 = e1;
            byte[] bArr12 = new byte[nfcDeviceInfo3.length];
            for (int i10 = 0; i10 < nfcDeviceInfo3.length; i10++) {
                bArr12[i10] = (byte) (nfcDeviceInfo3[i10] ^ bArr11[i10]);
            }
            nfcDeviceInfo = bArr12;
        }
        if ((nfcDeviceInfo[0] & 128) == 0) {
            nfcDeviceInfo2 = readNfcDeviceInfo(nfcDeviceInfo);
        } else {
            byte[] nfcDeviceInfo4 = readNfcDeviceInfo(nfcDeviceInfo);
            byte[] bArr13 = e1;
            byte[] bArr14 = new byte[nfcDeviceInfo4.length];
            for (int i11 = 0; i11 < nfcDeviceInfo4.length; i11++) {
                bArr14[i11] = (byte) (nfcDeviceInfo4[i11] ^ bArr13[i11]);
            }
            nfcDeviceInfo2 = bArr14;
        }
        Object[] objArr = {nfcDeviceInfo, nfcDeviceInfo2};
        byte[] bArr15 = (byte[]) objArr[0];
        byte[] bArr16 = (byte[]) objArr[1];
        byte[] byteArray = this.getIloqLockCommunicationSdkInstance.toByteArray();
        int length2 = (byteArray.length + 15) / 16;
        if (length2 != 0) {
            z2 = byteArray.length % 16 == 0;
            i2 = length2 - 1;
            i3 = i2 * 16;
            if (z2) {
                bArr10 = new byte[16];
                System.arraycopy(byteArray, i3, bArr10, 0, 16);
                bArr5 = new byte[16];
                for (i9 = 0; i9 < 16; i9++) {
                    bArr5[i9] = (byte) (bArr10[i9] ^ bArr15[i9]);
                }
            } else {
                length = byteArray.length % 16;
                bArr2 = new byte[length];
                System.arraycopy(byteArray, i3, bArr2, 0, byteArray.length % 16);
                bArr3 = new byte[16];
                for (i4 = 0; i4 < 16; i4++) {
                    if (i4 < length) {
                        bArr3[i4] = bArr2[i4];
                    } else if (i4 == length) {
                        bArr3[i4] = -128;
                    } else {
                        bArr3[i4] = 0;
                    }
                }
                bArr4 = new byte[16];
                for (i5 = 0; i5 < 16; i5++) {
                    bArr4[i5] = (byte) (bArr3[i5] ^ bArr16[i5]);
                }
                bArr5 = bArr4;
            }
            bArrOpenLock = (byte[]) openLock.clone();
            bArr6 = new byte[16];
            for (i6 = 0; i6 < i2; i6++) {
                System.arraycopy(byteArray, i6 << 4, bArr6, 0, 16);
                bArr9 = new byte[16];
                for (i8 = 0; i8 < 16; i8++) {
                    bArr9[i8] = (byte) (bArr6[i8] ^ bArrOpenLock[i8]);
                }
                bArrOpenLock = openLock(this.getNfcDeviceType, bArr9);
            }
            bArr7 = new byte[bArrOpenLock.length];
            for (i7 = 0; i7 < bArrOpenLock.length; i7++) {
                bArr7[i7] = (byte) (bArrOpenLock[i7] ^ bArr5[i7]);
            }
            bArrOpenLock2 = openLock(this.getNfcDeviceType, bArr7);
            bArr8 = new byte[16];
            if (bArrOpenLock2 != null) {
                System.arraycopy(bArrOpenLock2, 0, bArr8, 0, 16);
            }
            return bArr8;
        }
        length2 = 1;
        i2 = length2 - 1;
        i3 = i2 * 16;
        if (z2) {
            bArr10 = new byte[16];
            System.arraycopy(byteArray, i3, bArr10, 0, 16);
            bArr5 = new byte[16];
            while (i9 < 16) {
                bArr5[i9] = (byte) (bArr10[i9] ^ bArr15[i9]);
            }
        } else {
            length = byteArray.length % 16;
            bArr2 = new byte[length];
            System.arraycopy(byteArray, i3, bArr2, 0, byteArray.length % 16);
            bArr3 = new byte[16];
            while (i4 < 16) {
                if (i4 < length) {
                    bArr3[i4] = bArr2[i4];
                } else if (i4 == length) {
                    bArr3[i4] = -128;
                } else {
                    bArr3[i4] = 0;
                }
            }
            bArr4 = new byte[16];
            while (i5 < 16) {
                bArr4[i5] = (byte) (bArr3[i5] ^ bArr16[i5]);
            }
            bArr5 = bArr4;
        }
        bArrOpenLock = (byte[]) openLock.clone();
        bArr6 = new byte[16];
        while (i6 < i2) {
            System.arraycopy(byteArray, i6 << 4, bArr6, 0, 16);
            bArr9 = new byte[16];
            while (i8 < 16) {
                bArr9[i8] = (byte) (bArr6[i8] ^ bArrOpenLock[i8]);
            }
            bArrOpenLock = openLock(this.getNfcDeviceType, bArr9);
        }
        bArr7 = new byte[bArrOpenLock.length];
        while (i7 < bArrOpenLock.length) {
            bArr7[i7] = (byte) (bArrOpenLock[i7] ^ bArr5[i7]);
        }
        bArrOpenLock2 = openLock(this.getNfcDeviceType, bArr7);
        bArr8 = new byte[16];
        if (bArrOpenLock2 != null) {
            System.arraycopy(bArrOpenLock2, 0, bArr8, 0, 16);
        }
        return bArr8;
    }

    public final byte[] openLock(SecretKey secretKey, byte[] bArr) {
        Cipher cipher = this.IloqLockCommunicationSdkInitializerKt;
        try {
            cipher.init(1, secretKey, readNfcDeviceInfo);
            return cipher.doFinal(bArr);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
