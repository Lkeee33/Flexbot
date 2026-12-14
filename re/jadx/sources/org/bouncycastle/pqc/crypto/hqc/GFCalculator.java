package org.bouncycastle.pqc.crypto.hqc;

import androidx.media3.muxer.WebmConstants;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amplifyframework.ui.liveness.state.FreshnessState;
import com.facebook.imageutils.JfifUtil;
import com.google.mlkit.common.MlKitException;
import org.jmrtd.PassportService;

/* JADX INFO: loaded from: classes21.dex */
class GFCalculator {
    static int[] exp = {1, 2, 4, 8, 16, 32, 64, 128, 29, 58, 116, 232, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 135, 19, 38, 76, 152, 45, 90, 180, 117, 234, 201, 143, 3, 6, 12, 24, 48, 96, 192, 157, 39, 78, 156, 37, 74, 148, 53, 106, 212, 181, 119, 238, 193, 159, 35, 70, 140, 5, 10, 20, 40, 80, 160, 93, 186, 105, ErrorCode.TE_GET_AVAILABLE_REGIONS, 185, 111, ErrorCode.TE_UPLOAD_PHONE_NUMBER, 161, 95, 190, 97, 194, 153, 47, 94, 188, 101, 202, 137, 15, 30, 60, 120, 240, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, 231, 211, 187, 107, ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS, 177, 127, 254, 225, PassportService.DEFAULT_MAX_BLOCKSIZE, 163, 91, 182, 113, 226, JfifUtil.MARKER_EOI, 175, 67, 134, 17, 34, 68, 136, 13, 26, 52, 104, 208, 189, 103, 206, 129, 31, 62, 124, 248, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR, 199, 147, 59, 118, 236, 197, 151, 51, 102, 204, 133, 23, 46, 92, 184, 109, JfifUtil.MARKER_SOS, 169, 79, 158, 33, 66, 132, 21, 42, 84, 168, 77, 154, 41, 82, 164, 85, 170, 73, 146, 57, 114, 228, 213, 183, 115, ErrorCode.TE_GET_TRANSPORTER_DETAILS, ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS, 191, 99, 198, 145, 63, 126, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, FreshnessState.FIRST_SCENE_ALPHA, 215, 179, 123, 246, 241, 255, 227, 219, 171, 75, 150, 49, 98, 196, 149, 55, 110, ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, 165, 87, 174, 65, 130, 25, 50, 100, 200, 141, 7, 14, 28, 56, 112, 224, 221, 167, 83, 166, 81, 162, 89, 178, 121, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 249, ErrorCode.TE_FORFEIT_SCHEDULINGOFFER, 195, 155, 43, 86, 172, 69, 138, 9, 18, 36, 72, 144, 61, 122, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, WebmConstants.MkvEbmlElement.CUE_TRACK, ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE, 251, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED, 203, 139, 11, 22, 44, 88, 176, 125, 250, 233, 207, 131, 27, 54, 108, 216, 173, 71, 142, 1, 2, 4};
    static int[] log = {0, 0, 1, 25, 2, 50, 26, 198, 3, PassportService.DEFAULT_MAX_BLOCKSIZE, 51, 238, 27, 104, 199, 75, 4, 100, 224, 14, 52, 141, ErrorCode.TE_FORFEIT_SCHEDULINGOFFER, 129, 28, 193, 105, 248, 200, 8, 76, 113, 5, 138, 101, 47, 225, 36, 15, 33, 53, 147, 142, JfifUtil.MARKER_SOS, 240, 18, 130, 69, 29, 181, 194, 125, 106, 39, 249, 185, 201, 154, 9, 120, 77, 228, 114, 166, 6, 191, 139, 98, 102, 221, 48, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GATEWAY, 226, 152, 37, 179, 16, 145, 34, 136, 54, 208, 148, 206, 143, 150, 219, 189, 241, ErrorCode.TE_GET_AVAILABLE_REGIONS, 19, 92, 131, 56, 70, 64, 30, 66, 182, 163, 195, 72, 126, 110, 107, 58, 40, 84, 250, 133, 186, 61, 202, 94, 155, 159, 10, 21, 121, 43, 78, 212, FreshnessState.FIRST_SCENE_ALPHA, 172, 115, ErrorCode.TE_REJECT_SCHEDULINGOFFER_NOT_AVAILABLE, 167, 87, 7, 112, 192, WebmConstants.MkvEbmlElement.CUE_TRACK, 140, 128, 99, 13, 103, 74, ErrorCode.TE_UPLOAD_PHONE_NUMBER, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR, 49, 197, 254, 24, 227, 165, 153, 119, 38, 184, 180, 124, 17, 68, 146, JfifUtil.MARKER_EOI, 35, 32, 137, 46, 55, 63, ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS, 91, 149, 188, 207, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, 144, 135, 151, 178, ErrorCode.TE_UPDATE_TRANSPORTATION_MODE, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, 190, 97, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 86, 211, 171, 20, 42, 93, 158, 132, 60, 57, 83, 71, 109, 65, 162, 31, 45, 67, 216, 183, 123, 164, 118, 196, 23, 73, 236, 127, 12, 111, 246, 108, 161, 59, 82, 41, 157, 85, 170, 251, 96, 134, 177, 187, 204, 62, 90, 203, 89, 95, 176, 156, 169, 160, 81, 11, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 22, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_EXPIRED, 122, 117, 44, 215, 79, 174, 213, 233, ErrorCode.TE_GET_TRANSPORTER_DETAILS, 231, 173, 232, 116, ErrorCode.TE_FETCH_OPERATIONAL_SERVICE_AREAS, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 234, 168, 80, 88, 175};

    public static int inverse(int i2) {
        return exp[255 - log[i2]] & Utils.toUnsigned16Bits((-i2) >> 31);
    }

    public static int mod(int i2) {
        int unsigned16Bits = Utils.toUnsigned16Bits(i2 - 255);
        return Utils.toUnsigned16Bits(unsigned16Bits + (Utils.toUnsigned8bits(-(unsigned16Bits >> 15)) & 255));
    }

    public static int mult(int i2, int i3) {
        int unsigned16Bits = Utils.toUnsigned16Bits((-i2) >> 31) & Utils.toUnsigned16Bits((-i3) >> 31);
        int[] iArr = exp;
        int[] iArr2 = log;
        return Utils.toUnsigned16Bits(iArr[mod(iArr2[i2] + iArr2[i3])] & unsigned16Bits);
    }
}
