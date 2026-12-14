package org.bouncycastle.crypto.digests;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import kotlin.io.encoding.Base64;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.CryptoServiceProperties;
import org.bouncycastle.crypto.CryptoServicePurpose;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes28.dex */
public class DSTU7564Digest implements ExtendedDigest, Memoable {
    private static final int NB_1024 = 16;
    private static final int NB_512 = 8;
    private static final int NR_1024 = 14;
    private static final int NR_512 = 10;
    private static final byte[] S0 = {-88, 67, 95, 6, 107, 117, 108, 89, 113, -33, ISOFileInfo.FCI_EXT, -107, Ascii.ETB, -16, ISO7816.INS_LOAD_KEY_FILE, 9, 109, -13, 29, -53, -55, 77, ISO7816.INS_UNBLOCK_CHV, -81, CBORConstants.BYTE_STRING_2BYTE_LEN, ISO7816.INS_CREATE_FILE, -105, -3, ISOFileInfo.FCI_BYTE, 75, 69, 57, 62, -35, -93, 79, ISO7816.INS_READ_BINARY_STAMPED, ISO7816.INS_READ_RECORD_STAMPED, -102, 14, Ascii.US, -65, Ascii.NAK, -31, 73, ISO7816.INS_WRITE_RECORD, -109, -58, -110, 114, -98, 97, -47, 99, -6, -18, CBORConstants.BYTE_FALSE, Ascii.EM, -43, -83, 88, -92, ByteSourceJsonBootstrapper.UTF8_BOM_2, ISOFileInfo.A1, ISO7816.INS_UPDATE_RECORD, -14, ISOFileInfo.FILE_IDENTIFIER, 55, CVCAFile.CAR_TAG, ISO7816.INS_DELETE_FILE, 122, ISO7816.INS_INCREASE, -100, -52, -85, 74, -113, 110, 4, 39, 46, -25, ISO7816.INS_APPEND_RECORD, 90, -106, Ascii.SYN, 35, 43, -62, 101, 102, 15, PSSSigner.TRAILER_IMPLICIT, -87, 71, 65, ISO7816.INS_DECREASE_STAMPED, 72, -4, -73, 106, -120, ISOFileInfo.A5, 83, -122, -7, 91, -37, 56, 123, -61, 30, ISO7816.INS_MSE, 51, ISO7816.INS_CHANGE_CHV, 40, 54, -57, -78, 59, ISOFileInfo.CHANNEL_SECURITY, 119, -70, CBORConstants.BYTE_TRUE, Ascii.DC4, CBORConstants.BYTE_ARRAY_INDEFINITE, 8, 85, -101, 76, -2, CBORConstants.BYTE_EMPTY_STRING, 92, ISO7816.INS_PUT_DATA, Ascii.CAN, 70, -51, 125, 33, ISO7816.INS_READ_BINARY, 63, Ascii.ESC, -119, -1, -21, -124, 105, 58, -99, -41, -45, ISO7816.INS_MANAGE_CHANNEL, 103, 64, -75, -34, 93, ISO7816.INS_DECREASE, -111, ISO7816.INS_READ_BINARY2, CBORConstants.BYTE_STRING_1BYTE_LEN, 17, 1, -27, 0, 104, -104, ISOFileInfo.A0, CBORConstants.BYTE_TAG_BIGFLOAT, 2, -90, 116, 45, 11, -94, 118, ISO7816.INS_READ_RECORD2, -66, -50, -67, -82, -23, ISOFileInfo.LCS_BYTE, 49, 28, -20, -15, -103, -108, -86, -10, 38, 47, ByteSourceJsonBootstrapper.UTF8_BOM_1, -24, ISOFileInfo.SECURITY_ATTR_COMPACT, 53, 3, -44, 127, -5, 5, -63, 94, -112, 32, Base64.padSymbol, -126, -9, -22, 10, 13, 126, -8, 80, 26, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 7, 87, -72, 60, ISOFileInfo.FCP_BYTE, -29, -56, -84, 82, ISOFileInfo.FMD_BYTE, 16, ISO7816.INS_WRITE_BINARY, -39, 19, 12, Ascii.DC2, 41, 81, -71, -49, ISO7816.INS_UPDATE_BINARY, 115, ISOFileInfo.ENV_TEMP_EF, ISOFileInfo.DATA_BYTES2, 84, -64, -19, 78, ISO7816.INS_REHABILITATE_CHV, -89, ISO7816.INS_PSO, ISOFileInfo.PROP_INFO, 37, -26, ISO7816.INS_GET_DATA, 124, ISOFileInfo.SECURITY_ATTR_EXP, 86, -128};
    private static final byte[] S1 = {-50, ByteSourceJsonBootstrapper.UTF8_BOM_2, -21, -110, -22, -53, 19, -63, -23, 58, ISO7816.INS_UPDATE_BINARY, -78, ISO7816.INS_WRITE_RECORD, -112, Ascii.ETB, -8, CVCAFile.CAR_TAG, Ascii.NAK, 86, ISO7816.INS_READ_BINARY_STAMPED, 101, 28, -120, 67, CBORConstants.BYTE_TAG_BIGFLOAT, 92, 54, -70, CBORConstants.BYTE_TRUE, 87, 103, ISOFileInfo.ENV_TEMP_EF, 49, -10, ISOFileInfo.FMD_BYTE, 88, -98, CBORConstants.BYTE_FALSE, ISO7816.INS_MSE, -86, 117, 15, 2, ISO7816.INS_READ_BINARY2, -33, 109, 115, 77, 124, 38, 46, -9, 8, 93, ISO7816.INS_REHABILITATE_CHV, 62, CBORConstants.BYTE_ARRAY_INDEFINITE, Ascii.DC4, -56, -82, 84, 16, ISO7816.INS_LOAD_KEY_FILE, PSSSigner.TRAILER_IMPLICIT, 26, 107, 105, -13, -67, 51, -85, -6, -47, -101, 104, 78, Ascii.SYN, -107, -111, -18, 76, 99, ISOFileInfo.CHANNEL_SECURITY, 91, -52, 60, Ascii.EM, ISOFileInfo.A1, ISOFileInfo.DATA_BYTES2, 73, 123, -39, ISOFileInfo.FCI_BYTE, 55, CBORConstants.BYTE_EMPTY_STRING, ISO7816.INS_GET_DATA, -25, 43, 72, -3, -106, 69, -4, 65, Ascii.DC2, 13, CBORConstants.BYTE_STRING_2BYTE_LEN, -27, -119, ISOFileInfo.SECURITY_ATTR_COMPACT, -29, 32, ISO7816.INS_DECREASE, ISO7816.INS_UPDATE_RECORD, -73, 108, 74, -75, 63, -105, -44, ISOFileInfo.FCP_BYTE, 45, 6, -92, ISOFileInfo.A5, ISOFileInfo.FILE_IDENTIFIER, 95, ISO7816.INS_PSO, ISO7816.INS_PUT_DATA, -55, 0, 126, -94, 85, -65, 17, -43, -100, -49, 14, 10, Base64.padSymbol, 81, 125, -109, Ascii.ESC, -2, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, 71, 9, -122, 11, -113, -99, 106, 7, -71, ISO7816.INS_READ_BINARY, -104, Ascii.CAN, ISO7816.INS_INCREASE, 113, 75, ByteSourceJsonBootstrapper.UTF8_BOM_1, 59, ISO7816.INS_MANAGE_CHANNEL, ISOFileInfo.A0, ISO7816.INS_DELETE_FILE, 64, -1, -61, -87, -26, CBORConstants.BYTE_STRING_1BYTE_LEN, -7, ISOFileInfo.SECURITY_ATTR_EXP, 70, -128, 30, 56, -31, -72, -88, ISO7816.INS_CREATE_FILE, 12, 35, 118, 29, 37, ISO7816.INS_CHANGE_CHV, 5, -15, 110, -108, 40, -102, -124, -24, -93, 79, 119, -45, ISOFileInfo.PROP_INFO, ISO7816.INS_APPEND_RECORD, 82, -14, -126, 80, 122, 47, 116, 83, ISO7816.INS_READ_RECORD2, 97, -81, 57, 53, -34, -51, Ascii.US, -103, -84, -83, 114, ISO7816.INS_UNBLOCK_CHV, -35, ISO7816.INS_WRITE_BINARY, ISOFileInfo.FCI_EXT, -66, 94, -90, -20, 4, -58, 3, ISO7816.INS_DECREASE_STAMPED, -5, -37, 89, ISO7816.INS_READ_RECORD_STAMPED, -62, 1, -16, 90, -19, -89, 102, 33, 127, ISOFileInfo.LCS_BYTE, 39, -57, -64, 41, -41};
    private static final byte[] S2 = {-109, -39, -102, -75, -104, ISO7816.INS_MSE, 69, -4, -70, 106, -33, 2, CBORConstants.BYTE_ARRAY_INDEFINITE, ISO7816.INS_UPDATE_RECORD, 81, 89, 74, Ascii.ETB, 43, -62, -108, CBORConstants.BYTE_FALSE, ByteSourceJsonBootstrapper.UTF8_BOM_2, -93, ISOFileInfo.FCP_BYTE, ISO7816.INS_DELETE_FILE, 113, -44, -51, ISO7816.INS_MANAGE_CHANNEL, Ascii.SYN, -31, 73, 60, -64, ISO7816.INS_LOAD_KEY_FILE, 92, -101, -83, ISOFileInfo.PROP_INFO, 83, ISOFileInfo.A1, 122, -56, 45, ISO7816.INS_CREATE_FILE, -47, 114, -90, ISO7816.INS_UNBLOCK_CHV, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, -29, 118, CBORConstants.BYTE_STRING_1BYTE_LEN, -73, ISO7816.INS_READ_BINARY_STAMPED, 9, 59, 14, 65, 76, -34, -78, -112, 37, ISOFileInfo.A5, -41, 3, 17, 0, -61, 46, -110, ByteSourceJsonBootstrapper.UTF8_BOM_1, 78, Ascii.DC2, -99, 125, -53, 53, 16, -43, 79, -98, 77, -87, 85, -58, ISO7816.INS_WRITE_BINARY, 123, Ascii.CAN, -105, -45, 54, -26, 72, 86, ISOFileInfo.DATA_BYTES2, -113, 119, -52, -100, -71, ISO7816.INS_APPEND_RECORD, -84, -72, 47, Ascii.NAK, -92, 124, ISO7816.INS_PUT_DATA, 56, 30, 11, 5, ISO7816.INS_UPDATE_BINARY, Ascii.DC4, 110, 108, 126, 102, -3, ISO7816.INS_READ_BINARY2, -27, CBORConstants.BYTE_EMPTY_STRING, -81, 94, 51, ISOFileInfo.FCI_EXT, -55, -16, 93, 109, 63, -120, ISOFileInfo.ENV_TEMP_EF, -57, -9, 29, -23, -20, -19, -128, 41, 39, -49, -103, -88, 80, 15, 55, ISO7816.INS_CHANGE_CHV, 40, ISO7816.INS_DECREASE, -107, ISO7816.INS_WRITE_RECORD, 62, 91, 64, ISOFileInfo.FILE_IDENTIFIER, ISO7816.INS_READ_RECORD2, 105, 87, Ascii.US, 7, 28, ISOFileInfo.LCS_BYTE, PSSSigner.TRAILER_IMPLICIT, 32, -21, -50, ISOFileInfo.CHANNEL_SECURITY, -85, -18, 49, -94, 115, -7, ISO7816.INS_GET_DATA, 58, 26, -5, 13, -63, -2, -6, -14, ISOFileInfo.FCI_BYTE, -67, -106, -35, 67, 82, ISO7816.INS_READ_RECORD_STAMPED, 8, -13, -82, -66, Ascii.EM, -119, ISO7816.INS_INCREASE, 38, ISO7816.INS_READ_BINARY, -22, 75, ISOFileInfo.FMD_BYTE, -124, -126, 107, CBORConstants.BYTE_TRUE, CBORConstants.BYTE_STRING_2BYTE_LEN, -65, 1, 95, 117, 99, Ascii.ESC, 35, Base64.padSymbol, 104, ISO7816.INS_PSO, 101, -24, -111, -10, -1, 19, 88, -15, 71, 10, 127, CBORConstants.BYTE_TAG_BIGFLOAT, -89, -25, 97, 90, 6, 70, ISO7816.INS_REHABILITATE_CHV, CVCAFile.CAR_TAG, 4, ISOFileInfo.A0, -37, 57, -122, 84, -86, ISOFileInfo.SECURITY_ATTR_COMPACT, ISO7816.INS_DECREASE_STAMPED, 33, ISOFileInfo.SECURITY_ATTR_EXP, -8, 12, 116, 103};
    private static final byte[] S3 = {104, ISOFileInfo.ENV_TEMP_EF, ISO7816.INS_GET_DATA, 77, 115, 75, 78, ISO7816.INS_PSO, -44, 82, 38, ISO7816.INS_READ_RECORD2, 84, 30, Ascii.EM, Ascii.US, ISO7816.INS_MSE, 3, 70, Base64.padSymbol, 45, 74, 83, ISOFileInfo.FILE_IDENTIFIER, 19, ISOFileInfo.LCS_BYTE, -73, -43, 37, CBORConstants.BYTE_STRING_2BYTE_LEN, CBORConstants.BYTE_TRUE, -67, 88, 47, 13, 2, -19, 81, -98, 17, -14, 62, 85, 94, -47, Ascii.SYN, 60, 102, ISO7816.INS_MANAGE_CHANNEL, 93, -13, 69, 64, -52, -24, -108, 86, 8, -50, 26, 58, ISO7816.INS_WRITE_RECORD, -31, -33, -75, 56, 110, 14, -27, CBORConstants.BYTE_FALSE, -7, -122, -23, 79, ISO7816.INS_UPDATE_BINARY, ISOFileInfo.PROP_INFO, 35, -49, ISO7816.INS_INCREASE, -103, 49, Ascii.DC4, -82, -18, -56, 72, -45, ISO7816.INS_DECREASE, ISOFileInfo.A1, -110, 65, ISO7816.INS_READ_BINARY2, Ascii.CAN, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, ISO7816.INS_UNBLOCK_CHV, 113, 114, ISO7816.INS_REHABILITATE_CHV, Ascii.NAK, -3, 55, -66, 95, -86, -101, -120, ISO7816.INS_LOAD_KEY_FILE, -85, -119, -100, -6, CBORConstants.BYTE_EMPTY_STRING, -22, PSSSigner.TRAILER_IMPLICIT, ISOFileInfo.FCP_BYTE, 12, ISO7816.INS_CHANGE_CHV, -90, -88, -20, 103, 32, -37, 124, 40, -35, -84, 91, ISO7816.INS_DECREASE_STAMPED, 126, 16, -15, 123, -113, 99, ISOFileInfo.A0, 5, -102, 67, 119, 33, -65, 39, 9, -61, CBORConstants.BYTE_ARRAY_INDEFINITE, ISO7816.INS_READ_RECORD_STAMPED, -41, 41, -62, -21, -64, -92, ISOFileInfo.SECURITY_ATTR_EXP, ISOFileInfo.SECURITY_ATTR_COMPACT, 29, -5, -1, -63, -78, -105, 46, -8, 101, -10, 117, 7, 4, 73, 51, ISO7816.INS_DELETE_FILE, -39, -71, ISO7816.INS_WRITE_BINARY, CVCAFile.CAR_TAG, -57, 108, -112, 0, ISOFileInfo.CHANNEL_SECURITY, ISOFileInfo.FCI_BYTE, 80, 1, CBORConstants.BYTE_TAG_BIGFLOAT, ISO7816.INS_PUT_DATA, 71, 63, -51, 105, -94, ISO7816.INS_APPEND_RECORD, 122, -89, -58, -109, 15, 10, 6, -26, 43, -106, -93, 28, -81, 106, Ascii.DC2, -124, 57, -25, ISO7816.INS_READ_BINARY, -126, -9, -2, -99, ISOFileInfo.FCI_EXT, 92, ISOFileInfo.DATA_BYTES2, 53, -34, ISO7816.INS_READ_BINARY_STAMPED, ISOFileInfo.A5, -4, -128, ByteSourceJsonBootstrapper.UTF8_BOM_1, -53, ByteSourceJsonBootstrapper.UTF8_BOM_2, 107, 118, -70, 90, 125, CBORConstants.BYTE_STRING_1BYTE_LEN, 11, -107, -29, -83, 116, -104, 59, 54, ISOFileInfo.FMD_BYTE, 109, ISO7816.INS_UPDATE_RECORD, -16, 89, -87, 76, Ascii.ETB, 127, -111, -72, -55, 87, Ascii.ESC, ISO7816.INS_CREATE_FILE, 97};
    private int blockSize;
    private byte[] buf;
    private int bufOff;
    private int columns;
    private int hashSize;
    private long inputBlocks;
    private final CryptoServicePurpose purpose;
    private int rounds;
    private long[] state;
    private long[] tempState1;
    private long[] tempState2;

