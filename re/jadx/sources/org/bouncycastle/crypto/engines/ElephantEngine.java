package org.bouncycastle.crypto.engines;

import a.G$$ExternalSyntheticOutline0;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.dataformat.cbor.CBORConstants;
import com.google.common.base.Ascii;
import java.util.Arrays;
import kotlin.io.encoding.Base64;
import net.sf.scuba.smartcards.ISO7816;
import net.sf.scuba.smartcards.ISOFileInfo;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Bytes;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes5.dex */
public class ElephantEngine extends AEADBaseEngine {
    private byte[] ad;
    private int adOff;
    private int adlen;
    private final byte[] buffer;
    private byte[] current_mask;
    private byte[] expanded_key;
    private final Permutation instance;
    private int nb_its;
    private byte[] next_mask;
    private byte[] npub;
    private byte[] previous_mask;
    private final byte[] previous_outputMessage;
    private final byte[] tag_buffer;

    public class Delirium implements Permutation {
        private static final int nRounds = 18;
        private final int[] KeccakRhoOffsets;
        private final byte[] KeccakRoundConstants;

        private Delirium() {
            this.KeccakRoundConstants = new byte[]{1, -126, ISOFileInfo.LCS_BYTE, 0, ISOFileInfo.SECURITY_ATTR_EXP, 1, ISOFileInfo.DATA_BYTES2, 9, ISOFileInfo.LCS_BYTE, -120, 9, 10, ISOFileInfo.SECURITY_ATTR_EXP, ISOFileInfo.SECURITY_ATTR_EXP, -119, 3, 2, -128};
            this.KeccakRhoOffsets = new int[]{0, 1, 6, 4, 3, 4, 4, 6, 7, 4, 3, 2, 3, 1, 7, 1, 5, 7, 5, 0, 2, 2, 5, 0, 6};
        }

        private void KeccakP200Round(byte[] bArr, int i2) {
            byte[] bArr2 = new byte[25];
            for (int i3 = 0; i3 < 5; i3++) {
                for (int i4 = 0; i4 < 5; i4++) {
                    bArr2[i3] = (byte) (bArr2[i3] ^ bArr[index(i3, i4)]);
                }
            }
            int i5 = 0;
            while (i5 < 5) {
                int i6 = i5 + 1;
                bArr2[i5 + 5] = (byte) (bArr2[(i5 + 4) % 5] ^ ROL8(bArr2[i6 % 5], 1));
                i5 = i6;
            }
            for (int i7 = 0; i7 < 5; i7++) {
                for (int i8 = 0; i8 < 5; i8++) {
                    int iIndex = index(i7, i8);
                    bArr[iIndex] = (byte) (bArr[iIndex] ^ bArr2[i7 + 5]);
                }
            }
            for (int i9 = 0; i9 < 5; i9++) {
                for (int i10 = 0; i10 < 5; i10++) {
                    bArr2[index(i9, i10)] = ROL8(bArr[index(i9, i10)], this.KeccakRhoOffsets[index(i9, i10)]);
                }
            }
            for (int i11 = 0; i11 < 5; i11++) {
                for (int i12 = 0; i12 < 5; i12++) {
                    bArr[index(i12, ((i12 * 3) + (i11 * 2)) % 5)] = bArr2[index(i11, i12)];
                }
            }
            for (int i13 = 0; i13 < 5; i13++) {
                int i14 = 0;
                while (i14 < 5) {
                    int i15 = i14 + 1;
                    bArr2[i14] = (byte) (bArr[index(i14, i13)] ^ ((~bArr[index(i15 % 5, i13)]) & bArr[index((i14 + 2) % 5, i13)]));
                    i14 = i15;
                }
                for (int i16 = 0; i16 < 5; i16++) {
                    bArr[index(i16, i13)] = bArr2[i16];
                }
            }
            bArr[0] = (byte) (this.KeccakRoundConstants[i2] ^ bArr[0]);
        }

