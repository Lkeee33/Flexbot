package com.google.zxing.pdf417.encoder;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.InputDeviceCompat;
import androidx.media3.muxer.WebmConstants;
import com.amazon.bivisandroidkeyattestationsource.Constants;
import com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.BiometricVerificationActivity;
import com.amazon.flex.scheduling.data.failures.httpcodes.HttpCodeExtensionsKt;
import com.amazon.rabbit.android.error.ErrorCode;
import com.amplifyframework.ui.liveness.state.FreshnessState;
import com.facebook.imageutils.JfifUtil;
import com.google.android.material.internal.ViewUtils;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.withpersona.sdk2.inquiry.network.core.HttpStatusCode;
import net.minidev.json.parser.JSONParser;
import org.jmrtd.PassportService;
import org.locationtech.jts.io.OrdinateFormat;

/* JADX INFO: loaded from: classes15.dex */
public final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, Constants.KM_TAG_ATTESTATION_ID_SECOND_IMEI, 809}, new int[]{ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR, 308, 436, ErrorCode.TE_SCHEDULINGOFFER_THROTTLED, 646, 653, 428, 379}, new int[]{274, 562, 232, 755, 599, ErrorCode.SYNC_FETCH_ELIGIBLE_SERVICE_AREAS, ErrorCode.AUTHENTICATION_LOGOUT_FAILURE, 132, ErrorCode.TE_BEGIN_TR_EXECUTION_PARTIAL_FAILURE, 116, 442, 428, ErrorCode.TE_BEGIN_TR_EXECUTION_PARTIAL_FAILURE, 42, 176, 65}, new int[]{361, 575, 922, ErrorCode.SYNC_ITINERARY, 176, 586, 640, 321, 536, 742, 677, 742, 687, ErrorCode.TE_SCHEDULINGOFFER_THROTTLED, 193, 517, ErrorCode.TE_GET_INSTANT_OFFER_GENERICERROR, 494, ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS, 147, 593, ErrorCode.AUTHENTICATION_FAILURE, 571, 320, 803, 133, 231, 390, 685, 330, 63, 410}, new int[]{539, 422, 6, 93, 862, 771, 453, 106, 610, 287, 107, 505, 733, 877, 381, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, Constants.KM_TAG_ATTESTATION_ID_SECOND_IMEI, 476, 462, 172, 430, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 858, 822, 543, 376, FrameMetricsAggregator.EVERY_DURATION, 400, 672, 762, ErrorCode.TE_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED, 184, 440, 35, ErrorCode.SYNC_SCHEDULE, 31, 460, 594, 225, 535, 517, 352, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 158, 651, 201, 488, 502, 648, 733, Constants.KM_TAG_ATTESTATION_ID_MODEL, 83, 404, 97, ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE, 771, 840, 629, 4, 381, 843, 623, ErrorCode.TE_FRAT_SUBMIT_SURVEY_FEEDBACK, 543}, new int[]{521, 310, 864, 547, 858, 580, 296, 379, 53, 779, 897, BiometricVerificationActivity.RESULT_LEGACY_SELFIE, 400, 925, 749, 415, 822, 93, JfifUtil.MARKER_EOI, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 583, 620, 246, 148, 447, 631, ErrorCode.TE_TCS_DEACTIVATE_CHAT, ErrorCode.ROUTE_ASSIGNMENT_TASK_STATE_ERROR, 490, 704, ErrorCode.SYNC_FETCH_REGION_INFO, 258, 457, ErrorCode.ADDRESS_INFORMATION_DIALOG_ERROR, 594, Constants.KM_TAG_ATTESTATION_ID_SECOND_IMEI, 674, ErrorCode.TE_TCS_DEACTIVATE_CHAT, ErrorCode.TE_INSTANT_OFFER_EXPIRED, 96, 684, 432, 686, TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, 860, 569, 193, 219, 129, 186, 236, 287, 192, 775, ErrorCode.TE_REJECT_INSTANTOFFER_GENERICERROR, 173, 40, 379, Constants.KM_TAG_ATTESTATION_ID_PRODUCT, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, 507, 48, 228, 821, 808, 898, 784, 663, 627, 378, 382, ErrorCode.TE_TCS_VERIFY_OTP, 380, 602, 754, 336, 89, 614, 87, 432, 670, 616, 157, 374, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 726, 600, 269, 375, 898, 845, 454, 354, 130, 814, 587, 804, 34, 211, 330, 539, 297, 827, 865, 37, 517, 834, 315, ErrorCode.SYNC_NO_CONNECTION, 86, ErrorCode.AUTHENTICATION_LOGOUT_FAILURE, 4, 108, 539}, new int[]{ErrorCode.SYNC_FETCH_ELIGIBLE_SERVICE_AREAS, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, 905, 786, 138, Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION, 858, 194, 311, ErrorCode.STOP_EXECUTION_NO_LEGACY_FALLBACK, 275, 190, 375, 850, 438, 733, 194, ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE, 201, ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE, 828, 757, Constants.KM_TAG_ATTESTATION_ID_BRAND, 814, 919, 89, 68, 569, 11, 204, 796, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 540, ErrorCode.STOP_EXECUTION_NO_LEGACY_FALLBACK, ErrorCode.AUTHENTICATION_LOGOUT_FAILURE, 700, 799, 137, 439, 418, 592, 668, 353, 859, 370, 694, OrdinateFormat.MAX_FRACTION_DIGITS, 240, 216, 257, ErrorCode.TE_SCHEDULINGOFFER_THROTTLED, 549, ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS, 884, 315, 70, 329, 793, 490, 274, 877, 162, 749, 812, 684, 461, 334, 376, 849, 521, 307, ErrorCode.TE_LMTC_GET_ACTIVE_CHAT, 803, Constants.KM_TAG_ATTESTATION_ID_PRODUCT, 19, 358, 399, ErrorCode.ROUTE_ASSIGNMENT_TASK_STATE_ERROR, 103, FrameMetricsAggregator.EVERY_DURATION, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, 585, 136, 538, 906, 90, 2, ErrorCode.TE_TCS_INITIATE_CHAT, 743, 199, 655, 903, 329, 49, 802, 580, 355, 588, 188, 462, 10, 134, 628, 320, 479, 130, 739, 71, ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS, TypedValues.AttributesType.TYPE_PIVOT_TARGET, 374, 601, 192, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 142, 673, 687, 234, 722, 384, 177, 752, TypedValues.MotionType.TYPE_PATHMOTION_ARC, 640, 455, 193, 689, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 805, 641, 48, 60, 732, 621, 895, 544, ErrorCode.TE_TCS_INITIATE_OTP_VERIFICATION, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, ErrorCode.SYNC_CONFIG, 503, 118, 49, 795, 32, 144, 500, 238, 836, 394, ErrorCode.TE_REJECT_INSTANTOFFER_NOT_AVAILABLE, 566, 319, 9, 647, ErrorCode.SYNC_NO_CONNECTION, 73, ErrorCode.EDIT_ITINERARY_SEQUENCE_REQUEST_ERROR, 342, 126, 32, 681, 331, 792, 620, 60, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 441, 180, 791, 893, 754, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 383, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, ErrorCode.IN_APP_CHAT_TASK_FAILURE_ERROR, ErrorCode.GET_CDA_DISCRIMINATORS, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 829, 189, 20, 167, 29, 872, 449, 83, 402, 41, JSONParser.MODE_RFC4627, 505, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, 159, 924, 558, 648, 55, 497, 10}, new int[]{352, 77, 373, 504, 35, 599, 428, 207, HttpStatusCode.CONFLICT_409, 574, 118, HttpCodeExtensionsKt.HTTP_INVALID_TOKEN, 285, 380, 350, 492, 197, ErrorCode.TE_GET_TRANSPORTER_DETAILS_400, 920, 155, ErrorCode.EDIT_ITINERARY_SEQUENCE_REQUEST_ERROR, 299, FreshnessState.FIRST_SCENE_ALPHA, 643, ErrorCode.TE_TCS_INITIATE_CHAT_INVALID_NUMBER, 871, 306, 88, 87, 193, 352, 781, 846, 75, 327, ErrorCode.SYNC_PROVIDER_DETAILS_DOCUMENT, 435, 543, 203, 666, 249, 346, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, ErrorCode.TE_TCS_INITIATE_CHAT, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, ErrorCode.TE_INSTANT_OFFER_EXPIRED, 383, ErrorCode.AUTHENTICATION_FAILURE, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, ErrorCode.TE_TCS_INITIATE_CHAT, 204, 681, 407, 855, 85, 99, 62, 482, 180, 20, 297, 451, 593, ErrorCode.STOP_EXECUTION_NO_LEGACY_FALLBACK, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, InputDeviceCompat.SOURCE_DPAD, 192, ErrorCode.SYNC_FETCH_REGION_INFO, 258, 240, ErrorCode.SYNC_PUSH_AVAILABILITY, 794, 395, ViewUtils.EDGE_TO_EDGE_FLAGS, 848, 51, 610, 384, 168, 190, 826, 328, 596, 786, 303, ErrorCode.SYNC_ITINERARY_PARSE_ERROR, 381, 415, 641, 156, ErrorCode.TE_ACCEPT_SCHEDULINGOFFER_GENERICERROR, 151, 429, 531, 207, 676, Constants.KM_TAG_ATTESTATION_ID_BRAND, 89, 168, 304, 402, 40, 708, 575, 162, 864, FreshnessState.FIRST_SCENE_ALPHA, 65, 861, 841, 512, 164, 477, 221, 92, 358, 785, 288, 357, 850, 836, 827, 736, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 94, 8, 494, 114, 521, 2, 499, 851, 543, 152, 729, 771, 95, 248, 361, 578, 323, 856, 797, 289, 51, 684, 466, ErrorCode.GET_TRANSPORTER_SESSION, 820, 669, 45, TypedValues.Custom.TYPE_COLOR, 452, 167, 342, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, 332, 552, 43, 427, 119, 662, 777, 475, 850, 764, 364, 578, ErrorCode.SERVICES_WORKFLOW_LOADING_STOP_DATA_ERROR, ErrorCode.TE_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED, Constants.KM_TAG_ATTESTATION_ID_DEVICE, 472, 420, ErrorCode.TE_PROVIDER_PREFERENCES_NO_CONNECTION, 288, 594, 394, FrameMetricsAggregator.EVERY_DURATION, 327, 589, 777, 699, 688, 43, 408, 842, 383, Constants.KM_TAG_IDENTITY_CREDENTIAL_KEY, 521, ErrorCode.SYNC_CANCELLED, 644, Constants.KM_TAG_ATTESTATION_ID_IMEI, 559, 62, 145, 873, 663, Constants.KM_TAG_ATTESTATION_ID_SERIAL, 159, 672, 729, 624, 59, 193, 417, 158, ErrorCode.TE_SET_TRANSPORTER_ON_DUTY_STATUS, 563, 564, 343, 693, 109, TypedValues.MotionType.TYPE_DRAW_PATH, 563, 365, 181, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, TypedValues.CycleType.TYPE_WAVE_OFFSET, 833, 77, 597, 346, 269, 757, 632, 695, 751, 331, WebmConstants.MkvEbmlElement.CUE_TRACK, 184, 45, 787, 680, 18, 66, 407, 369, 54, 492, 228, 613, 830, 922, 437, ErrorCode.SYNC_SCHEDULE, 644, 905, 789, 420, 305, 441, 207, 300, 892, 827, 141, 537, 381, 662, InputDeviceCompat.SOURCE_DPAD, 56, ErrorCode.TE_GET_EARNINGS_ITEMIZED_GENERIC, 341, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 797, 838, 837, Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION, 224, 307, 631, 61, 87, ErrorCode.SYNC_CANCELLED, 310, 756, 665, 397, 808, 851, 309, 473, 795, 378, 31, 647, 915, 459, 806, 590, 731, TypedValues.CycleType.TYPE_WAVE_PHASE, 216, 548, 249, 321, 881, 699, 535, 673, 782, ErrorCode.TE_GET_AVAILABLE_REGIONS, 815, 905, 303, 843, 922, ErrorCode.TE_REJECT_INSTANTOFFER_SCHEDULING_LIMIT_EXCEEDED, 73, 469, 791, 660, 162, HttpCodeExtensionsKt.HTTP_INVALID_TOKEN, 308, 155, 422, ErrorCode.ADDRESS_INFORMATION_DIALOG_ERROR, 817, 187, 62, 16, TypedValues.CycleType.TYPE_WAVE_PHASE, 535, 336, ErrorCode.TE_RECORD_ITINERARY_ERROR, 437, 375, ErrorCode.TE_GET_INSTANT_OFFER_GENERICERROR, 610, 296, 183, 923, 116, 667, 751, 353, 62, 366, 691, 379, 687, 842, 37, 357, Constants.KM_TAG_DEVICE_UNIQUE_ATTESTATION, 742, 330, 5, 39, 923, 311, TypedValues.CycleType.TYPE_WAVE_OFFSET, ErrorCode.TE_REJECT_SCHEDULINGOFFER_EXPIRED, 749, 321, 54, 669, TypedValues.AttributesType.TYPE_PATH_ROTATE, 342, 299, 534, 105, 667, 488, 640, 672, 576, 540, TypedValues.AttributesType.TYPE_PATH_ROTATE, 486, Constants.KM_TAG_IDENTITY_CREDENTIAL_KEY, 610, 46, JSONParser.MODE_RFC4627, 447, 171, 616, 464, 190, 531, 297, 321, 762, 752, ErrorCode.GET_TRANSPORTER_SESSION, 175, 134, 14, 381, 433, Constants.KM_TAG_ATTESTATION_ID_MODEL, 45, 111, 20, 596, ErrorCode.TE_SCHEDULINGOFFER_THROTTLED, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, 332, 899, 165, 726, 600, OrdinateFormat.MAX_FRACTION_DIGITS, HttpCodeExtensionsKt.HTTP_INVALID_TOKEN, 655, 357, 752, ViewUtils.EDGE_TO_EDGE_FLAGS, PassportService.DEFAULT_MAX_BLOCKSIZE, 849, 647, 63, 310, 863, 251, 366, 304, 282, 738, 675, 410, 389, ErrorCode.TE_PROVIDER_PREFERENCES_GENERIC, 31, 121, 303, ErrorCode.TE_FRAT_GET_SURVEY_QUESTIONS}};

    private PDF417ErrorCorrection() {
    }

    public static String generateErrorCorrection(CharSequence charSequence, int i2) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i2);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = errorCorrectionCodewordCount - 1;
            int iCharAt = (charSequence.charAt(i3) + cArr[i4]) % PDF417Common.NUMBER_OF_CODEWORDS;
            while (i4 >= 1) {
                cArr[i4] = (char) ((cArr[i4 - 1] + (929 - ((EC_COEFFICIENTS[i2][i4] * iCharAt) % PDF417Common.NUMBER_OF_CODEWORDS))) % PDF417Common.NUMBER_OF_CODEWORDS);
                i4--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * EC_COEFFICIENTS[i2][0]) % PDF417Common.NUMBER_OF_CODEWORDS)) % PDF417Common.NUMBER_OF_CODEWORDS);
        }
        StringBuilder sb = new StringBuilder(errorCorrectionCodewordCount);
        for (int i5 = errorCorrectionCodewordCount - 1; i5 >= 0; i5--) {
            char c2 = cArr[i5];
            if (c2 != 0) {
                cArr[i5] = (char) (929 - c2);
            }
            sb.append(cArr[i5]);
        }
        return sb.toString();
    }

    public static int getErrorCorrectionCodewordCount(int i2) {
        if (i2 < 0 || i2 > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i2 + 1);
    }

    public static int getRecommendedMinimumErrorCorrectionLevel(int i2) throws WriterException {
        if (i2 <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i2 <= 40) {
            return 2;
        }
        if (i2 <= 160) {
            return 3;
        }
        if (i2 <= 320) {
            return 4;
        }
        if (i2 <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }
}