    public DSTU7564Digest(int i2) {
        this(i2, CryptoServicePurpose.ANY);
    }

    public DSTU7564Digest(int i2, CryptoServicePurpose cryptoServicePurpose) {
        int i3;
        this.purpose = cryptoServicePurpose;
        if (i2 != 256 && i2 != 384 && i2 != 512) {
            throw new IllegalArgumentException("Hash size is not recommended. Use 256/384/512 instead");
        }
        this.hashSize = i2 >>> 3;
        if (i2 > 256) {
            this.columns = 16;
            i3 = 14;
        } else {
            this.columns = 8;
            i3 = 10;
        }
        this.rounds = i3;
        int i4 = this.columns;
        int i5 = i4 << 3;
        this.blockSize = i5;
        long[] jArr = new long[i4];
        this.state = jArr;
        jArr[0] = i5;
        this.tempState1 = new long[i4];
        this.tempState2 = new long[i4];
        this.buf = new byte[i5];
        CryptoServicesRegistrar.checkConstraints(cryptoServiceProperties());
    }

    public DSTU7564Digest(DSTU7564Digest dSTU7564Digest) {
        this.purpose = dSTU7564Digest.purpose;
        copyIn(dSTU7564Digest);
        CryptoServicesRegistrar.checkConstraints(cryptoServiceProperties());
    }

