package com.google.zxing.datamatrix.encoder;

import androidx.media3.muxer.WebmConstants;
import com.amazon.identity.auth.device.token.j$a$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amplifyframework.ui.liveness.state.FreshnessState;
import com.facebook.imageutils.JfifUtil;
import com.google.mlkit.common.MlKitException;
import org.jmrtd.PassportService;

/* JADX INFO: loaded from: classes15.dex */
public final class ErrorCorrection {
    private static final int MODULO_VALUE = 301;
    private static final int[] FACTOR_SETS = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] FACTORS = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, PassportService.DEFAULT_MAX_BLOCKSIZE, 248, 116, 255, 110, 61}, new int[]{175, 138, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 12, 194, 168, 39, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED}, new int[]{156, 97, 192, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 9, 233, 71, 168, 2, 188, 160, 153, 145, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, 79, 108, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 109, 39, 176, 21, 155, 197, 251, PassportService.DEFAULT_MAX_BLOCKSIZE, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 127, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, JfifUtil.MARKER_SOS, 130, 250, 162, 181, 102, 120, 84, 179, ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, 251, 80, 182, FreshnessState.FIRST_SCENE_ALPHA, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, WebmConstants.MkvEbmlElement.CUE_TRACK, 105, 122, 2, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 133, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 8, 175, 95, 100, 9, 167, 105, ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS, 111, 57, 121, 21, 1, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 132, 172, PassportService.DEFAULT_MAX_BLOCKSIZE, 96, 32, 117, 22, 238, 133, 238, 231, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 188, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR, 87, 191, 106, 16, 147, 118, 23, 37, 90, 170, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, 225, 19}, new int[]{175, 9, PassportService.DEFAULT_MAX_BLOCKSIZE, 238, 12, 17, ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, 208, 100, 29, 175, 170, ErrorCode.TE_GET_TRANSPORTER_DETAILS, 192, 215, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED, 150, 159, 36, PassportService.DEFAULT_MAX_BLOCKSIZE, 38, 200, 132, 54, 228, 146, JfifUtil.MARKER_SOS, 234, 117, 203, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 127, 67, WebmConstants.MkvEbmlElement.CUE_TRACK, 28, 155, 43, 203, 107, 233, 53, 143, 46}, new int[]{ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 93, 169, 50, 144, ErrorCode.TE_GET_AVAILABLE_REGIONS, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, 185, 112, 134, ErrorCode.TE_GET_TRANSPORTER_DETAILS, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 63, 197, 190, 250, 106, 185, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, JfifUtil.MARKER_SOS, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, 232, 96, ErrorCode.TE_GET_AVAILABLE_REGIONS, 231, 136, PassportService.DEFAULT_MAX_BLOCKSIZE, ErrorCode.TE_FORFEIT_SCHEDULINGOFFER, 181, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};
    private static final int[] LOG = new int[256];
    private static final int[] ALOG = new int[255];

    static {
        int i2 = 1;
        for (int i3 = 0; i3 < 255; i3++) {
            ALOG[i3] = i2;
            LOG[i2] = i3;
            i2 *= 2;
            if (i2 >= 256) {
                i2 ^= 301;
            }
        }
    }

    private ErrorCorrection() {
    }

    private static String createECCBlock(CharSequence charSequence, int i2) {
        return createECCBlock(charSequence, 0, charSequence.length(), i2);
    }

    private static String createECCBlock(CharSequence charSequence, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = 0;
        while (true) {
            int[] iArr = FACTOR_SETS;
            if (i7 >= iArr.length) {
                i7 = -1;
                break;
            }
            if (iArr[i7] == i4) {
                break;
            }
            i7++;
        }
        if (i7 < 0) {
            throw new IllegalArgumentException(j$a$$ExternalSyntheticOutline1.m(i4, "Illegal number of error correction codewords specified: "));
        }
        int[] iArr2 = FACTORS[i7];
        char[] cArr = new char[i4];
        for (int i8 = 0; i8 < i4; i8++) {
            cArr[i8] = 0;
        }
        for (int i9 = i2; i9 < i2 + i3; i9++) {
            int i10 = i4 - 1;
            int iCharAt = cArr[i10] ^ charSequence.charAt(i9);
            while (i10 > 0) {
                if (iCharAt == 0 || (i6 = iArr2[i10]) == 0) {
                    cArr[i10] = cArr[i10 - 1];
                } else {
                    char c2 = cArr[i10 - 1];
                    int[] iArr3 = ALOG;
                    int[] iArr4 = LOG;
                    cArr[i10] = (char) (iArr3[(iArr4[iCharAt] + iArr4[i6]) % 255] ^ c2);
                }
                i10--;
            }
            if (iCharAt == 0 || (i5 = iArr2[0]) == 0) {
                cArr[0] = 0;
            } else {
                int[] iArr5 = ALOG;
                int[] iArr6 = LOG;
                cArr[0] = (char) iArr5[(iArr6[iCharAt] + iArr6[i5]) % 255];
            }
        }
        char[] cArr2 = new char[i4];
        for (int i11 = 0; i11 < i4; i11++) {
            cArr2[i11] = cArr[(i4 - i11) - 1];
        }
        return String.valueOf(cArr2);
    }

    public static String encodeECC200(String str, SymbolInfo symbolInfo) {
        int length = str.length();
        int i2 = symbolInfo.dataCapacity;
        int i3 = symbolInfo.errorCodewords;
        if (length != i2) {
            throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
        }
        StringBuilder sb = new StringBuilder(i2 + i3);
        sb.append(str);
        int interleavedBlockCount = symbolInfo.getInterleavedBlockCount();
        if (interleavedBlockCount == 1) {
            sb.append(createECCBlock(str, i3));
        } else {
            sb.setLength(sb.capacity());
            int[] iArr = new int[interleavedBlockCount];
            int[] iArr2 = new int[interleavedBlockCount];
            int[] iArr3 = new int[interleavedBlockCount];
            int i4 = 0;
            while (i4 < interleavedBlockCount) {
                int i5 = i4 + 1;
                iArr[i4] = symbolInfo.getDataLengthForInterleavedBlock(i5);
                iArr2[i4] = symbolInfo.rsBlockError;
                iArr3[i4] = 0;
                if (i4 > 0) {
                    iArr3[i4] = iArr3[i4 - 1] + iArr[i4];
                }
                i4 = i5;
            }
            for (int i6 = 0; i6 < interleavedBlockCount; i6++) {
                StringBuilder sb2 = new StringBuilder(iArr[i6]);
                for (int i7 = i6; i7 < i2; i7 += interleavedBlockCount) {
                    sb2.append(str.charAt(i7));
                }
                String strCreateECCBlock = createECCBlock(sb2.toString(), iArr2[i6]);
                int i8 = i6;
                int i9 = 0;
                while (i8 < iArr2[i6] * interleavedBlockCount) {
                    sb.setCharAt(i2 + i8, strCreateECCBlock.charAt(i9));
                    i8 += interleavedBlockCount;
                    i9++;
                }
            }
        }
        return sb.toString();
    }
}
