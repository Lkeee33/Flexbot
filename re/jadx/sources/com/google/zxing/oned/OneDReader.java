package com.google.zxing.oned;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.LuminanceSource;
import com.google.zxing.NotFoundException;
import com.google.zxing.Reader;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.BitArray;
import com.google.zxing.common.HybridBinarizer;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public abstract class OneDReader implements Reader {
    public static float patternMatchVariance(int[] iArr, int[] iArr2, float f2) {
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            i2 += iArr[i4];
            i3 += iArr2[i4];
        }
        if (i2 < i3) {
            return Float.POSITIVE_INFINITY;
        }
        float f3 = i2;
        float f4 = f3 / i3;
        float f5 = f2 * f4;
        float f6 = 0.0f;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            float f7 = iArr2[i5] * f4;
            float f8 = i6;
            float f9 = f8 > f7 ? f8 - f7 : f7 - f8;
            if (f9 > f5) {
                return Float.POSITIVE_INFINITY;
            }
            f6 += f9;
        }
        return f6 / f3;
    }

    public static void recordPattern(BitArray bitArray, int i2, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i3 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i4 = bitArray.size;
        if (i2 >= i4) {
            throw NotFoundException.getNotFoundInstance();
        }
        boolean z2 = !bitArray.get(i2);
        while (i2 < i4) {
            if (bitArray.get(i2) ^ z2) {
                iArr[i3] = iArr[i3] + 1;
            } else {
                i3++;
                if (i3 == length) {
                    break;
                }
                iArr[i3] = 1;
                z2 = !z2;
            }
            i2++;
        }
        if (i3 != length) {
            if (i3 != length - 1 || i2 != i4) {
                throw NotFoundException.getNotFoundInstance();
            }
        }
    }

    public static void recordPatternInReverse(BitArray bitArray, int i2, int[] iArr) throws NotFoundException {
        int length = iArr.length;
        boolean z2 = bitArray.get(i2);
        while (i2 > 0 && length >= 0) {
            i2--;
            if (bitArray.get(i2) != z2) {
                length--;
                z2 = !z2;
            }
        }
        if (length >= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        recordPattern(bitArray, i2 + 1, iArr);
    }

    @Override // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException {
        HybridBinarizer hybridBinarizer = binaryBitmap.binarizer;
        try {
            return doDecode(binaryBitmap, map);
        } catch (NotFoundException e2) {
            if (map == null || !map.containsKey(DecodeHintType.TRY_HARDER) || !hybridBinarizer.source.isRotateSupported()) {
                throw e2;
            }
            LuminanceSource luminanceSourceRotateCounterClockwise = hybridBinarizer.source.rotateCounterClockwise();
            Result resultDoDecode = doDecode(new BinaryBitmap(new HybridBinarizer(luminanceSourceRotateCounterClockwise)), map);
            Map<ResultMetadataType, Object> map2 = resultDoDecode.resultMetadata;
            int iIntValue = 270;
            if (map2 != null) {
                ResultMetadataType resultMetadataType = ResultMetadataType.ORIENTATION;
                if (map2.containsKey(resultMetadataType)) {
                    iIntValue = (((Integer) map2.get(resultMetadataType)).intValue() + 270) % 360;
                }
            }
            resultDoDecode.putMetadata(ResultMetadataType.ORIENTATION, Integer.valueOf(iIntValue));
            ResultPoint[] resultPointArr = resultDoDecode.resultPoints;
            if (resultPointArr != null) {
                int i2 = luminanceSourceRotateCounterClockwise.height;
                for (int i3 = 0; i3 < resultPointArr.length; i3++) {
                    ResultPoint resultPoint = resultPointArr[i3];
                    resultPointArr[i3] = new ResultPoint((i2 - resultPoint.f3333y) - 1.0f, resultPoint.f3332x);
                }
            }
            return resultDoDecode;
        }
    }

    public abstract Result decodeRow(int i2, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException;

    public final Result doDecode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) throws NotFoundException {
        HybridBinarizer hybridBinarizer;
        int i2;
        Map<DecodeHintType, ?> map2 = map;
        HybridBinarizer hybridBinarizer2 = binaryBitmap.binarizer;
        LuminanceSource luminanceSource = hybridBinarizer2.source;
        int i3 = luminanceSource.width;
        int i4 = luminanceSource.height;
        BitArray bitArray = new BitArray(i3);
        int i5 = i4 >> 1;
        int i6 = 1;
        boolean z2 = map2 != null && map2.containsKey(DecodeHintType.TRY_HARDER);
        int iMax = Math.max(1, i4 >> (z2 ? 8 : 5));
        int i7 = z2 ? i4 : 15;
        int i8 = 0;
        while (i8 < i7) {
            int i9 = i8 + 1;
            int i10 = i9 / 2;
            if ((i8 & 1) != 0) {
                i10 = -i10;
            }
            int i11 = (i10 * iMax) + i5;
            if (i11 < 0 || i11 >= i4) {
                break;
            }
            try {
                bitArray = hybridBinarizer2.getBlackRow(i11, bitArray);
                int i12 = 0;
                while (i12 < 2) {
                    if (i12 == i6) {
                        bitArray.reverse();
                        if (map2 != null) {
                            DecodeHintType decodeHintType = DecodeHintType.NEED_RESULT_POINT_CALLBACK;
                            if (map2.containsKey(decodeHintType)) {
                                EnumMap enumMap = new EnumMap(DecodeHintType.class);
                                enumMap.putAll(map2);
                                enumMap.remove(decodeHintType);
                                map2 = enumMap;
                            }
                        }
                    }
                    try {
                        Result resultDecodeRow = decodeRow(i11, bitArray, map2);
                        if (i12 == i6) {
                            try {
                                resultDecodeRow.putMetadata(ResultMetadataType.ORIENTATION, 180);
                                ResultPoint[] resultPointArr = resultDecodeRow.resultPoints;
                                if (resultPointArr != null) {
                                    i2 = i6;
                                    float f2 = i3;
                                    hybridBinarizer = hybridBinarizer2;
                                    try {
                                        ResultPoint resultPoint = resultPointArr[0];
                                        try {
                                            resultPointArr[0] = new ResultPoint((f2 - resultPoint.f3332x) - 1.0f, resultPoint.f3333y);
                                            ResultPoint resultPoint2 = resultPointArr[i2];
                                            resultPointArr[i2] = new ResultPoint((f2 - resultPoint2.f3332x) - 1.0f, resultPoint2.f3333y);
                                        } catch (ReaderException unused) {
                                            continue;
                                            i12++;
                                            map2 = map2;
                                            i6 = i2;
                                            hybridBinarizer2 = hybridBinarizer;
                                        }
                                    } catch (ReaderException unused2) {
                                    }
                                }
                            } catch (ReaderException unused3) {
                                hybridBinarizer = hybridBinarizer2;
                                i2 = i6;
                            }
                        }
                        return resultDecodeRow;
                    } catch (ReaderException unused4) {
                        hybridBinarizer = hybridBinarizer2;
                        i2 = i6;
                    }
                }
            } catch (NotFoundException unused5) {
            }
            i8 = i9;
            i6 = i6;
            hybridBinarizer2 = hybridBinarizer2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    @Override // com.google.zxing.Reader
    public void reset() {
    }
}