    private void P(long[] jArr) {
        for (int i2 = 0; i2 < this.rounds; i2++) {
            long j2 = i2;
            for (int i3 = 0; i3 < this.columns; i3++) {
                jArr[i3] = jArr[i3] ^ j2;
                j2 += 16;
            }
            shiftRows(jArr);
            subBytes(jArr);
            mixColumns(jArr);
        }
    }

    private void Q(long[] jArr) {
        for (int i2 = 0; i2 < this.rounds; i2++) {
            long j2 = (((long) (((this.columns - 1) << 4) ^ i2)) << 56) | 67818912035696883L;
            for (int i3 = 0; i3 < this.columns; i3++) {
                jArr[i3] = jArr[i3] + j2;
                j2 -= LockFreeTaskQueueCore.FROZEN_MASK;
            }
            shiftRows(jArr);
            subBytes(jArr);
            mixColumns(jArr);
        }
    }

    private void copyIn(DSTU7564Digest dSTU7564Digest) {
        this.hashSize = dSTU7564Digest.hashSize;
        this.blockSize = dSTU7564Digest.blockSize;
        this.rounds = dSTU7564Digest.rounds;
        int i2 = this.columns;
        if (i2 <= 0 || i2 != dSTU7564Digest.columns) {
            this.columns = dSTU7564Digest.columns;
            this.state = Arrays.clone(dSTU7564Digest.state);
            int i3 = this.columns;
            this.tempState1 = new long[i3];
            this.tempState2 = new long[i3];
            this.buf = Arrays.clone(dSTU7564Digest.buf);
        } else {
            System.arraycopy(dSTU7564Digest.state, 0, this.state, 0, i2);
            System.arraycopy(dSTU7564Digest.buf, 0, this.buf, 0, this.blockSize);
        }
        this.inputBlocks = dSTU7564Digest.inputBlocks;
        this.bufOff = dSTU7564Digest.bufOff;
    }

