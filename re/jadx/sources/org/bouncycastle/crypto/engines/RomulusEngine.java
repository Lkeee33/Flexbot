package org.bouncycastle.crypto.engines;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import java.lang.reflect.Array;
import kotlin.io.encoding.Base64;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.RomulusDigest;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Bytes;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes5.dex */
public class RomulusEngine extends AEADBaseEngine {
    private static final int AD_BLK_LEN_HALF = 16;
    private final byte[] CNT;
    private Instance instance;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f9152k;
    private byte[] npub;
    private static final byte[] sbox_8 = {101, 76, 106, CVCAFile.CAR_TAG, 75, 99, 67, 107, 85, 117, 90, 122, 83, 115, 91, 123, 53, ISOFileInfo.SECURITY_ATTR_COMPACT, 58, ISOFileInfo.DATA_BYTES2, -119, 51, -128, 59, -107, 37, -104, ISO7816.INS_PSO, -112, 35, -103, 43, -27, -52, -24, -63, -55, ISO7816.INS_CREATE_FILE, -64, -23, -43, CBORConstants.BYTE_TRUE, ISO7816.INS_LOAD_KEY_FILE, -8, ISO7816.INS_WRITE_BINARY, -16, -39, -7, ISOFileInfo.A5, 28, -88, Ascii.DC2, Ascii.ESC, ISOFileInfo.A0, 19, -87, 5, -75, 10, -72, 3, ISO7816.INS_READ_BINARY, 11, -71, ISO7816.INS_INCREASE, -120, 60, ISOFileInfo.PROP_INFO, ISOFileInfo.ENV_TEMP_EF, ISO7816.INS_DECREASE_STAMPED, -124, Base64.padSymbol, -111, ISO7816.INS_MSE, -100, ISO7816.INS_UNBLOCK_CHV, -108, ISO7816.INS_CHANGE_CHV, -99, 45, ISOFileInfo.FCP_BYTE, 74, 108, 69, 77, ISOFileInfo.FMD_BYTE, ISO7816.INS_REHABILITATE_CHV, 109, 82, 114, 92, 124, 84, 116, 93, 125, ISOFileInfo.A1, 26, -84, Ascii.NAK, 29, -92, Ascii.DC4, -83, 2, ISO7816.INS_READ_BINARY2, 12, PSSSigner.TRAILER_IMPLICIT, 4, ISO7816.INS_READ_BINARY_STAMPED, 13, -67, -31, -56, -20, CBORConstants.BYTE_TAG_BIGFLOAT, -51, ISO7816.INS_DELETE_FILE, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, -19, -47, -15, ISO7816.INS_UPDATE_RECORD, -4, -44, CBORConstants.BYTE_FALSE, -35, -3, 54, ISOFileInfo.CHANNEL_SECURITY, 56, -126, ISOFileInfo.SECURITY_ATTR_EXP, ISO7816.INS_DECREASE, ISOFileInfo.FILE_IDENTIFIER, 57, -106, 38, -102, 40, -109, 32, -101, 41, 102, 78, 104, 65, 73, CBORConstants.BYTE_EMPTY_STRING, 64, 105, 86, 118, 88, CBORConstants.BYTE_STRING_1BYTE_LEN, 80, ISO7816.INS_MANAGE_CHANNEL, 89, CBORConstants.BYTE_STRING_2BYTE_LEN, -90, 30, -86, 17, Ascii.EM, -93, 16, -85, 6, ISO7816.INS_READ_RECORD_STAMPED, 8, -70, 0, ISO7816.INS_READ_RECORD2, 9, ByteSourceJsonBootstrapper.UTF8_BOM_2, -26, -50, -22, -62, -53, -29, -61, -21, ISO7816.INS_UPDATE_BINARY, -10, ISO7816.INS_PUT_DATA, -6, -45, -13, -37, -5, 49, ISOFileInfo.LCS_BYTE, 62, -122, -113, 55, ISOFileInfo.FCI_EXT, 63, -110, 33, -98, 46, -105, 39, CBORConstants.BYTE_ARRAY_INDEFINITE, 47, 97, 72, 110, 70, 79, 103, 71, ISOFileInfo.FCI_BYTE, 81, 113, 94, 126, 87, 119, 95, 127, -94, Ascii.CAN, -82, Ascii.SYN, Ascii.US, -89, Ascii.ETB, -81, 1, -78, 14, -66, 7, -73, 15, -65, ISO7816.INS_APPEND_RECORD, ISO7816.INS_GET_DATA, -18, -58, -49, -25, -57, ByteSourceJsonBootstrapper.UTF8_BOM_1, ISO7816.INS_WRITE_RECORD, -14, -34, -2, -41, -9, -33, -1};
    private static final byte[] TWEAKEY_P = {9, 15, 8, 13, 10, 14, 12, 11, 0, 1, 2, 3, 4, 5, 6, 7};
    private static final byte[] RC = {1, 3, 7, 15, Ascii.US, 62, Base64.padSymbol, 59, 55, 47, 30, 60, 57, 51, 39, 14, 29, 58, 53, 43, Ascii.SYN, ISO7816.INS_UNBLOCK_CHV, Ascii.CAN, ISO7816.INS_DECREASE, 33, 2, 5, 11, Ascii.ETB, 46, 28, 56, 49, 35, 6, 13, Ascii.ESC, 54, 45, 26};

    public interface Instance {
        void processBufferAAD(byte[] bArr, int i2);

        void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

        void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3);

        void processFinalAAD();

        void processFinalBlock(byte[] bArr, int i2);