        private byte ROL8(byte b2, int i2) {
            return (byte) ((b2 << i2) | ((b2 & 255) >>> (8 - i2)));
        }

        private int index(int i2, int i3) {
            return (i3 * 5) + i2;
        }

        @Override // org.bouncycastle.crypto.engines.ElephantEngine.Permutation
        public void lfsr_step() {
            byte[] bArr = ElephantEngine.this.next_mask;
            ElephantEngine elephantEngine = ElephantEngine.this;
            int i2 = elephantEngine.BlockSize - 1;
            byte bRotl = elephantEngine.rotl(elephantEngine.current_mask[0]);
            ElephantEngine elephantEngine2 = ElephantEngine.this;
            bArr[i2] = (byte) ((ElephantEngine.this.current_mask[13] << 1) ^ (bRotl ^ elephantEngine2.rotl(elephantEngine2.current_mask[2])));
        }

        @Override // org.bouncycastle.crypto.engines.ElephantEngine.Permutation
        public void permutation(byte[] bArr) {
            for (int i2 = 0; i2 < 18; i2++) {
                KeccakP200Round(bArr, i2);
            }
        }
    }

    public class Dumbo extends Spongent {
        public Dumbo() {
            super(160, 20, 80, (byte) 117);
        }

        @Override // org.bouncycastle.crypto.engines.ElephantEngine.Permutation
        public void lfsr_step() {
            byte[] bArr = ElephantEngine.this.next_mask;
            ElephantEngine elephantEngine = ElephantEngine.this;
            bArr[elephantEngine.BlockSize - 1] = (byte) (((ElephantEngine.this.current_mask[13] & 255) >>> 7) ^ ((((elephantEngine.current_mask[0] & 255) << 3) | ((ElephantEngine.this.current_mask[0] & 255) >>> 5)) ^ ((ElephantEngine.this.current_mask[3] & 255) << 7)));
        }
    }

    public enum ElephantParameters {
        elephant160,
        elephant176,
        elephant200
    }

    public class Jumbo extends Spongent {
        public Jumbo() {
            super(176, 22, 90, (byte) 69);
        }

        @Override // org.bouncycastle.crypto.engines.ElephantEngine.Permutation
        public void lfsr_step() {
            byte[] bArr = ElephantEngine.this.next_mask;
            ElephantEngine elephantEngine = ElephantEngine.this;
            bArr[elephantEngine.BlockSize - 1] = (byte) (((ElephantEngine.this.current_mask[19] & 255) >>> 7) ^ (elephantEngine.rotl(elephantEngine.current_mask[0]) ^ ((ElephantEngine.this.current_mask[3] & 255) << 7)));
        }
    }

    public interface Permutation {
        void lfsr_step();

        void permutation(byte[] bArr);
    }