    private static long mixColumn(long j2) {
        long j3 = ((9187201950435737471L & j2) << 1) ^ (((j2 & (-9187201950435737472L)) >>> 7) * 29);
        long jRotate = rotate(8, j2) ^ j2;
        long jRotate2 = (jRotate ^ rotate(16, jRotate)) ^ rotate(48, j2);
        long j4 = (j2 ^ jRotate2) ^ j3;
        return ((rotate(32, (((j4 & 4629771061636907072L) >>> 6) * 29) ^ (((((-9187201950435737472L) & j4) >>> 6) * 29) ^ ((4557430888798830399L & j4) << 2))) ^ jRotate2) ^ rotate(40, j3)) ^ rotate(48, j3);
    }

    private void mixColumns(long[] jArr) {
        for (int i2 = 0; i2 < this.columns; i2++) {
            jArr[i2] = mixColumn(jArr[i2]);
        }
    }

    private void processBlock(byte[] bArr, int i2) {
        for (int i3 = 0; i3 < this.columns; i3++) {
            long jLittleEndianToLong = Pack.littleEndianToLong(bArr, i2);
            i2 += 8;
            this.tempState1[i3] = this.state[i3] ^ jLittleEndianToLong;
            this.tempState2[i3] = jLittleEndianToLong;
        }
        P(this.tempState1);
        Q(this.tempState2);
        for (int i4 = 0; i4 < this.columns; i4++) {
            long[] jArr = this.state;
            jArr[i4] = jArr[i4] ^ (this.tempState1[i4] ^ this.tempState2[i4]);
        }
    }

