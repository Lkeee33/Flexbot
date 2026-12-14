package com.amazon.flex.scheduling.validation.models;

import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessValidationResult.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult;", "", "<init>", "()V", CommunicationMetricFailedReason.SUCCESS, "Error", "Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult$Error;", "Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult$Success;", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class LivenessValidationResult {

    /* JADX INFO: compiled from: LivenessValidationResult.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult$Error;", "Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult;", "errorName", "", "errorType", "Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;)V", "getErrorName", "()Ljava/lang/String;", "getErrorType", "()Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error extends LivenessValidationResult {
        private final String errorName;
        private final LivenessErrorType errorType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(String errorName, LivenessErrorType livenessErrorType) {
            super(null);
            Intrinsics.checkNotNullParameter(errorName, "errorName");
            this.errorName = errorName;
            this.errorType = livenessErrorType;
        }

        public /* synthetic */ Error(String str, LivenessErrorType livenessErrorType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? null : livenessErrorType);
        }

        public static /* synthetic */ Error copy$default(Error error, String str, LivenessErrorType livenessErrorType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.errorName;
            }
            if ((i2 & 2) != 0) {
                livenessErrorType = error.errorType;
            }
            return error.copy(str, livenessErrorType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorName() {
            return this.errorName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LivenessErrorType getErrorType() {
            return this.errorType;
        }

        public final Error copy(String errorName, LivenessErrorType errorType) {
            Intrinsics.checkNotNullParameter(errorName, "errorName");
            return new Error(errorName, errorType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.errorName, error.errorName) && this.errorType == error.errorType;
        }

        public final String getErrorName() {
            return this.errorName;
        }

        public final LivenessErrorType getErrorType() {
            return this.errorType;
        }

        public int hashCode() {
            int iHashCode = this.errorName.hashCode() * 31;
            LivenessErrorType livenessErrorType = this.errorType;
            return iHashCode + (livenessErrorType == null ? 0 : livenessErrorType.hashCode());
        }

        public String toString() {
            return "Error(errorName=" + this.errorName + ", errorType=" + this.errorType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessValidationResult.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult$Success;", "Lcom/amazon/flex/scheduling/validation/models/LivenessValidationResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingShared-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success extends LivenessValidationResult {
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return -1385236897;
        }

        public String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }

    private LivenessValidationResult() {
    }

    public /* synthetic */ LivenessValidationResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