    public static abstract class Spongent implements Permutation {
        private final byte lfsrIV;
        private final int nBits;
        private final int nRounds;
        private final int nSBox;
        private final byte[] sBoxLayer = {-18, -19, -21, ISO7816.INS_CREATE_FILE, ISO7816.INS_APPEND_RECORD, -31, ISO7816.INS_DELETE_FILE, ByteSourceJsonBootstrapper.UTF8_BOM_1, -25, -22, -24, -27, -23, -20, -29, -26, -34, -35, -37, ISO7816.INS_WRITE_BINARY, ISO7816.INS_WRITE_RECORD, -47, -44, -33, -41, ISO7816.INS_PUT_DATA, ISO7816.INS_LOAD_KEY_FILE, -43, -39, ISO7816.INS_UPDATE_RECORD, -45, ISO7816.INS_UPDATE_BINARY, -66, -67, ByteSourceJsonBootstrapper.UTF8_BOM_2, ISO7816.INS_READ_BINARY, -78, ISO7816.INS_READ_BINARY2, ISO7816.INS_READ_BINARY_STAMPED, -65, -73, -70, -72, -75, -71, PSSSigner.TRAILER_IMPLICIT, ISO7816.INS_READ_RECORD2, ISO7816.INS_READ_RECORD_STAMPED, 14, 13, 11, 0, 2, 1, 4, 15, 7, 10, 8, 5, 9, 12, 3, 6, 46, 45, 43, 32, ISO7816.INS_MSE, 33, ISO7816.INS_CHANGE_CHV, 47, 39, ISO7816.INS_PSO, 40, 37, 41, ISO7816.INS_UNBLOCK_CHV, 35, 38, 30, 29, Ascii.ESC, 16, Ascii.DC2, 17, Ascii.DC4, Ascii.US, Ascii.ETB, 26, Ascii.CAN, Ascii.NAK, Ascii.EM, 28, 19, Ascii.SYN, 78, 77, 75, 64, CVCAFile.CAR_TAG, 65, ISO7816.INS_REHABILITATE_CHV, 79, 71, 74, 72, 69, 73, 76, 67, 70, -2, -3, -5, -16, -14, -15, CBORConstants.BYTE_FALSE, -1, -9, -6, -8, CBORConstants.BYTE_TRUE, -7, -4, -13, -10, 126, 125, 123, ISO7816.INS_MANAGE_CHANNEL, 114, 113, 116, 127, 119, 122, CBORConstants.BYTE_STRING_1BYTE_LEN, 117, CBORConstants.BYTE_STRING_2BYTE_LEN, 124, 115, 118, -82, -83, -85, ISOFileInfo.A0, -94, ISOFileInfo.A1, -92, -81, -89, -86, -88, ISOFileInfo.A5, -87, -84, -93, -90, ISOFileInfo.CHANNEL_SECURITY, ISOFileInfo.ENV_TEMP_EF, ISOFileInfo.SECURITY_ATTR_EXP, -128, -126, ISOFileInfo.DATA_BYTES2, -124, -113, ISOFileInfo.FCI_EXT, ISOFileInfo.LCS_BYTE, -120, ISOFileInfo.PROP_INFO, -119, ISOFileInfo.SECURITY_ATTR_COMPACT, ISOFileInfo.FILE_IDENTIFIER, -122, 94, 93, 91, 80, 82, 81, 84, 95, 87, 90, 88, 85, 89, 92, 83, 86, -98, -99, -101, -112, -110, -111, -108, CBORConstants.BYTE_ARRAY_INDEFINITE, -105, -102, -104, -107, -103, -100, -109, -106, -50, -51, -53, -64, -62, -63, CBORConstants.BYTE_TAG_DECIMAL_FRACTION, -49, -57, ISO7816.INS_GET_DATA, -56, CBORConstants.BYTE_TAG_BIGFLOAT, -55, -52, -61, -58, 62, Base64.padSymbol, 59, ISO7816.INS_DECREASE, ISO7816.INS_INCREASE, 49, ISO7816.INS_DECREASE_STAMPED, 63, 55, 58, 56, 53, 57, 60, 51, 54, 110, 109, 107, CBORConstants.BYTE_EMPTY_STRING, ISOFileInfo.FCP_BYTE, 97, ISOFileInfo.FMD_BYTE, ISOFileInfo.FCI_BYTE, 103, 106, 104, 101, 105, 108, 99, 102};

        public Spongent(int i2, int i3, int i4, byte b2) {
            this.nRounds = i4;
            this.nSBox = i3;
            this.lfsrIV = b2;
            this.nBits = i2;
        }

