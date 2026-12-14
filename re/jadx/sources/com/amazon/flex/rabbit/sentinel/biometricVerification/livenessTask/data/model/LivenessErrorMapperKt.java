package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask.data.model;

import com.amazon.flex.scheduling.validation.models.LivenessErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessErrorMapper.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toErrorCode", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/data/model/LivenessRequest$OnLivenessError$ErrorCode;", "Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "RabbitSentinelAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class LivenessErrorMapperKt {

    /* JADX INFO: compiled from: LivenessErrorMapper.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LivenessErrorType.values().length];
            try {
                iArr[LivenessErrorType.SESSION_NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LivenessErrorType.ACCESS_DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LivenessErrorType.USER_CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LivenessErrorType.SESSION_TIMED_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LivenessErrorType.CAMERA_PERMISSION_DENIED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final LivenessRequest.OnLivenessError.ErrorCode toErrorCode(LivenessErrorType livenessErrorType) {
        Intrinsics.checkNotNullParameter(livenessErrorType, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[livenessErrorType.ordinal()];
        if (i2 == 1) {
            return LivenessRequest.OnLivenessError.ErrorCode.SESSION_INVALID;
        }
        if (i2 == 2) {
            return LivenessRequest.OnLivenessError.ErrorCode.ACCESS_DENIED;
        }
        if (i2 == 3) {
            return LivenessRequest.OnLivenessError.ErrorCode.USER_CANCELLED;
        }
        if (i2 != 4) {
            return i2 != 5 ? LivenessRequest.OnLivenessError.ErrorCode.GENERIC : LivenessRequest.OnLivenessError.ErrorCode.CAMERA_PERMISSION_DENIED;
        }
        return LivenessRequest.OnLivenessError.ErrorCode.SESSION_TIMED_OUT;
    }
}
