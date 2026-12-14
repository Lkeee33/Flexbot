package org.apache.commons.codec.binary;

import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.google.common.base.Ascii;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import net.sf.scuba.smartcards.ISO7816;
import org.jmrtd.lds.CVCAFile;

/* JADX INFO: loaded from: classes20.dex */
public class Base32 extends BaseNCodec {
    private static final int BITS_PER_ENCODED_BYTE = 5;
    private static final int BYTES_PER_ENCODED_BLOCK = 8;
    private static final int BYTES_PER_UNENCODED_BLOCK = 5;
    private static final byte[] CHUNK_SEPARATOR = {13, 10};
    private static final byte[] DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, -1, -1, 26, Ascii.ESC, 28, 29, 30, Ascii.US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM};
    private static final byte[] ENCODE_TABLE = {65, CVCAFile.CAR_TAG, 67, ISO7816.INS_REHABILITATE_CHV, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55};
    private static final byte[] HEX_DECODE_TABLE = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, 26, Ascii.ESC, 28, 29, 30, Ascii.US, 32};
    private static final byte[] HEX_ENCODE_TABLE = {ISO7816.INS_DECREASE, 49, ISO7816.INS_INCREASE, 51, ISO7816.INS_DECREASE_STAMPED, 53, 54, 55, 56, 57, 65, CVCAFile.CAR_TAG, 67, ISO7816.INS_REHABILITATE_CHV, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};
    private static final int MASK_5BITS = 31;
    private long bitWorkArea;
    private final int decodeSize;
    private final byte[] decodeTable;
    private final int encodeSize;
    private final byte[] encodeTable;
    private final byte[] lineSeparator;

    public Base32() {
        this(false);
    }

    public Base32(int i2) {
        this(i2, CHUNK_SEPARATOR);
    }

    public Base32(int i2, byte[] bArr) {
        this(i2, bArr, false);
    }

    public Base32(int i2, byte[] bArr, boolean z2) {
        super(5, 8, i2, bArr == null ? 0 : bArr.length);
        if (z2) {
            this.encodeTable = HEX_ENCODE_TABLE;
            this.decodeTable = HEX_DECODE_TABLE;
        } else {
            this.encodeTable = ENCODE_TABLE;
            this.decodeTable = DECODE_TABLE;
        }
        if (i2 <= 0) {
            this.encodeSize = 8;
            this.lineSeparator = null;
        } else {
            if (bArr == null) {
                throw new IllegalArgumentException(Transition$$ExternalSyntheticLambda2.m(i2, "lineLength ", " > 0, but lineSeparator is null"));
            }
            if (containsAlphabetOrPad(bArr)) {
                throw new IllegalArgumentException(GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("lineSeparator must not contain Base32 characters: [", StringUtils.newStringUtf8(bArr), "]"));
            }
            this.encodeSize = bArr.length + 8;
            byte[] bArr2 = new byte[bArr.length];
            this.lineSeparator = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
        this.decodeSize = this.encodeSize - 1;
    }

    public Base32(boolean z2) {
        this(0, null, z2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0092  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void decode(byte[] bArr, int i2, int i3) {
        byte b2;
        if (this.eof) {
            return;
        }
        ?? r2 = 1;
        if (i3 < 0) {
            this.eof = true;
        }
        int i4 = 0;
        int i5 = i2;
        while (i4 < i3) {
            int i6 = i5 + 1;
            byte b3 = bArr[i5];
            if (b3 == 61) {
                this.eof = r2;
                break;
            }
            ensureBufferSize(this.decodeSize);
            if (b3 >= 0) {
                byte[] bArr2 = this.decodeTable;
                if (b3 < bArr2.length && (b2 = bArr2[b3]) >= 0) {
                    int i7 = (this.modulus + r2) % 8;
                    this.modulus = i7;
                    long j2 = (this.bitWorkArea << 5) + ((long) b2);
                    this.bitWorkArea = j2;
                    if (i7 == 0) {
                        byte[] bArr3 = this.buffer;
                        int i8 = this.pos;
                        int i9 = i8 + 1;
                        this.pos = i9;
                        bArr3[i8] = (byte) ((j2 >> 32) & 255);
                        int i10 = i8 + 2;
                        this.pos = i10;
                        bArr3[i9] = (byte) ((j2 >> 24) & 255);
                        int i11 = i8 + 3;
                        this.pos = i11;
                        bArr3[i10] = (byte) ((j2 >> 16) & 255);
                        int i12 = i8 + 4;
                        this.pos = i12;
                        bArr3[i11] = (byte) ((j2 >> 8) & 255);
                        this.pos = i8 + 5;
                        bArr3[i12] = (byte) (j2 & 255);
                    }
                }
            }
            i4++;
            i5 = i6;
            r2 = r2;
        }
        ?? r17 = r2;
        if (!this.eof || this.modulus < 2) {
            return;
        }
        ensureBufferSize(this.decodeSize);
        switch (this.modulus) {
            case 2:
                byte[] bArr4 = this.buffer;
                int i13 = this.pos;
                this.pos = i13 + 1;
                bArr4[i13] = (byte) ((this.bitWorkArea >> 2) & 255);
                break;
            case 3:
                byte[] bArr5 = this.buffer;
                int i14 = this.pos;
                this.pos = i14 + 1;
                bArr5[i14] = (byte) ((this.bitWorkArea >> 7) & 255);
                break;
            case 4:
                long j3 = this.bitWorkArea;
                long j4 = j3 >> 4;
                this.bitWorkArea = j4;
                byte[] bArr6 = this.buffer;
                int i15 = this.pos;
                int i16 = i15 + 1;
                this.pos = i16;
                bArr6[i15] = (byte) ((j3 >> 12) & 255);
                this.pos = i15 + 2;
                bArr6[i16] = (byte) (j4 & 255);
                break;
            case 5:
                long j5 = this.bitWorkArea;
                long j6 = j5 >> (r17 == true ? 1L : 0L);
                this.bitWorkArea = j6;
                byte[] bArr7 = this.buffer;
                int i17 = this.pos;
                int i18 = i17 + 1;
                this.pos = i18;
                bArr7[i17] = (byte) ((j5 >> 17) & 255);
                int i19 = i17 + 2;
                this.pos = i19;
                bArr7[i18] = (byte) ((j5 >> 9) & 255);
                this.pos = i17 + 3;
                bArr7[i19] = (byte) (j6 & 255);
                break;
            case 6:
                long j7 = this.bitWorkArea;
                long j8 = j7 >> 6;
                this.bitWorkArea = j8;
                byte[] bArr8 = this.buffer;
                int i20 = this.pos;
                int i21 = i20 + 1;
                this.pos = i21;
                bArr8[i20] = (byte) ((j7 >> 22) & 255);
                int i22 = i20 + 2;
                this.pos = i22;
                bArr8[i21] = (byte) ((j7 >> 14) & 255);
                this.pos = i20 + 3;
                bArr8[i22] = (byte) (j8 & 255);
                break;
            case 7:
                long j9 = this.bitWorkArea;
                long j10 = j9 >> 3;
                this.bitWorkArea = j10;
                byte[] bArr9 = this.buffer;
                int i23 = this.pos;
                int i24 = i23 + 1;
                this.pos = i24;
                bArr9[i23] = (byte) ((j9 >> 27) & 255);
                int i25 = i23 + 2;
                this.pos = i25;
                bArr9[i24] = (byte) ((j9 >> 19) & 255);
                int i26 = i23 + 3;
                this.pos = i26;
                bArr9[i25] = (byte) ((j9 >> 11) & 255);
                this.pos = i23 + 4;
                bArr9[i26] = (byte) (j10 & 255);
                break;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public void encode(byte[] bArr, int i2, int i3) {
        int i4;
        if (this.eof) {
            return;
        }
        if (i3 >= 0) {
            int i5 = i2;
            int i6 = 0;
            while (i6 < i3) {
                ensureBufferSize(this.encodeSize);
                int i7 = (this.modulus + 1) % 5;
                this.modulus = i7;
                int i8 = i5 + 1;
                int i9 = bArr[i5];
                if (i9 < 0) {
                    i9 += 256;
                }
                long j2 = (this.bitWorkArea << 8) + ((long) i9);
                this.bitWorkArea = j2;
                if (i7 == 0) {
                    byte[] bArr2 = this.buffer;
                    int i10 = this.pos;
                    int i11 = i10 + 1;
                    this.pos = i11;
                    byte[] bArr3 = this.encodeTable;
                    bArr2[i10] = bArr3[((int) (j2 >> 35)) & 31];
                    int i12 = i10 + 2;
                    this.pos = i12;
                    i4 = i8;
                    bArr2[i11] = bArr3[((int) (j2 >> 30)) & 31];
                    int i13 = i10 + 3;
                    this.pos = i13;
                    bArr2[i12] = bArr3[((int) (j2 >> 25)) & 31];
                    int i14 = i10 + 4;
                    this.pos = i14;
                    bArr2[i13] = bArr3[((int) (j2 >> 20)) & 31];
                    int i15 = i10 + 5;
                    this.pos = i15;
                    bArr2[i14] = bArr3[((int) (j2 >> 15)) & 31];
                    int i16 = i10 + 6;
                    this.pos = i16;
                    bArr2[i15] = bArr3[((int) (j2 >> 10)) & 31];
                    int i17 = i10 + 7;
                    this.pos = i17;
                    bArr2[i16] = bArr3[((int) (j2 >> 5)) & 31];
                    int i18 = i10 + 8;
                    this.pos = i18;
                    bArr2[i17] = bArr3[((int) j2) & 31];
                    int i19 = this.currentLinePos + 8;
                    this.currentLinePos = i19;
                    int i20 = this.lineLength;
                    if (i20 > 0 && i20 <= i19) {
                        byte[] bArr4 = this.lineSeparator;
                        System.arraycopy(bArr4, 0, bArr2, i18, bArr4.length);
                        this.pos += this.lineSeparator.length;
                        this.currentLinePos = 0;
                    }
                } else {
                    i4 = i8;
                }
                i6++;
                i5 = i4;
            }
            return;
        }
        this.eof = true;
        if (this.modulus == 0 && this.lineLength == 0) {
            return;
        }
        ensureBufferSize(this.encodeSize);
        int i21 = this.pos;
        int i22 = this.modulus;
        if (i22 == 1) {
            byte[] bArr5 = this.buffer;
            int i23 = i21 + 1;
            this.pos = i23;
            byte[] bArr6 = this.encodeTable;
            long j3 = this.bitWorkArea;
            bArr5[i21] = bArr6[((int) (j3 >> 3)) & 31];
            int i24 = i21 + 2;
            this.pos = i24;
            bArr5[i23] = bArr6[((int) (j3 << 2)) & 31];
            int i25 = i21 + 3;
            this.pos = i25;
            bArr5[i24] = kotlin.io.encoding.Base64.padSymbol;
            int i26 = i21 + 4;
            this.pos = i26;
            bArr5[i25] = kotlin.io.encoding.Base64.padSymbol;
            int i27 = i21 + 5;
            this.pos = i27;
            bArr5[i26] = kotlin.io.encoding.Base64.padSymbol;
            int i28 = i21 + 6;
            this.pos = i28;
            bArr5[i27] = kotlin.io.encoding.Base64.padSymbol;
            int i29 = i21 + 7;
            this.pos = i29;
            bArr5[i28] = kotlin.io.encoding.Base64.padSymbol;
            this.pos = i21 + 8;
            bArr5[i29] = kotlin.io.encoding.Base64.padSymbol;
        } else if (i22 == 2) {
            byte[] bArr7 = this.buffer;
            int i30 = i21 + 1;
            this.pos = i30;
            byte[] bArr8 = this.encodeTable;
            long j4 = this.bitWorkArea;
            bArr7[i21] = bArr8[((int) (j4 >> 11)) & 31];
            int i31 = i21 + 2;
            this.pos = i31;
            bArr7[i30] = bArr8[((int) (j4 >> 6)) & 31];
            int i32 = i21 + 3;
            this.pos = i32;
            bArr7[i31] = bArr8[((int) (j4 >> 1)) & 31];
            int i33 = i21 + 4;
            this.pos = i33;
            bArr7[i32] = bArr8[((int) (j4 << 4)) & 31];
            int i34 = i21 + 5;
            this.pos = i34;
            bArr7[i33] = kotlin.io.encoding.Base64.padSymbol;
            int i35 = i21 + 6;
            this.pos = i35;
            bArr7[i34] = kotlin.io.encoding.Base64.padSymbol;
            int i36 = i21 + 7;
            this.pos = i36;
            bArr7[i35] = kotlin.io.encoding.Base64.padSymbol;
            this.pos = i21 + 8;
            bArr7[i36] = kotlin.io.encoding.Base64.padSymbol;
        } else if (i22 == 3) {
            byte[] bArr9 = this.buffer;
            int i37 = i21 + 1;
            this.pos = i37;
            byte[] bArr10 = this.encodeTable;
            long j5 = this.bitWorkArea;
            bArr9[i21] = bArr10[((int) (j5 >> 19)) & 31];
            int i38 = i21 + 2;
            this.pos = i38;
            bArr9[i37] = bArr10[((int) (j5 >> 14)) & 31];
            int i39 = i21 + 3;
            this.pos = i39;
            bArr9[i38] = bArr10[((int) (j5 >> 9)) & 31];
            int i40 = i21 + 4;
            this.pos = i40;
            bArr9[i39] = bArr10[((int) (j5 >> 4)) & 31];
            int i41 = i21 + 5;
            this.pos = i41;
            bArr9[i40] = bArr10[((int) (j5 << 1)) & 31];
            int i42 = i21 + 6;
            this.pos = i42;
            bArr9[i41] = kotlin.io.encoding.Base64.padSymbol;
            int i43 = i21 + 7;
            this.pos = i43;
            bArr9[i42] = kotlin.io.encoding.Base64.padSymbol;
            this.pos = i21 + 8;
            bArr9[i43] = kotlin.io.encoding.Base64.padSymbol;
        } else if (i22 == 4) {
            byte[] bArr11 = this.buffer;
            int i44 = i21 + 1;
            this.pos = i44;
            byte[] bArr12 = this.encodeTable;
            long j6 = this.bitWorkArea;
            bArr11[i21] = bArr12[((int) (j6 >> 27)) & 31];
            int i45 = i21 + 2;
            this.pos = i45;
            bArr11[i44] = bArr12[((int) (j6 >> 22)) & 31];
            int i46 = i21 + 3;
            this.pos = i46;
            bArr11[i45] = bArr12[((int) (j6 >> 17)) & 31];
            int i47 = i21 + 4;
            this.pos = i47;
            bArr11[i46] = bArr12[((int) (j6 >> 12)) & 31];
            int i48 = i21 + 5;
            this.pos = i48;
            bArr11[i47] = bArr12[((int) (j6 >> 7)) & 31];
            int i49 = i21 + 6;
            this.pos = i49;
            bArr11[i48] = bArr12[((int) (j6 >> 2)) & 31];
            int i50 = i21 + 7;
            this.pos = i50;
            bArr11[i49] = bArr12[((int) (j6 << 3)) & 31];
            this.pos = i21 + 8;
            bArr11[i50] = kotlin.io.encoding.Base64.padSymbol;
        }
        int i51 = this.currentLinePos;
        int i52 = this.pos;
        int i53 = (i52 - i21) + i51;
        this.currentLinePos = i53;
        if (this.lineLength <= 0 || i53 <= 0) {
            return;
        }
        byte[] bArr13 = this.lineSeparator;
        System.arraycopy(bArr13, 0, this.buffer, i52, bArr13.length);
        this.pos += this.lineSeparator.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    public boolean isInAlphabet(byte b2) {
        if (b2 < 0) {
            return false;
        }
        byte[] bArr = this.decodeTable;
        return b2 < bArr.length && bArr[b2] != -1;
    }
}