    private static long rotate(int i2, long j2) {
        return (j2 << (-i2)) | (j2 >>> i2);
    }

    private void shiftRows(long[] jArr) {
        int i2 = this.columns;
        if (i2 == 8) {
            long j2 = jArr[0];
            long j3 = jArr[1];
            long j4 = jArr[2];
            long j5 = jArr[3];
            long j6 = jArr[4];
            long j7 = jArr[5];
            long j8 = jArr[6];
            long j9 = jArr[7];
            long j10 = (j2 ^ j6) & (-4294967296L);
            long j11 = j2 ^ j10;
            long j12 = j6 ^ j10;
            long j13 = (j3 ^ j7) & 72057594021150720L;
            long j14 = j3 ^ j13;
            long j15 = j7 ^ j13;
            long j16 = (j4 ^ j8) & 281474976645120L;
            long j17 = j4 ^ j16;
            long j18 = j8 ^ j16;
            long j19 = (j5 ^ j9) & 1099511627520L;
            long j20 = j5 ^ j19;
            long j21 = j9 ^ j19;
            long j22 = (j11 ^ j17) & (-281470681808896L);
            long j23 = j11 ^ j22;
            long j24 = j17 ^ j22;
            long j25 = (j14 ^ j20) & 72056494543077120L;
            long j26 = j14 ^ j25;
            long j27 = j20 ^ j25;
            long j28 = (j12 ^ j18) & (-281470681808896L);
            long j29 = j12 ^ j28;
            long j30 = j18 ^ j28;
            long j31 = (j15 ^ j21) & 72056494543077120L;
            long j32 = j15 ^ j31;
            long j33 = j21 ^ j31;
            long j34 = (j23 ^ j26) & (-71777214294589696L);
            long j35 = j23 ^ j34;
            long j36 = j26 ^ j34;
            long j37 = (j24 ^ j27) & (-71777214294589696L);
            long j38 = j24 ^ j37;
            long j39 = j27 ^ j37;
            long j40 = (j29 ^ j32) & (-71777214294589696L);
            long j41 = (j30 ^ j33) & (-71777214294589696L);
            jArr[0] = j35;
            jArr[1] = j36;
            jArr[2] = j38;
            jArr[3] = j39;
            jArr[4] = j29 ^ j40;
            jArr[5] = j32 ^ j40;
            jArr[6] = j30 ^ j41;
            jArr[7] = j33 ^ j41;
            return;
        }
        if (i2 != 16) {
            throw new IllegalStateException("unsupported state size: only 512/1024 are allowed");
        }
        long j42 = jArr[0];
        long j43 = jArr[1];
        long j44 = jArr[2];
        long j45 = jArr[3];
        long j46 = jArr[4];
        long j47 = jArr[5];
        long j48 = jArr[6];
        long j49 = jArr[7];
        long j50 = jArr[8];
        long j51 = jArr[9];
        long j52 = jArr[10];
        long j53 = jArr[11];
        long j54 = jArr[12];
        long j55 = jArr[13];
        long j56 = jArr[14];
        long j57 = jArr[15];
        long j58 = (j42 ^ j50) & (-72057594037927936L);
        long j59 = j42 ^ j58;
        long j60 = j50 ^ j58;
        long j61 = (j43 ^ j51) & (-72057594037927936L);
        long j62 = j43 ^ j61;
        long j63 = j51 ^ j61;
        long j64 = (j44 ^ j52) & (-281474976710656L);
        long j65 = j44 ^ j64;
        long j66 = j52 ^ j64;
        long j67 = (j45 ^ j53) & (-1099511627776L);
        long j68 = j45 ^ j67;
        long j69 = j53 ^ j67;
        long j70 = (j46 ^ j54) & (-4294967296L);
        long j71 = j46 ^ j70;
        long j72 = j54 ^ j70;
        long j73 = (j47 ^ j55) & 72057594021150720L;
        long j74 = j47 ^ j73;
        long j75 = j55 ^ j73;
        long j76 = (j48 ^ j56) & 72057594037862400L;
        long j77 = j48 ^ j76;
        long j78 = j56 ^ j76;
        long j79 = (j49 ^ j57) & 72057594037927680L;
        long j80 = j49 ^ j79;
        long j81 = j57 ^ j79;
        long j82 = (j59 ^ j71) & 72057589742960640L;
        long j83 = j59 ^ j82;
        long j84 = j71 ^ j82;
        long j85 = (j62 ^ j74) & (-16777216);
        long j86 = j62 ^ j85;
        long j87 = j74 ^ j85;
        long j88 = (j65 ^ j77) & (-71776119061282816L);
        long j89 = j65 ^ j88;
        long j90 = j77 ^ j88;
        long j91 = (j68 ^ j80) & (-72056494526300416L);
        long j92 = j68 ^ j91;
        long j93 = j80 ^ j91;
        long j94 = (j60 ^ j72) & 72057589742960640L;
        long j95 = j60 ^ j94;
        long j96 = j72 ^ j94;
        long j97 = (j63 ^ j75) & (-16777216);
        long j98 = j63 ^ j97;
        long j99 = j75 ^ j97;
        long j100 = (j66 ^ j78) & (-71776119061282816L);
        long j101 = j66 ^ j100;
        long j102 = j78 ^ j100;
        long j103 = (j69 ^ j81) & (-72056494526300416L);
        long j104 = j69 ^ j103;
        long j105 = j81 ^ j103;
        long j106 = (j83 ^ j89) & (-281470681808896L);
        long j107 = j83 ^ j106;
        long j108 = j89 ^ j106;
        long j109 = (j86 ^ j92) & 72056494543077120L;
        long j110 = j86 ^ j109;
        long j111 = j92 ^ j109;
        long j112 = (j84 ^ j90) & (-281470681808896L);
        long j113 = j84 ^ j112;
        long j114 = j90 ^ j112;
        long j115 = (j87 ^ j93) & 72056494543077120L;
        long j116 = j87 ^ j115;
        long j117 = j93 ^ j115;
        long j118 = (j95 ^ j101) & (-281470681808896L);
        long j119 = j95 ^ j118;
        long j120 = j101 ^ j118;
        long j121 = (j98 ^ j104) & 72056494543077120L;
        long j122 = j98 ^ j121;
        long j123 = j104 ^ j121;
        long j124 = (j96 ^ j102) & (-281470681808896L);
        long j125 = j96 ^ j124;
        long j126 = j102 ^ j124;
        long j127 = (j99 ^ j105) & 72056494543077120L;
        long j128 = j99 ^ j127;
        long j129 = j105 ^ j127;
        long j130 = (j107 ^ j110) & (-71777214294589696L);
        long j131 = j107 ^ j130;
        long j132 = j110 ^ j130;
        long j133 = (j108 ^ j111) & (-71777214294589696L);
        long j134 = j108 ^ j133;
        long j135 = j111 ^ j133;
        long j136 = (j113 ^ j116) & (-71777214294589696L);
        long j137 = j113 ^ j136;
        long j138 = j116 ^ j136;
        long j139 = (j114 ^ j117) & (-71777214294589696L);
        long j140 = j114 ^ j139;
        long j141 = j117 ^ j139;
        long j142 = (j119 ^ j122) & (-71777214294589696L);
        long j143 = j119 ^ j142;
        long j144 = j122 ^ j142;
        long j145 = (j120 ^ j123) & (-71777214294589696L);
        long j146 = j120 ^ j145;
        long j147 = j123 ^ j145;
        long j148 = (j125 ^ j128) & (-71777214294589696L);
        long j149 = (j126 ^ j129) & (-71777214294589696L);
        jArr[0] = j131;
        jArr[1] = j132;
        jArr[2] = j134;
        jArr[3] = j135;
        jArr[4] = j137;
        jArr[5] = j138;
        jArr[6] = j140;
        jArr[7] = j141;
        jArr[8] = j143;
        jArr[9] = j144;
        jArr[10] = j146;
        jArr[11] = j147;
        jArr[12] = j125 ^ j148;
        jArr[13] = j128 ^ j148;
        jArr[14] = j126 ^ j149;
        jArr[15] = j129 ^ j149;
    }

