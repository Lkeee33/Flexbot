package com.google.zxing.maxicode;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.maxicode.decoder.BitMatrixParser;
import com.google.zxing.maxicode.decoder.DecodedBitStreamParser;
import com.google.zxing.maxicode.decoder.Decoder;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public final class MaxiCodeReader implements Reader {
    private static final int MATRIX_HEIGHT = 33;
    private static final int MATRIX_WIDTH = 30;
    private static final ResultPoint[] NO_POINTS = new ResultPoint[0];
    public final Decoder decoder = new Decoder();

    private static BitMatrix extractPureBits(BitMatrix bitMatrix) throws NotFoundException {
        int i2 = bitMatrix.width;
        int i3 = bitMatrix.height;
        int i4 = -1;
        int i5 = i3;
        int i6 = -1;
        for (int i7 = 0; i7 < i3; i7++) {
            int i8 = 0;
            while (true) {
                int i9 = bitMatrix.rowSize;
                if (i8 < i9) {
                    int i10 = bitMatrix.bits[(i9 * i7) + i8];
                    if (i10 != 0) {
                        if (i7 < i5) {
                            i5 = i7;
                        }
                        if (i7 > i6) {
                            i6 = i7;
                        }
                        int i11 = i8 * 32;
                        if (i11 < i2) {
                            int i12 = 0;
                            while ((i10 << (31 - i12)) == 0) {
                                i12++;
                            }
                            int i13 = i12 + i11;
                            if (i13 < i2) {
                                i2 = i13;
                            }
                        }
                        if (i11 + 31 > i4) {
                            int i14 = 31;
                            while ((i10 >>> i14) == 0) {
                                i14--;
                            }
                            int i15 = i11 + i14;
                            if (i15 > i4) {
                                i4 = i15;
                            }
                        }
                    }
                    i8++;
                }
            }
        }
        int i16 = i4 - i2;
        int i17 = i6 - i5;
        int[] iArr = (i16 < 0 || i17 < 0) ? null : new int[]{i2, i5, i16, i17};
        if (iArr == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i18 = iArr[0];
        int i19 = iArr[1];
        int i20 = iArr[2];
        int i21 = iArr[3];
        BitMatrix bitMatrix2 = new BitMatrix(30, 33);
        for (int i22 = 0; i22 < 33; i22++) {
            int i23 = (((i21 / 2) + (i22 * i21)) / 33) + i19;
            for (int i24 = 0; i24 < 30; i24++) {
                if (bitMatrix.get((((((i22 & 1) * i20) / 2) + ((i20 / 2) + (i24 * i20))) / 30) + i18, i23)) {
                    bitMatrix2.set(i24, i22);
                }
            }
        }
        return bitMatrix2;
    }

    @Override // com.google.zxing.Reader
    public final Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        byte[] bArr;
        if (map == null || !map.containsKey(DecodeHintType.PURE_BARCODE)) {
            throw NotFoundException.getNotFoundInstance();
        }
        BitMatrix bitMatrixExtractPureBits = extractPureBits(binaryBitmap.getBlackMatrix());
        Decoder decoder = this.decoder;
        decoder.getClass();
        byte[] codewords = new BitMatrixParser(bitMatrixExtractPureBits).readCodewords();
        decoder.correctErrors(0, 10, 10, 0, codewords);
        int i2 = codewords[0] & 15;
        if (i2 == 2 || i2 == 3 || i2 == 4) {
            decoder.correctErrors(20, 84, 40, 1, codewords);
            decoder.correctErrors(20, 84, 40, 2, codewords);
            bArr = new byte[94];
        } else {
            if (i2 != 5) {
                throw FormatException.getFormatInstance();
            }
            decoder.correctErrors(20, 68, 56, 1, codewords);
            decoder.correctErrors(20, 68, 56, 2, codewords);
            bArr = new byte[78];
        }
        System.arraycopy(codewords, 0, bArr, 0, 10);
        System.arraycopy(codewords, 20, bArr, 10, bArr.length - 10);
        DecoderResult decoderResultDecode = DecodedBitStreamParser.decode(bArr, i2);
        Result result = new Result(decoderResultDecode.text, decoderResultDecode.rawBytes, NO_POINTS, BarcodeFormat.MAXICODE);
        String str = decoderResultDecode.ecLevel;
        if (str != null) {
            result.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, str);
        }
        return result;
    }

    @Override // com.google.zxing.Reader
    public final void reset() {
    }
}