        @Override // org.bouncycastle.crypto.engines.ElephantEngine.Permutation
        public void permutation(byte[] bArr) {
            int i2;
            byte b2 = this.lfsrIV;
            byte[] bArr2 = new byte[this.nSBox];
            for (int i3 = 0; i3 < this.nRounds; i3++) {
                bArr[0] = (byte) (bArr[0] ^ b2);
                int i4 = this.nSBox - 1;
                int i5 = b2 & 32;
                int i6 = b2 & 64;
                bArr[i4] = (byte) (bArr[i4] ^ ((byte) (((((((((b2 & 1) << 7) | ((b2 & 2) << 5)) | ((b2 & 4) << 3)) | ((b2 & 8) << 1)) | ((b2 & 16) >>> 1)) | (i5 >>> 3)) | (i6 >>> 5)) | ((b2 & 128) >>> 7))));
                b2 = (byte) (((b2 << 1) | ((i6 >>> 6) ^ (i5 >>> 5))) & 127);
                for (int i7 = 0; i7 < this.nSBox; i7++) {
                    bArr[i7] = this.sBoxLayer[bArr[i7] & 255];
                }
                Arrays.fill(bArr2, (byte) 0);
                int i8 = 0;
                while (true) {
                    i2 = this.nSBox;
                    if (i8 < i2) {
                        for (int i9 = 0; i9 < 8; i9++) {
                            int i10 = (i8 << 3) + i9;
                            int i11 = this.nBits;
                            if (i10 != i11 - 1) {
                                i10 = ((i10 * i11) >> 2) % (i11 - 1);
                            }
                            int i12 = i10 >>> 3;
                            bArr2[i12] = (byte) (((((bArr[i8] & 255) >>> i9) & 1) << (i10 & 7)) ^ bArr2[i12]);
                        }
                        i8++;
                    }
                }
                System.arraycopy(bArr2, 0, bArr, 0, i2);
            }
        }
    }

    public ElephantEngine(ElephantParameters elephantParameters) {
        this.KEY_SIZE = 16;
        this.IV_SIZE = 12;
        int iOrdinal = elephantParameters.ordinal();
        if (iOrdinal == 0) {
            this.BlockSize = 20;
            this.instance = new Dumbo();
            this.MAC_SIZE = 8;
            this.algorithmName = "Elephant 160 AEAD";
        } else if (iOrdinal == 1) {
            this.BlockSize = 22;
            this.instance = new Jumbo();
            this.algorithmName = "Elephant 176 AEAD";
            this.MAC_SIZE = 8;
        } else {
            if (iOrdinal != 2) {
                throw new IllegalArgumentException("Invalid parameter settings for Elephant");
            }
            this.BlockSize = 25;
            this.instance = new Delirium();
            this.algorithmName = "Elephant 200 AEAD";
            this.MAC_SIZE = 16;
        }
        int i2 = this.BlockSize;
        this.tag_buffer = new byte[i2];
        this.previous_mask = new byte[i2];
        this.current_mask = new byte[i2];
        this.next_mask = new byte[i2];
        this.buffer = new byte[i2];
        this.previous_outputMessage = new byte[i2];
        setInnerMembers(AEADBaseEngine.ProcessingBufferType.Immediate, AEADBaseEngine.AADOperatorType.Stream, AEADBaseEngine.DataOperatorType.Counter);
    }

    private void absorbAAD() {
        processAADBytes(this.buffer);
        Bytes.xorTo(this.BlockSize, this.next_mask, this.buffer);
        this.instance.permutation(this.buffer);
        Bytes.xorTo(this.BlockSize, this.next_mask, this.buffer);
        Bytes.xorTo(this.BlockSize, this.buffer, this.tag_buffer);
    }

    private void absorbCiphertext() {
        xorTo(this.BlockSize, this.previous_mask, this.next_mask, this.buffer);
        this.instance.permutation(this.buffer);
        xorTo(this.BlockSize, this.previous_mask, this.next_mask, this.buffer);
        Bytes.xorTo(this.BlockSize, this.buffer, this.tag_buffer);
    }

