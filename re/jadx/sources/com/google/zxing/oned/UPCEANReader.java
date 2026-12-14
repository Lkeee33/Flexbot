package com.google.zxing.oned;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.accesspoint.security.commons.CryptoConstants;
import com.amazon.bivisandroidkeyattestationsource.Constants;
import com.amazon.rabbit.android.accessinformation.citibox.CitiboxBleTimeline;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amazon.rabbit.android.onroad.core.groupstops.IndiaGroupStopsGateImpl;
import com.amazon.rabbit.android.scanner.CameraScanMetricsHelper;
import com.amplifyframework.ui.liveness.ml.FaceDetector;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import com.google.zxing.Result;
import com.google.zxing.ResultMetadataType;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.BitArray;
import io.rsocket.kotlin.RSocketError;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes15.dex */
public abstract class UPCEANReader extends OneDReader {
    static final int[][] L_AND_G_PATTERNS;
    static final int[][] L_PATTERNS;
    private static final float MAX_AVG_VARIANCE = 0.48f;
    private static final float MAX_INDIVIDUAL_VARIANCE = 0.7f;
    static final int[] START_END_PATTERN = {1, 1, 1};
    static final int[] MIDDLE_PATTERN = {1, 1, 1, 1, 1};
    public final StringBuilder decodeRowStringBuffer = new StringBuilder(20);
    public final UPCEANExtensionSupport extensionReader = new UPCEANExtensionSupport();
    public final EANManufacturerOrgSupport eanManSupport = new EANManufacturerOrgSupport();

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        L_PATTERNS = iArr;
        int[][] iArr2 = new int[20][];
        L_AND_G_PATTERNS = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i2 = 10; i2 < 20; i2++) {
            int[] iArr3 = L_PATTERNS[i2 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i3 = 0; i3 < iArr3.length; i3++) {
                iArr4[i3] = iArr3[(iArr3.length - i3) - 1];
            }
            L_AND_G_PATTERNS[i2] = iArr4;
        }
    }

    public static boolean checkStandardUPCEANChecksum(CharSequence charSequence) throws FormatException {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i2 = 0;
        for (int i3 = length - 2; i3 >= 0; i3 -= 2) {
            int iCharAt = charSequence.charAt(i3) - '0';
            if (iCharAt < 0 || iCharAt > 9) {
                throw FormatException.getFormatInstance();
            }
            i2 += iCharAt;
        }
        int i4 = i2 * 3;
        for (int i5 = length - 1; i5 >= 0; i5 -= 2) {
            int iCharAt2 = charSequence.charAt(i5) - '0';
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                throw FormatException.getFormatInstance();
            }
            i4 += iCharAt2;
        }
        return i4 % 10 == 0;
    }

    public static int decodeDigit(BitArray bitArray, int[] iArr, int i2, int[][] iArr2) throws NotFoundException {
        OneDReader.recordPattern(bitArray, i2, iArr);
        int length = iArr2.length;
        float f2 = MAX_AVG_VARIANCE;
        int i3 = -1;
        for (int i4 = 0; i4 < length; i4++) {
            float fPatternMatchVariance = OneDReader.patternMatchVariance(iArr, iArr2[i4], 0.7f);
            if (fPatternMatchVariance < f2) {
                i3 = i4;
                f2 = fPatternMatchVariance;
            }
        }
        if (i3 >= 0) {
            return i3;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] findGuardPattern(BitArray bitArray, int i2, boolean z2, int[] iArr) throws NotFoundException {
        return findGuardPattern(bitArray, i2, z2, iArr, new int[iArr.length]);
    }

    private static int[] findGuardPattern(BitArray bitArray, int i2, boolean z2, int[] iArr, int[] iArr2) throws NotFoundException {
        int length = iArr.length;
        int i3 = bitArray.size;
        int nextUnset = z2 ? bitArray.getNextUnset(i2) : bitArray.getNextSet(i2);
        boolean z3 = z2;
        int i4 = 0;
        int i5 = nextUnset;
        while (nextUnset < i3) {
            if (bitArray.get(nextUnset) ^ z3) {
                iArr2[i4] = iArr2[i4] + 1;
            } else {
                int i6 = length - 1;
                if (i4 != i6) {
                    i4++;
                } else {
                    if (OneDReader.patternMatchVariance(iArr2, iArr, 0.7f) < MAX_AVG_VARIANCE) {
                        return new int[]{i5, nextUnset};
                    }
                    i5 += iArr2[0] + iArr2[1];
                    int i7 = length - 2;
                    System.arraycopy(iArr2, 2, iArr2, 0, i7);
                    iArr2[i7] = 0;
                    iArr2[i6] = 0;
                    i4--;
                }
                iArr2[i4] = 1;
                z3 = !z3;
            }
            nextUnset++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static int[] findStartGuardPattern(BitArray bitArray) throws NotFoundException {
        int[] iArr = new int[START_END_PATTERN.length];
        int[] iArrFindGuardPattern = null;
        boolean zIsRange = false;
        int i2 = 0;
        while (!zIsRange) {
            int[] iArr2 = START_END_PATTERN;
            Arrays.fill(iArr, 0, iArr2.length, 0);
            iArrFindGuardPattern = findGuardPattern(bitArray, i2, false, iArr2, iArr);
            int i3 = iArrFindGuardPattern[0];
            int i4 = iArrFindGuardPattern[1];
            int i5 = i3 - (i4 - i3);
            if (i5 >= 0) {
                zIsRange = bitArray.isRange(i5, i3);
            }
            i2 = i4;
        }
        return iArrFindGuardPattern;
    }

    public boolean checkChecksum(String str) throws FormatException {
        return checkStandardUPCEANChecksum(str);
    }

    public int[] decodeEnd(int i2, BitArray bitArray) throws NotFoundException {
        return findGuardPattern(bitArray, i2, false, START_END_PATTERN);
    }

    public abstract int decodeMiddle(BitArray bitArray, int[] iArr, StringBuilder sb) throws NotFoundException;

    @Override // com.google.zxing.oned.OneDReader
    public Result decodeRow(int i2, BitArray bitArray, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        return decodeRow(i2, bitArray, findStartGuardPattern(bitArray), map);
    }

    public Result decodeRow(int i2, BitArray bitArray, int[] iArr, Map<DecodeHintType, ?> map) throws NotFoundException, ChecksumException, FormatException {
        int length;
        String str = null;
        ResultPointCallback resultPointCallback = map == null ? null : (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint((iArr[0] + iArr[1]) / 2.0f, i2));
        }
        StringBuilder sb = this.decodeRowStringBuffer;
        sb.setLength(0);
        int iDecodeMiddle = decodeMiddle(bitArray, iArr, sb);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint(iDecodeMiddle, i2));
        }
        int[] iArrDecodeEnd = decodeEnd(iDecodeMiddle, bitArray);
        if (resultPointCallback != null) {
            resultPointCallback.foundPossibleResultPoint(new ResultPoint((iArrDecodeEnd[0] + iArrDecodeEnd[1]) / 2.0f, i2));
        }
        int i3 = iArrDecodeEnd[1];
        int i4 = (i3 - iArrDecodeEnd[0]) + i3;
        if (i4 >= bitArray.size || !bitArray.isRange(i3, i4)) {
            throw NotFoundException.getNotFoundInstance();
        }
        String string = sb.toString();
        if (string.length() < 8) {
            throw FormatException.getFormatInstance();
        }
        if (!checkChecksum(string)) {
            throw ChecksumException.getChecksumInstance();
        }
        float f2 = (iArr[1] + iArr[0]) / 2.0f;
        float f3 = (iArrDecodeEnd[1] + iArrDecodeEnd[0]) / 2.0f;
        BarcodeFormat barcodeFormat = getBarcodeFormat();
        float f4 = i2;
        Result result = new Result(string, null, new ResultPoint[]{new ResultPoint(f2, f4), new ResultPoint(f3, f4)}, barcodeFormat);
        try {
            Result resultDecodeRow = this.extensionReader.decodeRow(bitArray, i2, iArrDecodeEnd[1]);
            result.putMetadata(ResultMetadataType.UPC_EAN_EXTENSION, resultDecodeRow.text);
            Map<ResultMetadataType, Object> map2 = resultDecodeRow.resultMetadata;
            if (map2 != null) {
                Map<ResultMetadataType, Object> map3 = result.resultMetadata;
                if (map3 == null) {
                    result.resultMetadata = map2;
                } else {
                    map3.putAll(map2);
                }
            }
            ResultPoint[] resultPointArr = resultDecodeRow.resultPoints;
            ResultPoint[] resultPointArr2 = result.resultPoints;
            if (resultPointArr2 == null) {
                result.resultPoints = resultPointArr;
            } else if (resultPointArr != null && resultPointArr.length > 0) {
                ResultPoint[] resultPointArr3 = new ResultPoint[resultPointArr2.length + resultPointArr.length];
                System.arraycopy(resultPointArr2, 0, resultPointArr3, 0, resultPointArr2.length);
                System.arraycopy(resultPointArr, 0, resultPointArr3, resultPointArr2.length, resultPointArr.length);
                result.resultPoints = resultPointArr3;
            }
            length = resultDecodeRow.text.length();
        } catch (ReaderException unused) {
            length = 0;
        }
        int[] iArr2 = map == null ? null : (int[]) map.get(DecodeHintType.ALLOWED_EAN_EXTENSIONS);
        if (iArr2 != null) {
            int length2 = iArr2.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (length == iArr2[i5]) {
                    break;
                }
                i5++;
            }
        }
        if (barcodeFormat == BarcodeFormat.EAN_13 || barcodeFormat == BarcodeFormat.UPC_A) {
            EANManufacturerOrgSupport eANManufacturerOrgSupport = this.eanManSupport;
            synchronized (eANManufacturerOrgSupport) {
                if (eANManufacturerOrgSupport.ranges.isEmpty()) {
                    eANManufacturerOrgSupport.add(new int[]{0, 19}, "US/CA");
                    eANManufacturerOrgSupport.add(new int[]{30, 39}, "US");
                    eANManufacturerOrgSupport.add(new int[]{60, 139}, "US/CA");
                    eANManufacturerOrgSupport.add(new int[]{300, 379}, "FR");
                    eANManufacturerOrgSupport.add(new int[]{380}, "BG");
                    eANManufacturerOrgSupport.add(new int[]{383}, "SI");
                    eANManufacturerOrgSupport.add(new int[]{385}, "HR");
                    eANManufacturerOrgSupport.add(new int[]{387}, "BA");
                    eANManufacturerOrgSupport.add(new int[]{400, 440}, "DE");
                    eANManufacturerOrgSupport.add(new int[]{450, 459}, "JP");
                    eANManufacturerOrgSupport.add(new int[]{460, 469}, "RU");
                    eANManufacturerOrgSupport.add(new int[]{471}, "TW");
                    eANManufacturerOrgSupport.add(new int[]{474}, "EE");
                    eANManufacturerOrgSupport.add(new int[]{475}, "LV");
                    eANManufacturerOrgSupport.add(new int[]{476}, "AZ");
                    eANManufacturerOrgSupport.add(new int[]{477}, "LT");
                    eANManufacturerOrgSupport.add(new int[]{478}, "UZ");
                    eANManufacturerOrgSupport.add(new int[]{479}, "LK");
                    eANManufacturerOrgSupport.add(new int[]{480}, "PH");
                    eANManufacturerOrgSupport.add(new int[]{481}, "BY");
                    eANManufacturerOrgSupport.add(new int[]{482}, "UA");
                    eANManufacturerOrgSupport.add(new int[]{484}, "MD");
                    eANManufacturerOrgSupport.add(new int[]{485}, "AM");
                    eANManufacturerOrgSupport.add(new int[]{486}, "GE");
                    eANManufacturerOrgSupport.add(new int[]{487}, "KZ");
                    eANManufacturerOrgSupport.add(new int[]{489}, "HK");
                    eANManufacturerOrgSupport.add(new int[]{490, 499}, "JP");
                    eANManufacturerOrgSupport.add(new int[]{500, 509}, "GB");
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.SYNC_PROVIDER_DETAILS_DOCUMENT}, "GR");
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.SYNC_CONFIG}, "LB");
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.SYNC_INSTANT_OFFERS}, "CY");
                    eANManufacturerOrgSupport.add(new int[]{531}, "MK");
                    eANManufacturerOrgSupport.add(new int[]{535}, "MT");
                    eANManufacturerOrgSupport.add(new int[]{539}, "IE");
                    eANManufacturerOrgSupport.add(new int[]{540, 549}, "BE/LU");
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.SYNC_CANCELLED}, "PT");
                    eANManufacturerOrgSupport.add(new int[]{569}, "IS");
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.SYNC_ITINERARY_PARSE_ERROR, 579}, "DK");
                    eANManufacturerOrgSupport.add(new int[]{590}, "PL");
                    eANManufacturerOrgSupport.add(new int[]{594}, "RO");
                    eANManufacturerOrgSupport.add(new int[]{599}, "HU");
                    eANManufacturerOrgSupport.add(new int[]{600, 601}, "ZA");
                    eANManufacturerOrgSupport.add(new int[]{603}, "GH");
                    eANManufacturerOrgSupport.add(new int[]{TypedValues.MotionType.TYPE_DRAW_PATH}, "BH");
                    eANManufacturerOrgSupport.add(new int[]{TypedValues.MotionType.TYPE_POLAR_RELATIVETO}, "MU");
                    eANManufacturerOrgSupport.add(new int[]{TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE}, "MA");
                    eANManufacturerOrgSupport.add(new int[]{613}, "DZ");
                    eANManufacturerOrgSupport.add(new int[]{616}, "KE");
                    eANManufacturerOrgSupport.add(new int[]{618}, "CI");
                    eANManufacturerOrgSupport.add(new int[]{619}, "TN");
                    eANManufacturerOrgSupport.add(new int[]{621}, "SY");
                    eANManufacturerOrgSupport.add(new int[]{622}, "EG");
                    eANManufacturerOrgSupport.add(new int[]{624}, "LY");
                    eANManufacturerOrgSupport.add(new int[]{625}, "JO");
                    eANManufacturerOrgSupport.add(new int[]{626}, "IR");
                    eANManufacturerOrgSupport.add(new int[]{627}, "KW");
                    eANManufacturerOrgSupport.add(new int[]{628}, "SA");
                    eANManufacturerOrgSupport.add(new int[]{629}, "AE");
                    eANManufacturerOrgSupport.add(new int[]{640, 649}, "FI");
                    eANManufacturerOrgSupport.add(new int[]{690, 695}, "CN");
                    eANManufacturerOrgSupport.add(new int[]{700, Constants.KM_TAG_ATTESTATION_APPLICATION_ID}, "NO");
                    eANManufacturerOrgSupport.add(new int[]{729}, "IL");
                    eANManufacturerOrgSupport.add(new int[]{730, 739}, "SE");
                    eANManufacturerOrgSupport.add(new int[]{740}, "GT");
                    eANManufacturerOrgSupport.add(new int[]{741}, "SV");
                    eANManufacturerOrgSupport.add(new int[]{742}, "HN");
                    eANManufacturerOrgSupport.add(new int[]{743}, "NI");
                    eANManufacturerOrgSupport.add(new int[]{744}, "CR");
                    eANManufacturerOrgSupport.add(new int[]{745}, "PA");
                    eANManufacturerOrgSupport.add(new int[]{746}, "DO");
                    eANManufacturerOrgSupport.add(new int[]{750}, "MX");
                    eANManufacturerOrgSupport.add(new int[]{754, 755}, "CA");
                    eANManufacturerOrgSupport.add(new int[]{759}, "VE");
                    eANManufacturerOrgSupport.add(new int[]{760, RSocketError.Custom.MinAllowedCode}, "CH");
                    eANManufacturerOrgSupport.add(new int[]{770}, "CO");
                    eANManufacturerOrgSupport.add(new int[]{773}, "UY");
                    eANManufacturerOrgSupport.add(new int[]{775}, "PE");
                    eANManufacturerOrgSupport.add(new int[]{777}, "BO");
                    eANManufacturerOrgSupport.add(new int[]{779}, CameraScanMetricsHelper.SCANNER_TYPE_AR);
                    eANManufacturerOrgSupport.add(new int[]{780}, "CL");
                    eANManufacturerOrgSupport.add(new int[]{784}, "PY");
                    eANManufacturerOrgSupport.add(new int[]{785}, "PE");
                    eANManufacturerOrgSupport.add(new int[]{786}, CryptoConstants.EC_ALGORITHM);
                    eANManufacturerOrgSupport.add(new int[]{789, 790}, CitiboxBleTimeline.BLE_READY);
                    eANManufacturerOrgSupport.add(new int[]{ErrorCode.AUTHENTICATION_FAILURE, 839}, "IT");
                    eANManufacturerOrgSupport.add(new int[]{840, 849}, "ES");
                    eANManufacturerOrgSupport.add(new int[]{850}, "CU");
                    eANManufacturerOrgSupport.add(new int[]{858}, "SK");
                    eANManufacturerOrgSupport.add(new int[]{859}, "CZ");
                    eANManufacturerOrgSupport.add(new int[]{860}, "YU");
                    eANManufacturerOrgSupport.add(new int[]{865}, "MN");
                    eANManufacturerOrgSupport.add(new int[]{867}, "KP");
                    eANManufacturerOrgSupport.add(new int[]{868, 869}, "TR");
                    eANManufacturerOrgSupport.add(new int[]{870, 879}, "NL");
                    eANManufacturerOrgSupport.add(new int[]{880}, "KR");
                    eANManufacturerOrgSupport.add(new int[]{885}, "TH");
                    eANManufacturerOrgSupport.add(new int[]{888}, "SG");
                    eANManufacturerOrgSupport.add(new int[]{890}, IndiaGroupStopsGateImpl.INDIA_COUNTRY_CODE);
                    eANManufacturerOrgSupport.add(new int[]{893}, "VN");
                    eANManufacturerOrgSupport.add(new int[]{FaceDetector.NUM_BOXES}, "PK");
                    eANManufacturerOrgSupport.add(new int[]{899}, "ID");
                    eANManufacturerOrgSupport.add(new int[]{900, 919}, "AT");
                    eANManufacturerOrgSupport.add(new int[]{930, 939}, "AU");
                    eANManufacturerOrgSupport.add(new int[]{940, 949}, "AZ");
                    eANManufacturerOrgSupport.add(new int[]{955}, "MY");
                    eANManufacturerOrgSupport.add(new int[]{958}, "MO");
                }
            }
            int i6 = Integer.parseInt(string.substring(0, 3));
            int size = eANManufacturerOrgSupport.ranges.size();
            for (int i7 = 0; i7 < size; i7++) {
                int[] iArr3 = (int[]) eANManufacturerOrgSupport.ranges.get(i7);
                int i8 = iArr3[0];
                if (i6 < i8) {
                    break;
                }
                if (iArr3.length != 1) {
                    i8 = iArr3[1];
                }
                if (i6 <= i8) {
                    str = (String) eANManufacturerOrgSupport.countryIdentifiers.get(i7);
                    break;
                }
            }
            if (str != null) {
                result.putMetadata(ResultMetadataType.POSSIBLE_COUNTRY, str);
            }
        }
        return result;
    }

    public abstract BarcodeFormat getBarcodeFormat();
}