        void reset();
    }

    public class RomulusM implements Instance {
        private int offset;
        private final byte[] mac_s = new byte[16];
        private final byte[] mac_CNT = new byte[7];

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final byte[] f9153s = new byte[16];
        private boolean twist = true;

        public RomulusM() {
        }

        public int ad_encryption(byte[] bArr, int i2, byte[] bArr2, byte[] bArr3, int i3, byte[] bArr4) {
            byte[] bArr5 = new byte[16];
            byte[] bArr6 = new byte[16];
            int iMin = Math.min(i3, 16);
            int i4 = i3 - iMin;
            RomulusEngine.this.pad(bArr, i2, bArr6, 16, iMin);
            Bytes.xorTo(16, bArr6, bArr2);
            int i5 = i2 + iMin;
            this.offset = i5;
            RomulusEngine.this.lfsr_gf56(bArr4);
            if (i4 == 0) {
                return i4;
            }
            int iMin2 = Math.min(i4, 16);
            int i6 = i4 - iMin2;
            RomulusEngine.this.pad(bArr, i5, bArr5, 16, iMin2);
            this.offset = i5 + iMin2;
            RomulusEngine.this.block_cipher(bArr2, bArr3, bArr5, 0, bArr4, ISO7816.INS_UNBLOCK_CHV);
            RomulusEngine.this.lfsr_gf56(bArr4);
            return i6;
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferAAD(byte[] bArr, int i2) {
            if (this.twist) {
                Bytes.xorTo(RomulusEngine.this.MAC_SIZE, bArr, i2, this.mac_s);
            } else {
                RomulusEngine romulusEngine = RomulusEngine.this;
                romulusEngine.block_cipher(this.mac_s, romulusEngine.f9152k, bArr, i2, this.mac_CNT, (byte) 40);
            }
            this.twist = !this.twist;
            RomulusEngine.this.lfsr_gf56(this.mac_CNT);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalAAD() {
            if (RomulusEngine.this.aadOperator.getLen() == 0) {
                RomulusEngine.this.lfsr_gf56(this.mac_CNT);
            } else {
                RomulusEngine romulusEngine = RomulusEngine.this;
                int i2 = romulusEngine.m_aadPos;
                if (i2 != 0) {
                    Arrays.fill(romulusEngine.m_aad, i2, romulusEngine.BlockSize - 1, (byte) 0);
                    RomulusEngine romulusEngine2 = RomulusEngine.this;
                    byte[] bArr = romulusEngine2.m_aad;
                    int i3 = romulusEngine2.BlockSize;
                    bArr[i3 - 1] = (byte) (romulusEngine2.m_aadPos & 15);
                    if (this.twist) {
                        Bytes.xorTo(i3, bArr, this.mac_s);
                    } else {
                        romulusEngine2.block_cipher(this.mac_s, romulusEngine2.f9152k, RomulusEngine.this.m_aad, 0, this.mac_CNT, (byte) 40);
                    }
                    RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                }
            }
            RomulusEngine romulusEngine3 = RomulusEngine.this;
            romulusEngine3.m_aadPos = 0;
            romulusEngine3.m_bufPos = romulusEngine3.dataOperator.getLen();
        }

        /* JADX WARN: Code duplicated, block: B:22:0x004b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d  */
        /* JADX WARN: Code duplicated, block: B:24:0x0050 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:25:0x0052  */
        /* JADX WARN: Code duplicated, block: B:28:0x005c  */
        /* JADX WARN: Code duplicated, block: B:30:0x0060  */
        /* JADX WARN: Code duplicated, block: B:31:0x0092 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:32:0x0094  */
        /* JADX WARN: Code duplicated, block: B:35:0x009d A[LOOP:0: B:34:0x009b->B:35:0x009d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
        /* JADX WARN: Code duplicated, block: B:40:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:42:0x0117 A[LOOP:1: B:41:0x0115->B:42:0x0117, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:44:0x015b  */
        /* JADX WARN: Code duplicated, block: B:47:0x0162  */
        /* JADX WARN: Code duplicated, block: B:49:0x0166  */
        /* JADX WARN: Code duplicated, block: B:50:0x019a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x019c  */
        /* JADX WARN: Code duplicated, block: B:54:0x01a5 A[LOOP:2: B:53:0x01a3->B:54:0x01a5, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:62:? A[RETURN, SYNTHETIC] */
        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalBlock(byte[] bArr, int i2) {
            byte b2;
            int i3;
            int i4;
            int i5;
            byte b3;
            RomulusEngine romulusEngine;
            int i6;
            int iAd_encryption;
            int i7;
            RomulusEngine romulusEngine2;
            int i8;
            int i9;
            int i10;
            int len = RomulusEngine.this.aadOperator.getLen();
            int len2 = RomulusEngine.this.dataOperator.getLen();
            RomulusEngine romulusEngine3 = RomulusEngine.this;
            int i11 = len2 - (romulusEngine3.forEncryption ? 0 : romulusEngine3.MAC_SIZE);
            byte[] bytes = ((AEADBaseEngine.StreamDataOperator) romulusEngine3.dataOperator).getBytes();
            int i12 = len & 31;
            int i13 = 16;
            if (i12 == 0 && len != 0) {
                i3 = 56;
            } else {
                if (i12 >= 16) {
                    if (i12 != 16) {
                        i3 = 58;
                    } else {
                        b2 = ISO7816.INS_DECREASE;
                    }
                    i4 = i11 & 31;
                    if (i4 != 0 && i11 != 0) {
                        i5 = b2 ^ 4;
                    } else {
                        if (i4 >= 16) {
                            if (i4 != 16) {
                                i5 = b2 ^ 5;
                            }
                            b3 = b2;
                            romulusEngine = RomulusEngine.this;
                            i6 = 0;
                            if (romulusEngine.forEncryption) {
                                if ((b3 & 8) == 0) {
                                    byte[] bArr2 = new byte[16];
                                    int iMin = Math.min(i11, 16);
                                    RomulusEngine.this.pad(bytes, 0, bArr2, 16, iMin);
                                    RomulusEngine romulusEngine4 = RomulusEngine.this;
                                    romulusEngine4.block_cipher(this.mac_s, romulusEngine4.f9152k, bArr2, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                                    RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                                    iAd_encryption = i11 - iMin;
                                    i10 = iMin;
                                } else {
                                    if (i11 == 0) {
                                        romulusEngine.lfsr_gf56(this.mac_CNT);
                                    }
                                    iAd_encryption = i11;
                                    i10 = 0;
                                }
                                while (iAd_encryption > 0) {
                                    this.offset = i10;
                                    iAd_encryption = ad_encryption(bytes, i10, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                                    i10 = this.offset;
                                }
                                RomulusEngine romulusEngine5 = RomulusEngine.this;
                                romulusEngine5.block_cipher(this.mac_s, romulusEngine5.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                                RomulusEngine romulusEngine6 = RomulusEngine.this;
                                romulusEngine6.g8A(this.mac_s, romulusEngine6.mac, 0);
                                i6 = i10 - i11;
                            } else {
                                System.arraycopy(bytes, i11, romulusEngine.mac, 0, romulusEngine.MAC_SIZE);
                                iAd_encryption = i11;
                            }
                            RomulusEngine romulusEngine7 = RomulusEngine.this;
                            romulusEngine7.reset_lfsr_gf56(romulusEngine7.CNT);
                            System.arraycopy(RomulusEngine.this.mac, 0, this.f9153s, 0, 16);
                            if (i11 > 0) {
                                RomulusEngine romulusEngine8 = RomulusEngine.this;
                                romulusEngine8.block_cipher(this.f9153s, romulusEngine8.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                                i9 = i2;
                                while (i11 > i13) {
                                    i11 -= 16;
                                    RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, 16);
                                    i9 += 16;
                                    i6 += 16;
                                    RomulusEngine romulusEngine9 = RomulusEngine.this;
                                    romulusEngine9.lfsr_gf56(romulusEngine9.CNT);
                                    RomulusEngine romulusEngine10 = RomulusEngine.this;
                                    romulusEngine10.block_cipher(this.f9153s, romulusEngine10.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                                    i13 = i13;
                                }
                                i7 = i13;
                                RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, i11);
                            } else {
                                i7 = 16;
                            }
                            romulusEngine2 = RomulusEngine.this;
                            if (romulusEngine2.forEncryption) {
                            }
                            if ((b3 & 8) == 0) {
                                byte[] bArr3 = new byte[i7];
                                int iMin2 = Math.min(iAd_encryption, i7);
                                iAd_encryption -= iMin2;
                                RomulusEngine.this.pad(bArr, i2, bArr3, 16, iMin2);
                                RomulusEngine romulusEngine11 = RomulusEngine.this;
                                romulusEngine11.block_cipher(this.mac_s, romulusEngine11.f9152k, bArr3, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                                RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                                i8 = i2 + iMin2;
                            } else {
                                if (i11 == 0) {
                                    romulusEngine2.lfsr_gf56(this.mac_CNT);
                                }
                                i8 = i2;
                            }
                            while (iAd_encryption > 0) {
                                this.offset = i8;
                                iAd_encryption = ad_encryption(bArr, i8, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                                i8 = this.offset;
                            }
                            RomulusEngine romulusEngine12 = RomulusEngine.this;
                            romulusEngine12.block_cipher(this.mac_s, romulusEngine12.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                            RomulusEngine romulusEngine13 = RomulusEngine.this;
                            romulusEngine13.g8A(this.mac_s, romulusEngine13.mac, 0);
                            int len3 = RomulusEngine.this.dataOperator.getLen();
                            RomulusEngine romulusEngine14 = RomulusEngine.this;
                            int i14 = romulusEngine14.MAC_SIZE;
                            System.arraycopy(bytes, len3 - i14, romulusEngine14.m_buf, 0, i14);
                            RomulusEngine.this.m_bufPos = 0;
                        }
                        i5 = b2 ^ 1;
                    }
                    b2 = (byte) i5;
                    b3 = b2;
                    romulusEngine = RomulusEngine.this;
                    i6 = 0;
                    if (romulusEngine.forEncryption) {
                        if ((b3 & 8) == 0) {
                            byte[] bArr4 = new byte[16];
                            int iMin3 = Math.min(i11, 16);
                            RomulusEngine.this.pad(bytes, 0, bArr4, 16, iMin3);
                            RomulusEngine romulusEngine15 = RomulusEngine.this;
                            romulusEngine15.block_cipher(this.mac_s, romulusEngine15.f9152k, bArr4, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                            RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                            iAd_encryption = i11 - iMin3;
                            i10 = iMin3;
                        } else {
                            if (i11 == 0) {
                                romulusEngine.lfsr_gf56(this.mac_CNT);
                            }
                            iAd_encryption = i11;
                            i10 = 0;
                        }
                        while (iAd_encryption > 0) {
                            this.offset = i10;
                            iAd_encryption = ad_encryption(bytes, i10, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                            i10 = this.offset;
                        }
                        RomulusEngine romulusEngine16 = RomulusEngine.this;
                        romulusEngine16.block_cipher(this.mac_s, romulusEngine16.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                        RomulusEngine romulusEngine17 = RomulusEngine.this;
                        romulusEngine17.g8A(this.mac_s, romulusEngine17.mac, 0);
                        i6 = i10 - i11;
                    } else {
                        System.arraycopy(bytes, i11, romulusEngine.mac, 0, romulusEngine.MAC_SIZE);
                        iAd_encryption = i11;
                    }
                    RomulusEngine romulusEngine18 = RomulusEngine.this;
                    romulusEngine18.reset_lfsr_gf56(romulusEngine18.CNT);
                    System.arraycopy(RomulusEngine.this.mac, 0, this.f9153s, 0, 16);
                    if (i11 > 0) {
                        RomulusEngine romulusEngine19 = RomulusEngine.this;
                        romulusEngine19.block_cipher(this.f9153s, romulusEngine19.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                        i9 = i2;
                        while (i11 > i13) {
                            i11 -= 16;
                            RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, 16);
                            i9 += 16;
                            i6 += 16;
                            RomulusEngine romulusEngine20 = RomulusEngine.this;
                            romulusEngine20.lfsr_gf56(romulusEngine20.CNT);
                            RomulusEngine romulusEngine110 = RomulusEngine.this;
                            romulusEngine110.block_cipher(this.f9153s, romulusEngine110.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                            i13 = i13;
                        }
                        i7 = i13;
                        RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, i11);
                    } else {
                        i7 = 16;
                    }
                    romulusEngine2 = RomulusEngine.this;
                    if (romulusEngine2.forEncryption) {
                        if ((b3 & 8) == 0) {
                            byte[] bArr5 = new byte[i7];
                            int iMin4 = Math.min(iAd_encryption, i7);
                            iAd_encryption -= iMin4;
                            RomulusEngine.this.pad(bArr, i2, bArr5, 16, iMin4);
                            RomulusEngine romulusEngine111 = RomulusEngine.this;
                            romulusEngine111.block_cipher(this.mac_s, romulusEngine111.f9152k, bArr5, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                            RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                            i8 = i2 + iMin4;
                        } else {
                            if (i11 == 0) {
                                romulusEngine2.lfsr_gf56(this.mac_CNT);
                            }
                            i8 = i2;
                        }
                        while (iAd_encryption > 0) {
                            this.offset = i8;
                            iAd_encryption = ad_encryption(bArr, i8, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                            i8 = this.offset;
                        }
                        RomulusEngine romulusEngine112 = RomulusEngine.this;
                        romulusEngine112.block_cipher(this.mac_s, romulusEngine112.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                        RomulusEngine romulusEngine113 = RomulusEngine.this;
                        romulusEngine113.g8A(this.mac_s, romulusEngine113.mac, 0);
                        int len4 = RomulusEngine.this.dataOperator.getLen();
                        RomulusEngine romulusEngine114 = RomulusEngine.this;
                        int i15 = romulusEngine114.MAC_SIZE;
                        System.arraycopy(bytes, len4 - i15, romulusEngine114.m_buf, 0, i15);
                        RomulusEngine.this.m_bufPos = 0;
                    }
                }
                i3 = 50;
            }
            b2 = (byte) i3;
            i4 = i11 & 31;
            if (i4 != 0) {
                if (i4 >= 16) {
                    i5 = b2 ^ 1;
                } else if (i4 != 16) {
                    i5 = b2 ^ 5;
                }
                b2 = (byte) i5;
            } else {
                if (i4 >= 16) {
                    i5 = b2 ^ 1;
                } else if (i4 != 16) {
                    i5 = b2 ^ 5;
                }
                b2 = (byte) i5;
            }
            b3 = b2;
            romulusEngine = RomulusEngine.this;
            i6 = 0;
            if (romulusEngine.forEncryption) {
                if ((b3 & 8) == 0) {
                    byte[] bArr6 = new byte[16];
                    int iMin5 = Math.min(i11, 16);
                    RomulusEngine.this.pad(bytes, 0, bArr6, 16, iMin5);
                    RomulusEngine romulusEngine115 = RomulusEngine.this;
                    romulusEngine115.block_cipher(this.mac_s, romulusEngine115.f9152k, bArr6, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                    RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                    iAd_encryption = i11 - iMin5;
                    i10 = iMin5;
                } else {
                    if (i11 == 0) {
                        romulusEngine.lfsr_gf56(this.mac_CNT);
                    }
                    iAd_encryption = i11;
                    i10 = 0;
                }
                while (iAd_encryption > 0) {
                    this.offset = i10;
                    iAd_encryption = ad_encryption(bytes, i10, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                    i10 = this.offset;
                }
                RomulusEngine romulusEngine116 = RomulusEngine.this;
                romulusEngine116.block_cipher(this.mac_s, romulusEngine116.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                RomulusEngine romulusEngine117 = RomulusEngine.this;
                romulusEngine117.g8A(this.mac_s, romulusEngine117.mac, 0);
                i6 = i10 - i11;
            } else {
                System.arraycopy(bytes, i11, romulusEngine.mac, 0, romulusEngine.MAC_SIZE);
                iAd_encryption = i11;
            }
            RomulusEngine romulusEngine118 = RomulusEngine.this;
            romulusEngine118.reset_lfsr_gf56(romulusEngine118.CNT);
            System.arraycopy(RomulusEngine.this.mac, 0, this.f9153s, 0, 16);
            if (i11 > 0) {
                RomulusEngine romulusEngine119 = RomulusEngine.this;
                romulusEngine119.block_cipher(this.f9153s, romulusEngine119.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                i9 = i2;
                while (i11 > i13) {
                    i11 -= 16;
                    RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, 16);
                    i9 += 16;
                    i6 += 16;
                    RomulusEngine romulusEngine21 = RomulusEngine.this;
                    romulusEngine21.lfsr_gf56(romulusEngine21.CNT);
                    RomulusEngine romulusEngine1110 = RomulusEngine.this;
                    romulusEngine1110.block_cipher(this.f9153s, romulusEngine1110.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, ISO7816.INS_CHANGE_CHV);
                    i13 = i13;
                }
                i7 = i13;
                RomulusEngine.this.rho(bytes, i6, bArr, i9, this.f9153s, i11);
            } else {
                i7 = 16;
            }
            romulusEngine2 = RomulusEngine.this;
            if (romulusEngine2.forEncryption) {
                if ((b3 & 8) == 0) {
                    byte[] bArr7 = new byte[i7];
                    int iMin6 = Math.min(iAd_encryption, i7);
                    iAd_encryption -= iMin6;
                    RomulusEngine.this.pad(bArr, i2, bArr7, 16, iMin6);
                    RomulusEngine romulusEngine1111 = RomulusEngine.this;
                    romulusEngine1111.block_cipher(this.mac_s, romulusEngine1111.f9152k, bArr7, 0, this.mac_CNT, ISO7816.INS_UNBLOCK_CHV);
                    RomulusEngine.this.lfsr_gf56(this.mac_CNT);
                    i8 = i2 + iMin6;
                } else {
                    if (i11 == 0) {
                        romulusEngine2.lfsr_gf56(this.mac_CNT);
                    }
                    i8 = i2;
                }
                while (iAd_encryption > 0) {
                    this.offset = i8;
                    iAd_encryption = ad_encryption(bArr, i8, this.mac_s, RomulusEngine.this.f9152k, iAd_encryption, this.mac_CNT);
                    i8 = this.offset;
                }
                RomulusEngine romulusEngine1112 = RomulusEngine.this;
                romulusEngine1112.block_cipher(this.mac_s, romulusEngine1112.f9152k, RomulusEngine.this.npub, 0, this.mac_CNT, b3);
                RomulusEngine romulusEngine1113 = RomulusEngine.this;
                romulusEngine1113.g8A(this.mac_s, romulusEngine1113.mac, 0);
                int len5 = RomulusEngine.this.dataOperator.getLen();
                RomulusEngine romulusEngine1114 = RomulusEngine.this;
                int i16 = romulusEngine1114.MAC_SIZE;
                System.arraycopy(bytes, len5 - i16, romulusEngine1114.m_buf, 0, i16);
                RomulusEngine.this.m_bufPos = 0;
            }
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void reset() {
            Arrays.clear(this.f9153s);
            Arrays.clear(this.mac_s);
            RomulusEngine.this.reset_lfsr_gf56(this.mac_CNT);
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.reset_lfsr_gf56(romulusEngine.CNT);
            this.twist = true;
        }
    }

    public class RomulusN implements Instance {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final byte[] f9154s = new byte[16];
        boolean twist;

        public RomulusN() {
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferAAD(byte[] bArr, int i2) {
            if (this.twist) {
                Bytes.xorTo(16, bArr, i2, this.f9154s);
            } else {
                RomulusEngine romulusEngine = RomulusEngine.this;
                romulusEngine.block_cipher(this.f9154s, romulusEngine.f9152k, bArr, i2, RomulusEngine.this.CNT, (byte) 8);
            }
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            romulusEngine2.lfsr_gf56(romulusEngine2.CNT);
            this.twist = !this.twist;
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
            RomulusEngine.this.g8A(this.f9154s, bArr2, i3);
            for (int i4 = 0; i4 < 16; i4++) {
                int i5 = i4 + i3;
                byte b2 = (byte) (bArr2[i5] ^ bArr[i4 + i2]);
                bArr2[i5] = b2;
                byte[] bArr3 = this.f9154s;
                bArr3[i4] = (byte) (b2 ^ bArr3[i4]);
            }
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.lfsr_gf56(romulusEngine.CNT);
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            romulusEngine2.block_cipher(this.f9154s, romulusEngine2.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, (byte) 4);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
            RomulusEngine.this.g8A(this.f9154s, bArr2, i3);
            for (int i4 = 0; i4 < 16; i4++) {
                byte[] bArr3 = this.f9154s;
                int i5 = i4 + i2;
                bArr3[i4] = (byte) (bArr3[i4] ^ bArr[i5]);
                int i6 = i4 + i3;
                bArr2[i6] = (byte) (bArr2[i6] ^ bArr[i5]);
            }
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.lfsr_gf56(romulusEngine.CNT);
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            romulusEngine2.block_cipher(this.f9154s, romulusEngine2.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, (byte) 4);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalAAD() {
            int i2 = RomulusEngine.this.m_aadPos;
            if (i2 != 0) {
                byte[] bArr = new byte[16];
                int iMin = Math.min(i2, 16);
                RomulusEngine romulusEngine = RomulusEngine.this;
                romulusEngine.pad(romulusEngine.m_aad, 0, bArr, 16, iMin);
                if (this.twist) {
                    Bytes.xorTo(16, bArr, this.f9154s);
                } else {
                    RomulusEngine romulusEngine2 = RomulusEngine.this;
                    romulusEngine2.block_cipher(this.f9154s, romulusEngine2.f9152k, bArr, 0, RomulusEngine.this.CNT, (byte) 8);
                }
                RomulusEngine romulusEngine3 = RomulusEngine.this;
                romulusEngine3.lfsr_gf56(romulusEngine3.CNT);
            }
            if (RomulusEngine.this.aadOperator.getLen() == 0) {
                RomulusEngine romulusEngine4 = RomulusEngine.this;
                romulusEngine4.lfsr_gf56(romulusEngine4.CNT);
                RomulusEngine romulusEngine5 = RomulusEngine.this;
                romulusEngine5.block_cipher(this.f9154s, romulusEngine5.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, (byte) 26);
            } else {
                RomulusEngine romulusEngine6 = RomulusEngine.this;
                int i3 = romulusEngine6.m_aadPos & 15;
                byte[] bArr2 = this.f9154s;
                byte[] bArr3 = romulusEngine6.f9152k;
                if (i3 != 0) {
                    romulusEngine6.block_cipher(bArr2, bArr3, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, (byte) 26);
                } else {
                    romulusEngine6.block_cipher(bArr2, bArr3, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, Ascii.CAN);
                }
            }
            RomulusEngine romulusEngine7 = RomulusEngine.this;
            romulusEngine7.reset_lfsr_gf56(romulusEngine7.CNT);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalBlock(byte[] bArr, int i2) {
            int len = RomulusEngine.this.dataOperator.getLen();
            RomulusEngine romulusEngine = RomulusEngine.this;
            if (len - (romulusEngine.forEncryption ? 0 : romulusEngine.MAC_SIZE) == 0) {
                romulusEngine.lfsr_gf56(romulusEngine.CNT);
                RomulusEngine romulusEngine2 = RomulusEngine.this;
                romulusEngine2.block_cipher(this.f9154s, romulusEngine2.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, Ascii.NAK);
            } else {
                int i3 = romulusEngine.m_bufPos;
                if (i3 != 0) {
                    int iMin = Math.min(i3, 16);
                    RomulusEngine romulusEngine3 = RomulusEngine.this;
                    romulusEngine3.rho(romulusEngine3.m_buf, 0, bArr, i2, this.f9154s, iMin);
                    RomulusEngine romulusEngine4 = RomulusEngine.this;
                    romulusEngine4.lfsr_gf56(romulusEngine4.CNT);
                    RomulusEngine romulusEngine5 = RomulusEngine.this;
                    romulusEngine5.block_cipher(this.f9154s, romulusEngine5.f9152k, RomulusEngine.this.npub, 0, RomulusEngine.this.CNT, RomulusEngine.this.m_bufPos == 16 ? Ascii.DC4 : Ascii.NAK);
                }
            }
            RomulusEngine romulusEngine6 = RomulusEngine.this;
            romulusEngine6.g8A(this.f9154s, romulusEngine6.mac, 0);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void reset() {
            Arrays.clear(this.f9154s);
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.reset_lfsr_gf56(romulusEngine.CNT);
            this.twist = true;
        }
    }

    public static class RomulusParameters {
        public static final int ROMULUS_M = 0;
        public static final int ROMULUS_N = 1;
        public static final int ROMULUS_T = 2;
        public static final RomulusParameters RomulusM = new RomulusParameters(0);
        public static final RomulusParameters RomulusN = new RomulusParameters(1);
        public static final RomulusParameters RomulusT = new RomulusParameters(2);
        private final int ord;

        public RomulusParameters(int i2) {
            this.ord = i2;
        }
    }

    public class RomulusT implements Instance {
        byte[] CNT_Z;
        byte[] LR;
        byte[] S;
        byte[] T;
        byte[] Z;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f9155g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f9156h;

        private RomulusT() {
            this.f9156h = new byte[16];
            this.f9155g = new byte[16];
            this.Z = new byte[16];
            this.CNT_Z = new byte[7];
            this.LR = new byte[32];
            this.T = new byte[16];
            this.S = new byte[16];
        }

        private void processAfterAbsorbCiphertext() {
            RomulusEngine romulusEngine = RomulusEngine.this;
            int i2 = romulusEngine.m_aadPos;
            int i3 = romulusEngine.BlockSize;
            if (i2 == i3) {
                RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, romulusEngine.m_aad, 0);
                RomulusEngine.this.m_aadPos = 0;
            } else {
                romulusEngine.m_aadPos = i3;
            }
            RomulusEngine.this.lfsr_gf56(this.CNT_Z);
        }

        private void processBuffer(byte[] bArr, int i2, byte[] bArr2, int i3) {
            System.arraycopy(RomulusEngine.this.npub, 0, this.S, 0, 16);
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.block_cipher(this.S, this.Z, this.T, 0, romulusEngine.CNT, (byte) 64);
            Bytes.xor(16, this.S, bArr, i2, bArr2, i3);
            System.arraycopy(RomulusEngine.this.npub, 0, this.S, 0, 16);
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            romulusEngine2.block_cipher(this.S, this.Z, this.T, 0, romulusEngine2.CNT, (byte) 65);
            System.arraycopy(this.S, 0, this.Z, 0, 16);
            RomulusEngine romulusEngine3 = RomulusEngine.this;
            romulusEngine3.lfsr_gf56(romulusEngine3.CNT);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferAAD(byte[] bArr, int i2) {
            RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, bArr, i2);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
            processBuffer(bArr, i2, bArr2, i3);
            RomulusEngine romulusEngine = RomulusEngine.this;
            System.arraycopy(bArr, i2, romulusEngine.m_aad, romulusEngine.m_aadPos, romulusEngine.BlockSize);
            processAfterAbsorbCiphertext();
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
            processBuffer(bArr, i2, bArr2, i3);
            RomulusEngine romulusEngine = RomulusEngine.this;
            System.arraycopy(bArr2, i3, romulusEngine.m_aad, romulusEngine.m_aadPos, romulusEngine.BlockSize);
            processAfterAbsorbCiphertext();
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalAAD() {
            RomulusEngine romulusEngine = RomulusEngine.this;
            Arrays.fill(romulusEngine.m_aad, romulusEngine.m_aadPos, romulusEngine.AADBufferSize - 1, (byte) 0);
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            int i2 = romulusEngine2.m_aadPos;
            if (i2 >= 16) {
                byte[] bArr = romulusEngine2.m_aad;
                bArr[romulusEngine2.AADBufferSize - 1] = (byte) (i2 & 15);
                RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, bArr, 0);
                RomulusEngine.this.m_aadPos = 0;
                return;
            }
            if (i2 < 0 || romulusEngine2.aadOperator.getLen() == 0) {
                return;
            }
            RomulusEngine romulusEngine3 = RomulusEngine.this;
            byte[] bArr2 = romulusEngine3.m_aad;
            int i3 = romulusEngine3.BlockSize;
            bArr2[i3 - 1] = (byte) (romulusEngine3.m_aadPos & 15);
            romulusEngine3.m_aadPos = i3;
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void processFinalBlock(byte[] bArr, int i2) {
            char c2;
            int len = RomulusEngine.this.dataOperator.getLen();
            RomulusEngine romulusEngine = RomulusEngine.this;
            int i3 = len - (romulusEngine.forEncryption ? 0 : romulusEngine.MAC_SIZE);
            int i4 = romulusEngine.m_bufPos;
            if (i4 != 0) {
                int iMin = Math.min(i4, 16);
                System.arraycopy(RomulusEngine.this.npub, 0, this.S, 0, 16);
                RomulusEngine romulusEngine2 = RomulusEngine.this;
                romulusEngine2.block_cipher(this.S, this.Z, this.T, 0, romulusEngine2.CNT, (byte) 64);
                Bytes.xor(iMin, RomulusEngine.this.m_buf, this.S, bArr, i2);
                System.arraycopy(RomulusEngine.this.npub, 0, this.S, 0, 16);
                RomulusEngine romulusEngine3 = RomulusEngine.this;
                romulusEngine3.lfsr_gf56(romulusEngine3.CNT);
                RomulusEngine romulusEngine4 = RomulusEngine.this;
                if (!romulusEngine4.forEncryption) {
                    bArr = romulusEngine4.m_buf;
                    i2 = 0;
                }
                System.arraycopy(bArr, i2, romulusEngine4.m_aad, romulusEngine4.m_aadPos, romulusEngine4.m_bufPos);
                RomulusEngine romulusEngine5 = RomulusEngine.this;
                Arrays.fill(romulusEngine5.m_aad, romulusEngine5.m_aadPos + romulusEngine5.m_bufPos, romulusEngine5.AADBufferSize - 1, (byte) 0);
                RomulusEngine romulusEngine6 = RomulusEngine.this;
                byte[] bArr2 = romulusEngine6.m_aad;
                int i5 = romulusEngine6.m_aadPos;
                bArr2[(romulusEngine6.BlockSize + i5) - 1] = (byte) (romulusEngine6.m_bufPos & 15);
                if (i5 == 0) {
                    byte[] bArr3 = romulusEngine6.npub;
                    RomulusEngine romulusEngine7 = RomulusEngine.this;
                    byte[] bArr4 = romulusEngine7.m_aad;
                    int i6 = romulusEngine7.BlockSize;
                    System.arraycopy(bArr3, 0, bArr4, i6, i6);
                    c2 = 0;
                } else {
                    c2 = 16;
                }
                RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, RomulusEngine.this.m_aad, 0);
                RomulusEngine.this.lfsr_gf56(this.CNT_Z);
            } else if (romulusEngine.m_aadPos != 0) {
                if (i3 > 0) {
                    Arrays.fill(romulusEngine.m_aad, romulusEngine.BlockSize, romulusEngine.AADBufferSize, (byte) 0);
                } else {
                    if (romulusEngine.aadOperator.getLen() != 0) {
                        byte[] bArr5 = RomulusEngine.this.npub;
                        RomulusEngine romulusEngine8 = RomulusEngine.this;
                        System.arraycopy(bArr5, 0, romulusEngine8.m_aad, romulusEngine8.m_aadPos, 16);
                        RomulusEngine.this.m_aadPos = 0;
                        c2 = 0;
                    }
                    RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, RomulusEngine.this.m_aad, 0);
                }
                c2 = 16;
                RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, RomulusEngine.this.m_aad, 0);
            } else if (i3 > 0) {
                Arrays.fill(romulusEngine.m_aad, 0, romulusEngine.BlockSize, (byte) 0);
                byte[] bArr6 = RomulusEngine.this.npub;
                RomulusEngine romulusEngine9 = RomulusEngine.this;
                byte[] bArr7 = romulusEngine9.m_aad;
                int i7 = romulusEngine9.BlockSize;
                System.arraycopy(bArr6, 0, bArr7, i7, i7);
                RomulusEngine.hirose_128_128_256(this.f9156h, this.f9155g, RomulusEngine.this.m_aad, 0);
                c2 = 0;
            } else {
                c2 = 16;
            }
            if (c2 == 16) {
                System.arraycopy(RomulusEngine.this.npub, 0, RomulusEngine.this.m_aad, 0, 16);
                System.arraycopy(RomulusEngine.this.CNT, 0, RomulusEngine.this.m_aad, 16, 7);
                Arrays.fill(RomulusEngine.this.m_aad, 23, 31, (byte) 0);
                RomulusEngine.this.m_aad[31] = Ascii.ETB;
            } else {
                System.arraycopy(this.CNT_Z, 0, RomulusEngine.this.m_aad, 0, 7);
                Arrays.fill(RomulusEngine.this.m_aad, 7, 31, (byte) 0);
                RomulusEngine.this.m_aad[31] = 7;
            }
            byte[] bArr8 = this.f9156h;
            bArr8[0] = (byte) (bArr8[0] ^ 2);
            RomulusEngine.hirose_128_128_256(bArr8, this.f9155g, RomulusEngine.this.m_aad, 0);
            System.arraycopy(this.f9156h, 0, this.LR, 0, 16);
            System.arraycopy(this.f9155g, 0, this.LR, 16, 16);
            Arrays.clear(this.CNT_Z);
            RomulusEngine romulusEngine10 = RomulusEngine.this;
            romulusEngine10.block_cipher(this.LR, romulusEngine10.f9152k, this.LR, 16, this.CNT_Z, ISO7816.INS_REHABILITATE_CHV);
            byte[] bArr9 = this.LR;
            RomulusEngine romulusEngine11 = RomulusEngine.this;
            System.arraycopy(bArr9, 0, romulusEngine11.mac, 0, romulusEngine11.MAC_SIZE);
        }

        @Override // org.bouncycastle.crypto.engines.RomulusEngine.Instance
        public void reset() {
            Arrays.clear(this.f9156h);
            Arrays.clear(this.f9155g);
            Arrays.clear(this.LR);
            Arrays.clear(this.T);
            Arrays.clear(this.S);
            Arrays.clear(this.CNT_Z);
            RomulusEngine romulusEngine = RomulusEngine.this;
            romulusEngine.reset_lfsr_gf56(romulusEngine.CNT);
            System.arraycopy(RomulusEngine.this.npub, 0, this.Z, 0, RomulusEngine.this.IV_SIZE);
            RomulusEngine romulusEngine2 = RomulusEngine.this;
            romulusEngine2.block_cipher(this.Z, romulusEngine2.f9152k, this.T, 0, this.CNT_Z, CVCAFile.CAR_TAG);
            RomulusEngine.this.reset_lfsr_gf56(this.CNT_Z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004a  */
    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
    /* JADX WARN: Code duplicated, block: B:19:0x0055  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    public RomulusEngine(RomulusParameters romulusParameters) {
        Instance romulusM;
        AEADBaseEngine.ProcessingBufferType processingBufferType;
        AEADBaseEngine.DataOperatorType dataOperatorType;
        this.AADBufferSize = 16;
        this.BlockSize = 16;
        this.MAC_SIZE = 16;
        this.IV_SIZE = 16;
        this.KEY_SIZE = 16;
        this.CNT = new byte[7];
        int i2 = romulusParameters.ord;
        if (i2 == 0) {
            this.algorithmName = "Romulus-M";
            romulusM = new RomulusM();
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    this.algorithmName = "Romulus-T";
                    this.AADBufferSize = 32;
                    romulusM = new RomulusT();
                }
                if (romulusParameters == RomulusParameters.RomulusN) {
                    processingBufferType = AEADBaseEngine.ProcessingBufferType.Buffered;
                } else {
                    processingBufferType = AEADBaseEngine.ProcessingBufferType.Immediate;
                }
                AEADBaseEngine.AADOperatorType aADOperatorType = AEADBaseEngine.AADOperatorType.Counter;
                if (romulusParameters == RomulusParameters.RomulusM) {
                    dataOperatorType = AEADBaseEngine.DataOperatorType.Stream;
                } else {
                    dataOperatorType = AEADBaseEngine.DataOperatorType.Counter;
                }
                setInnerMembers(processingBufferType, aADOperatorType, dataOperatorType);
            }
            this.algorithmName = "Romulus-N";
            romulusM = new RomulusN();
        }
        this.instance = romulusM;
        if (romulusParameters == RomulusParameters.RomulusN) {
            processingBufferType = AEADBaseEngine.ProcessingBufferType.Buffered;
        } else {
            processingBufferType = AEADBaseEngine.ProcessingBufferType.Immediate;
        }
        AEADBaseEngine.AADOperatorType aADOperatorType2 = AEADBaseEngine.AADOperatorType.Counter;
        if (romulusParameters == RomulusParameters.RomulusM) {
            dataOperatorType = AEADBaseEngine.DataOperatorType.Stream;
        } else {
            dataOperatorType = AEADBaseEngine.DataOperatorType.Counter;
        }
        setInnerMembers(processingBufferType, aADOperatorType2, dataOperatorType);
    }

    public static void hirose_128_128_256(RomulusDigest.Friend friend, byte[] bArr, byte[] bArr2, byte[] bArr3, int i2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by RomulusDigest");
        }
        hirose_128_128_256(bArr, bArr2, bArr3, i2);
    }

    public static void hirose_128_128_256(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2) {
        byte[] bArr4 = new byte[48];
        byte[] bArr5 = new byte[16];
        System.arraycopy(bArr2, 0, bArr4, 0, 16);
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bArr, 0, bArr5, 0, 16);
        bArr2[0] = (byte) (bArr2[0] ^ 1);
        System.arraycopy(bArr3, i2, bArr4, 16, 32);
        skinny_128_384_plus_enc(bArr, bArr4);
        skinny_128_384_plus_enc(bArr2, bArr4);
        for (int i3 = 0; i3 < 16; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ bArr5[i3]);
            bArr2[i3] = (byte) (bArr2[i3] ^ bArr5[i3]);
        }
        bArr2[0] = (byte) (bArr2[0] ^ 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reset_lfsr_gf56(byte[] bArr) {
        bArr[0] = 1;
        Arrays.fill(bArr, 1, 7, (byte) 0);
    }

    private static void skinny_128_384_plus_enc(byte[] bArr, byte[] bArr2) {
        Class cls = Byte.TYPE;
        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) cls, 4, 4);
        byte[][][] bArr4 = (byte[][][]) Array.newInstance((Class<?>) cls, 3, 4, 4);
        byte[][][] bArr5 = (byte[][][]) Array.newInstance((Class<?>) cls, 3, 4, 4);
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i2 << 2;
            System.arraycopy(bArr, i3, bArr3[i2], 0, 4);
            System.arraycopy(bArr2, i3, bArr4[0][i2], 0, 4);
            System.arraycopy(bArr2, i3 + 16, bArr4[1][i2], 0, 4);
            System.arraycopy(bArr2, i3 + 32, bArr4[2][i2], 0, 4);
        }
        for (int i4 = 0; i4 < 40; i4++) {
            for (int i5 = 0; i5 < 4; i5++) {
                for (int i6 = 0; i6 < 4; i6++) {
                    byte[] bArr6 = bArr3[i5];
                    bArr6[i6] = sbox_8[bArr6[i6] & 255];
                }
            }
            byte[] bArr7 = bArr3[0];
            byte b2 = bArr7[0];
            byte[] bArr8 = RC;
            bArr7[0] = (byte) (b2 ^ (bArr8[i4] & 15));
            byte[] bArr9 = bArr3[1];
            bArr9[0] = (byte) (bArr9[0] ^ ((bArr8[i4] >>> 4) & 3));
            byte[] bArr10 = bArr3[2];
            bArr10[0] = (byte) (bArr10[0] ^ 2);
            for (int i7 = 0; i7 <= 1; i7++) {
                for (int i8 = 0; i8 < 4; i8++) {
                    byte[] bArr11 = bArr3[i7];
                    bArr11[i8] = (byte) (bArr11[i8] ^ ((bArr4[0][i7][i8] ^ bArr4[1][i7][i8]) ^ bArr4[2][i7][i8]));
                }
            }
            for (int i9 = 0; i9 < 4; i9++) {
                for (int i10 = 0; i10 < 4; i10++) {
                    byte b3 = TWEAKEY_P[(i9 << 2) + i10];
                    int i11 = b3 >>> 2;
                    int i12 = b3 & 3;
                    bArr5[0][i9][i10] = bArr4[0][i11][i12];
                    bArr5[1][i9][i10] = bArr4[1][i11][i12];
                    bArr5[2][i9][i10] = bArr4[2][i11][i12];
                }
            }
            int i13 = 0;
            while (i13 <= 1) {
                for (int i14 = 0; i14 < 4; i14++) {
                    bArr4[0][i13][i14] = bArr5[0][i13][i14];
                    byte b4 = bArr5[1][i13][i14];
                    bArr4[1][i13][i14] = (byte) (((b4 >>> 5) & 1) ^ (((b4 << 1) & 254) ^ ((b4 >>> 7) & 1)));
                    byte b5 = bArr5[2][i13][i14];
                    bArr4[2][i13][i14] = (byte) (((b5 << 1) & 128) ^ (((b5 >>> 1) & 127) ^ ((b5 << 7) & 128)));
                }
                i13++;
            }
            while (i13 < 4) {
                for (int i15 = 0; i15 < 4; i15++) {
                    bArr4[0][i13][i15] = bArr5[0][i13][i15];
                    bArr4[1][i13][i15] = bArr5[1][i13][i15];
                    bArr4[2][i13][i15] = bArr5[2][i13][i15];
                }
                i13++;
            }
            byte[] bArr12 = bArr3[1];
            byte b6 = bArr12[3];
            bArr12[3] = bArr12[2];
            bArr12[2] = bArr12[1];
            bArr12[1] = bArr12[0];
            bArr12[0] = b6;
            byte[] bArr13 = bArr3[2];
            byte b7 = bArr13[0];
            bArr13[0] = bArr13[2];
            bArr13[2] = b7;
            byte b8 = bArr13[1];
            bArr13[1] = bArr13[3];
            bArr13[3] = b8;
            byte[] bArr14 = bArr3[3];
            byte b9 = bArr14[0];
            bArr14[0] = bArr14[1];
            bArr14[1] = bArr14[2];
            bArr14[2] = bArr14[3];
            bArr14[3] = b9;
            for (int i16 = 0; i16 < 4; i16++) {
                byte[] bArr15 = bArr3[1];
                byte b10 = bArr15[i16];
                byte[] bArr16 = bArr3[2];
                bArr15[i16] = (byte) (b10 ^ bArr16[i16]);
                byte b11 = bArr16[i16];
                byte[] bArr17 = bArr3[0];
                byte b12 = (byte) (b11 ^ bArr17[i16]);
                bArr16[i16] = b12;
                byte[] bArr18 = bArr3[3];
                byte b13 = (byte) (bArr18[i16] ^ b12);
                bArr18[i16] = b13;
                bArr18[i16] = bArr16[i16];
                bArr16[i16] = bArr15[i16];
                bArr15[i16] = bArr17[i16];
                bArr17[i16] = b13;
            }
        }
        for (int i17 = 0; i17 < 16; i17++) {
            bArr[i17] = (byte) (bArr3[i17 >>> 2][i17 & 3] & 255);
        }
    }

    public void block_cipher(byte[] bArr, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, byte b2) {
        byte[] bArr5 = new byte[48];
        System.arraycopy(bArr4, 0, bArr5, 0, 7);
        bArr5[7] = b2;
        System.arraycopy(bArr3, i2, bArr5, 16, 16);
        System.arraycopy(bArr2, 0, bArr5, 32, 16);
        skinny_128_384_plus_enc(bArr, bArr5);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        finishAAD1(state);
    }

    public void g8A(byte[] bArr, byte[] bArr2, int i2) {
        int iMin = Math.min(bArr2.length - i2, 16);
        for (int i3 = 0; i3 < iMin; i3++) {
            byte b2 = bArr[i3];
            bArr2[i3 + i2] = (byte) (((b2 & 1) << 7) ^ (((b2 & 255) >>> 1) ^ (b2 & 128)));
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ String getAlgorithmName() {
        return super.getAlgorithmName();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getIVBytesSize() {
        return super.getIVBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public /* bridge */ /* synthetic */ int getKeyBytesSize() {
        return super.getKeyBytesSize();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ byte[] getMac() {
        return super.getMac();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getOutputSize(int i2) {
        return super.getOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int getUpdateOutputSize(int i2) {
        return super.getUpdateOutputSize(i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void init(boolean z2, CipherParameters cipherParameters) {
        super.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void init(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        this.npub = bArr2;
        this.f9152k = bArr;
    }

    public void lfsr_gf56(byte[] bArr) {
        byte b2 = bArr[6];
        byte b3 = (byte) ((b2 & 255) >>> 7);
        byte b4 = bArr[5];
        bArr[6] = (byte) (((b2 & 255) << 1) | ((b4 & 255) >>> 7));
        int i2 = (b4 & 255) << 1;
        byte b5 = bArr[4];
        bArr[5] = (byte) (i2 | ((b5 & 255) >>> 7));
        int i3 = (b5 & 255) << 1;
        byte b6 = bArr[3];
        bArr[4] = (byte) (i3 | ((b6 & 255) >>> 7));
        int i4 = (b6 & 255) << 1;
        byte b7 = bArr[2];
        bArr[3] = (byte) (i4 | ((b7 & 255) >>> 7));
        byte b8 = bArr[1];
        bArr[2] = (byte) (((b7 & 255) << 1) | ((b8 & 255) >>> 7));
        int i5 = (b8 & 255) << 1;
        byte b9 = bArr[0];
        bArr[1] = (byte) (i5 | ((b9 & 255) >>> 7));
        int i6 = (b9 & 255) << 1;
        if (b3 == 1) {
            bArr[0] = (byte) (i6 ^ 149);
        } else {
            bArr[0] = (byte) i6;
        }
    }

    public void pad(byte[] bArr, int i2, byte[] bArr2, int i3, int i4) {
        bArr2[i3 - 1] = (byte) (i4 & 15);
        System.arraycopy(bArr, i2, bArr2, 0, i4);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADByte(byte b2) {
        super.processAADByte(b2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void processAADBytes(byte[] bArr, int i2, int i3) {
        super.processAADBytes(bArr, i2, i3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferAAD(byte[] bArr, int i2) {
        this.instance.processBufferAAD(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        this.instance.processBufferDecrypt(bArr, i2, bArr2, i3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        this.instance.processBufferEncrypt(bArr, i2, bArr2, i3);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processByte(byte b2, byte[] bArr, int i2) throws DataLengthException {
        return super.processByte(b2, bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int processBytes(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) throws DataLengthException {
        return super.processBytes(bArr, i2, i3, bArr2, i4);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalAAD() {
        this.instance.processFinalAAD();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        this.instance.processFinalBlock(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        this.instance.reset();
    }

    public void rho(byte[] bArr, int i2, byte[] bArr2, int i3, byte[] bArr3, int i4) {
        int i5;
        byte[] bArr4 = new byte[16];
        pad(bArr, i2, bArr4, 16, i4);
        g8A(bArr3, bArr2, i3);
        if (this.forEncryption) {
            for (int i6 = 0; i6 < 16; i6++) {
                bArr3[i6] = (byte) (bArr3[i6] ^ bArr4[i6]);
                int i7 = i6 + i3;
                if (i6 < i4) {
                    bArr2[i7] = (byte) (bArr2[i7] ^ bArr4[i6]);
                } else {
                    bArr2[i7] = 0;
                }
            }
            return;
        }
        for (int i8 = 0; i8 < 16; i8++) {
            byte b2 = (byte) (bArr3[i8] ^ bArr4[i8]);
            bArr3[i8] = b2;
            if (i8 < i4 && (i5 = i8 + i3) < bArr2.length) {
                bArr3[i8] = (byte) (b2 ^ bArr2[i5]);
                bArr2[i5] = (byte) (bArr2[i5] ^ bArr4[i8]);
            }
        }
    }
}