    private void computeCipherBlock(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        System.arraycopy(this.npub, 0, this.buffer, 0, this.IV_SIZE);
        Arrays.fill(this.buffer, this.IV_SIZE, this.BlockSize, (byte) 0);
        xorTo(this.BlockSize, this.current_mask, this.next_mask, this.buffer);
        this.instance.permutation(this.buffer);
        xorTo(this.BlockSize, this.current_mask, this.next_mask, this.buffer);
        Bytes.xorTo(i3, bArr, i2, this.buffer);
        System.arraycopy(this.buffer, 0, bArr2, i4, i3);
    }

    private void lfsr_step() {
        this.instance.lfsr_step();
        System.arraycopy(this.current_mask, 1, this.next_mask, 0, this.BlockSize - 1);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    private void processAADBytes(byte[] bArr) {
        int i2;
        AEADBaseEngine.State state;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.m_state.ord;
        if (i7 != 1) {
            if (i7 == 2) {
                if (this.adOff == this.adlen) {
                    Arrays.fill(bArr, 0, this.BlockSize, (byte) 0);
                    bArr[0] = 1;
                    return;
                }
            } else if (i7 == 5) {
                System.arraycopy(this.expanded_key, 0, this.current_mask, 0, this.BlockSize);
                System.arraycopy(this.npub, 0, bArr, 0, this.IV_SIZE);
                i2 = this.IV_SIZE;
                state = AEADBaseEngine.State.DecAad;
            } else if (i7 == 6) {
                if (this.adOff == this.adlen) {
                    Arrays.fill(bArr, 0, this.BlockSize, (byte) 0);
                    bArr[0] = 1;
                    return;
                }
            }
            i2 = 0;
            i3 = this.BlockSize - i2;
            int i8 = this.adlen;
            i4 = this.adOff;
            i5 = i8 - i4;
            if (i3 <= i5) {
                System.arraycopy(this.ad, i4, bArr, i2, i3);
                this.adOff += i3;
                return;
            }
            if (i5 > 0) {
                System.arraycopy(this.ad, i4, bArr, i2, i5);
                this.adOff += i5;
            }
            int i9 = i5 + i2;
            Arrays.fill(bArr, i9, i2 + i3, (byte) 0);
            bArr[i9] = 1;
            i6 = this.m_state.ord;
            if (i6 != 2) {
                this.m_state = AEADBaseEngine.State.EncData;
            } else {
                if (i6 != 6) {
                    return;
                }
                this.m_state = AEADBaseEngine.State.DecData;
            }
        }
        System.arraycopy(this.expanded_key, 0, this.current_mask, 0, this.BlockSize);
        System.arraycopy(this.npub, 0, bArr, 0, this.IV_SIZE);
        i2 = this.IV_SIZE;
        state = AEADBaseEngine.State.EncAad;
        this.m_state = state;
        i3 = this.BlockSize - i2;
        int i10 = this.adlen;
        i4 = this.adOff;
        i5 = i10 - i4;
        if (i3 <= i5) {
            System.arraycopy(this.ad, i4, bArr, i2, i3);
            this.adOff += i3;
            return;
        }
        if (i5 > 0) {
            System.arraycopy(this.ad, i4, bArr, i2, i5);
            this.adOff += i5;
        }
        int i11 = i5 + i2;
        Arrays.fill(bArr, i11, i2 + i3, (byte) 0);
        bArr[i11] = 1;
        i6 = this.m_state.ord;
        if (i6 != 2) {
            this.m_state = AEADBaseEngine.State.EncData;
        } else {
            if (i6 != 6) {
                return;
            }
            this.m_state = AEADBaseEngine.State.DecData;
        }
    }

    private void processBuffer(byte[] bArr, int i2, byte[] bArr2, int i3, AEADBaseEngine.State state) {
        AEADBaseEngine.State state2 = this.m_state;
        if (state2 == AEADBaseEngine.State.DecInit || state2 == AEADBaseEngine.State.EncInit) {
            processFinalAAD();
        }
        lfsr_step();
        computeCipherBlock(bArr, i2, this.BlockSize, bArr2, i3);
        if (this.nb_its > 0) {
            System.arraycopy(this.previous_outputMessage, 0, this.buffer, 0, this.BlockSize);
            absorbCiphertext();
        }
        if (this.m_state != state) {
            absorbAAD();
        }
        swapMasks();
        this.nb_its++;
    }

    private void processBytes(byte[] bArr, byte[] bArr2, int i2, int i3, int i4, int i5, int i6, int i7) {
        byte[] bArr3 = new byte[this.BlockSize];
        int i8 = this.nb_its;
        int i9 = i2;
        int i10 = 0;
        while (i8 < i3) {
            int i11 = i8 == i4 + (-1) ? i6 - (this.BlockSize * i8) : this.BlockSize;
            lfsr_step();
            if (i8 < i4) {
                computeCipherBlock(bArr, i10, i11, bArr2, i9);
                if (this.forEncryption) {
                    System.arraycopy(this.buffer, 0, bArr3, 0, i11);
                } else {
                    System.arraycopy(bArr, i10, bArr3, 0, i11);
                }
                i9 += i11;
                i10 += i11;
            }
            if (i8 > 0 && i8 <= i5) {
                int i12 = this.BlockSize;
                int i13 = (i8 - 1) * i12;
                if (i13 == i6) {
                    Arrays.fill(this.buffer, 1, i12, (byte) 0);
                    this.buffer[0] = 1;
                } else {
                    int i14 = i6 - i13;
                    if (i12 <= i14) {
                        System.arraycopy(this.previous_outputMessage, 0, this.buffer, 0, i12);
                    } else if (i14 > 0) {
                        System.arraycopy(this.previous_outputMessage, 0, this.buffer, 0, i14);
                        Arrays.fill(this.buffer, i14, this.BlockSize, (byte) 0);
                        this.buffer[i14] = 1;
                    }
                }
                absorbCiphertext();
            }
            i8++;
            if (i8 < i7) {
                absorbAAD();
            }
            swapMasks();
            System.arraycopy(bArr3, 0, this.previous_outputMessage, 0, this.BlockSize);
        }
        this.nb_its = i8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte rotl(byte b2) {
        return (byte) ((b2 << 1) | ((b2 & 255) >>> 7));
    }

    private void swapMasks() {
        byte[] bArr = this.previous_mask;
        this.previous_mask = this.current_mask;
        this.current_mask = this.next_mask;
        this.next_mask = bArr;
    }

    public static void xorTo(int i2, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        for (int i3 = 0; i3 < i2; i3++) {
            bArr3[i3] = (byte) (bArr3[i3] ^ (bArr[i3] ^ bArr2[i3]));
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void checkAAD() {
        int i2 = this.m_state.ord;
        if (i2 == 3) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " cannot process AAD when the length of the ciphertext to be processed exceeds the a block size"));
        }
        if (i2 == 4) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " cannot be reused for encryption"));
        }
        if (i2 == 7) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " cannot process AAD when the length of the plaintext to be processed exceeds the a block size"));
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public boolean checkData(boolean z2) {
        switch (this.m_state.ord) {
            case 1:
            case 2:
            case 3:
                return true;
            case 4:
                throw new IllegalStateException(getAlgorithmName() + " cannot be reused for encryption");
            case 5:
            case 6:
            case 7:
                return false;
            default:
                throw new IllegalStateException(getAlgorithmName() + " needs to be initialized");
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ int doFinal(byte[] bArr, int i2) throws InvalidCipherTextException, IllegalStateException {
        return super.doFinal(bArr, i2);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void finishAAD(AEADBaseEngine.State state, boolean z2) {
        finishAAD2(state);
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
    public int getOutputSize(int i2) {
        int i3 = this.m_state.ord;
        if (i3 == 0) {
            throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " needs call init function before getUpdateOutputSize"));
        }
        if (i3 == 1 || i3 == 2 || i3 == 3) {
            return i2 + this.m_bufPos + this.MAC_SIZE;
        }
        if (i3 == 4 || i3 == 8) {
            return 0;
        }
        return Math.max(0, (i2 + this.m_bufPos) - this.MAC_SIZE);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public int getUpdateOutputSize(int i2) {
        switch (this.m_state.ord) {
            case 0:
                throw new IllegalArgumentException(G$$ExternalSyntheticOutline0.m(new StringBuilder(), this.algorithmName, " needs call init function before getUpdateOutputSize"));
            case 1:
            case 2:
            case 3:
                int i3 = this.m_bufPos + i2;
                return i3 - (i3 % this.BlockSize);
            case 4:
            case 8:
                return 0;
            case 5:
            case 6:
            case 7:
                int iMax = Math.max(0, (this.m_bufPos + i2) - this.MAC_SIZE);
                return iMax - (iMax % this.BlockSize);
            default:
                return Math.max(0, (i2 + this.m_bufPos) - this.MAC_SIZE);
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void init(boolean z2, CipherParameters cipherParameters) {
        super.init(z2, cipherParameters);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void init(byte[] bArr, byte[] bArr2) throws IllegalArgumentException {
        this.npub = bArr2;
        byte[] bArr3 = new byte[this.BlockSize];
        this.expanded_key = bArr3;
        System.arraycopy(bArr, 0, bArr3, 0, this.KEY_SIZE);
        this.instance.permutation(this.expanded_key);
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
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferDecrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        processBuffer(bArr, i2, bArr2, i3, AEADBaseEngine.State.DecData);
        System.arraycopy(bArr, i2, this.previous_outputMessage, 0, this.BlockSize);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processBufferEncrypt(byte[] bArr, int i2, byte[] bArr2, int i3) {
        processBuffer(bArr, i2, bArr2, i3, AEADBaseEngine.State.EncData);
        System.arraycopy(bArr2, i3, this.previous_outputMessage, 0, this.BlockSize);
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
        if (this.adOff == -1) {
            this.ad = ((AEADBaseEngine.StreamAADOperator) this.aadOperator).getBytes();
            this.adOff = 0;
            this.adlen = this.aadOperator.getLen();
            this.aadOperator.reset();
        }
        int i2 = this.m_state.ord;
        if (i2 == 1 || i2 == 5) {
            processAADBytes(this.tag_buffer);
        }
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void processFinalBlock(byte[] bArr, int i2) {
        int len = this.dataOperator.getLen() - (this.forEncryption ? 0 : this.MAC_SIZE);
        processFinalAAD();
        int i3 = this.BlockSize;
        int i4 = len / i3;
        int i5 = i4 + 1;
        int i6 = len % i3 != 0 ? i5 : i4;
        int i7 = (this.IV_SIZE + this.adlen) / i3;
        processBytes(this.m_buf, bArr, i2, Math.max(i4 + 2, i7), i6, i5, len, i7 + 1);
        Bytes.xorTo(this.BlockSize, this.expanded_key, this.tag_buffer);
        this.instance.permutation(this.tag_buffer);
        Bytes.xorTo(this.BlockSize, this.expanded_key, this.tag_buffer);
        System.arraycopy(this.tag_buffer, 0, this.mac, 0, this.MAC_SIZE);
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine, org.bouncycastle.crypto.modes.AEADCipher
    public /* bridge */ /* synthetic */ void reset() {
        super.reset();
    }

    @Override // org.bouncycastle.crypto.engines.AEADBaseEngine
    public void reset(boolean z2) {
        super.reset(z2);
        Arrays.fill(this.tag_buffer, (byte) 0);
        Arrays.fill(this.previous_outputMessage, (byte) 0);
        this.nb_its = 0;
        this.adOff = -1;
    }
}
