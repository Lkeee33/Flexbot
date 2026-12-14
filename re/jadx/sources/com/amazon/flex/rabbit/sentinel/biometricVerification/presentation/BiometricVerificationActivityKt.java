package com.amazon.flex.rabbit.sentinel.biometricVerification.presentation;

import com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.mvi.BiometricVerificationViewState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricVerificationActivity.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0003"}, d2 = {"toResultCode", "", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$VerificationTaskStatus;", "RabbitSentinelAndroid_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class BiometricVerificationActivityKt {

    /* JADX INFO: compiled from: BiometricVerificationActivity.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BiometricVerificationViewState.VerificationTaskStatus.values().length];
            try {
                iArr[BiometricVerificationViewState.VerificationTaskStatus.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BiometricVerificationViewState.VerificationTaskStatus.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BiometricVerificationViewState.VerificationTaskStatus.FAILED_TO_FETCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BiometricVerificationViewState.VerificationTaskStatus.REJECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final int toResultCode(BiometricVerificationViewState.VerificationTaskStatus verificationTaskStatus) {
        Intrinsics.checkNotNullParameter(verificationTaskStatus, "<this>");
        int i2 = WhenMappings.$EnumSwitchMapping$0[verificationTaskStatus.ordinal()];
        if (i2 == 1) {
            return -1;
        }
        if (i2 == 2 || i2 == 3) {
            return BiometricVerificationActivity.RESULT_SELFIE_NOT_NEEDED;
        }
        if (i2 == 4) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