    private void subBytes(long[] jArr) {
        for (int i2 = 0; i2 < this.columns; i2++) {
            long j2 = jArr[i2];
            int i3 = (int) j2;
            int i4 = (int) (j2 >>> 32);
            byte[] bArr = S0;
            byte b2 = bArr[i3 & 255];
            byte[] bArr2 = S1;
            byte b3 = bArr2[(i3 >>> 8) & 255];
            byte[] bArr3 = S2;
            byte b4 = bArr3[(i3 >>> 16) & 255];
            byte[] bArr4 = S3;
            int i5 = (bArr4[i3 >>> 24] << Ascii.CAN) | (b2 & 255) | ((b3 & 255) << 8) | ((b4 & 255) << 16);
            byte b5 = bArr[i4 & 255];
            byte b6 = bArr2[(i4 >>> 8) & 255];
            byte b7 = bArr3[(i4 >>> 16) & 255];
            jArr[i2] = (((long) i5) & 4294967295L) | (((long) ((bArr4[i4 >>> 24] << Ascii.CAN) | (((b5 & 255) | ((b6 & 255) << 8)) | ((b7 & 255) << 16)))) << 32);
        }
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new DSTU7564Digest(this);
    }

    public CryptoServiceProperties cryptoServiceProperties() {
        return Utils.getDefaultProperties(this, 256, this.purpose);
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i2) {
        int i3;
        int i4;
        int i5 = this.bufOff;
        byte[] bArr2 = this.buf;
        int i6 = i5 + 1;
        this.bufOff = i6;
        bArr2[i5] = -128;
        int i7 = this.blockSize - 12;
        int i8 = 0;
        if (i6 > i7) {
            while (true) {
                int i9 = this.bufOff;
                if (i9 >= this.blockSize) {
                    break;
                }
                byte[] bArr3 = this.buf;
                this.bufOff = i9 + 1;
                bArr3[i9] = 0;
            }
            this.bufOff = 0;
            processBlock(this.buf, 0);
        }
        while (true) {
            i3 = this.bufOff;
            if (i3 >= i7) {
                break;
            }
            byte[] bArr4 = this.buf;
            this.bufOff = i3 + 1;
            bArr4[i3] = 0;
        }
        long j2 = (((this.inputBlocks & 4294967295L) * ((long) this.blockSize)) + ((long) i5)) << 3;
        Pack.intToLittleEndian((int) j2, this.buf, i3);
        int i10 = this.bufOff + 4;
        this.bufOff = i10;
        Pack.longToLittleEndian((j2 >>> 32) + (((this.inputBlocks >>> 32) * ((long) this.blockSize)) << 3), this.buf, i10);
        processBlock(this.buf, 0);
        System.arraycopy(this.state, 0, this.tempState1, 0, this.columns);
        P(this.tempState1);
        while (true) {
            i4 = this.columns;
            if (i8 >= i4) {
                break;
            }
            long[] jArr = this.state;
            jArr[i8] = jArr[i8] ^ this.tempState1[i8];
            i8++;
        }
        for (int i11 = i4 - (this.hashSize >>> 3); i11 < this.columns; i11++) {
            Pack.longToLittleEndian(this.state[i11], bArr, i2);
            i2 += 8;
        }
        reset();
        return this.hashSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "DSTU7564";
    }

    @Override // org.bouncycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return this.blockSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return this.hashSize;
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        Arrays.fill(this.state, 0L);
        this.state[0] = this.blockSize;
        this.inputBlocks = 0L;
        this.bufOff = 0;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((DSTU7564Digest) memoable);
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte b2) {
        byte[] bArr = this.buf;
        int i2 = this.bufOff;
        int i3 = i2 + 1;
        this.bufOff = i3;
        bArr[i2] = b2;
        if (i3 == this.blockSize) {
            processBlock(bArr, 0);
            this.bufOff = 0;
            this.inputBlocks++;
        }
    }

    @Override // org.bouncycastle.crypto.Digest
    public void update(byte[] bArr, int i2, int i3) {
        while (this.bufOff != 0 && i3 > 0) {
            update(bArr[i2]);
            i3--;
            i2++;
        }
        if (i3 > 0) {
            while (i3 >= this.blockSize) {
                processBlock(bArr, i2);
                int i4 = this.blockSize;
                i2 += i4;
                i3 -= i4;
                this.inputBlocks++;
            }
            while (i3 > 0) {
                update(bArr[i2]);
                i3--;
                i2++;
            }
        }
    }
}
