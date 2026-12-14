package com.amazon.rabbit.android.shared.pinverification;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StartPINVerificationResultStorageTask.kt */
/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/shared/pinverification/StartPINVerificationResult;", "", "result", "Lcom/amazon/rabbit/android/shared/pinverification/StartPINValidationStatus;", "<init>", "(Lcom/amazon/rabbit/android/shared/pinverification/StartPINValidationStatus;)V", "getResult", "()Lcom/amazon/rabbit/android/shared/pinverification/StartPINValidationStatus;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StartPINVerificationResult {
    public static final int $stable = 0;
    private final StartPINValidationStatus result;

    /* JADX WARN: Multi-variable type inference failed */
    public StartPINVerificationResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public StartPINVerificationResult(StartPINValidationStatus result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.result = result;
    }

    public /* synthetic */ StartPINVerificationResult(StartPINValidationStatus startPINValidationStatus, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? StartPINValidationStatus.PIN_VALIDATION_PENDING : startPINValidationStatus);
    }

    public static /* synthetic */ StartPINVerificationResult copy$default(StartPINVerificationResult startPINVerificationResult, StartPINValidationStatus startPINValidationStatus, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            startPINValidationStatus = startPINVerificationResult.result;
        }
        return startPINVerificationResult.copy(startPINValidationStatus);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StartPINValidationStatus getResult() {
        return this.result;
    }

    public final StartPINVerificationResult copy(StartPINValidationStatus result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new StartPINVerificationResult(result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StartPINVerificationResult) && this.result == ((StartPINVerificationResult) other).result;
    }

    public final StartPINValidationStatus getResult() {
        return this.result;
    }

    public int hashCode() {
        return this.result.hashCode();
    }

    public String toString() {
        return "StartPINVerificationResult(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
