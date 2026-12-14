package com.amazon.flex.rabbit.sentinel.biometricVerification.livenessTask;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.guidance.GuidanceActions;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessSessionLauncher.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u0000 \u00042\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult;", "", GuidanceActions.COMPLETED, "Error", "Companion", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult$Completed;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult$Error;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LivenessSessionResult {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final String ERROR_SOURCE_SDK = "SDK";

    /* JADX INFO: compiled from: LivenessSessionLauncher.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult$Companion;", "", "<init>", "()V", "ERROR_SOURCE_SDK", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String ERROR_SOURCE_SDK = "SDK";

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LivenessSessionLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult$Completed;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult;", "validationId", "", "<init>", "(Ljava/lang/String;)V", "getValidationId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Completed implements LivenessSessionResult {
        public static final int $stable = 0;
        private final String validationId;

        public Completed(String validationId) {
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            this.validationId = validationId;
        }

        public static /* synthetic */ Completed copy$default(Completed completed, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = completed.validationId;
            }
            return completed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValidationId() {
            return this.validationId;
        }

        public final Completed copy(String validationId) {
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            return new Completed(validationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Completed) && Intrinsics.areEqual(this.validationId, ((Completed) other).validationId);
        }

        public final String getValidationId() {
            return this.validationId;
        }

        public int hashCode() {
            return this.validationId.hashCode();
        }

        public String toString() {
            return GalleryPresenter$Event$PhotoSelected$$ExternalSyntheticOutline0.m("Completed(validationId=", this.validationId, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: LivenessSessionLauncher.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult$Error;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/livenessTask/LivenessSessionResult;", "validationId", "", "errorCode", "errorSource", "reason", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getValidationId", "()Ljava/lang/String;", "getErrorCode", "getErrorSource", "getReason", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Error implements LivenessSessionResult {
        public static final int $stable = 0;
        private final String errorCode;
        private final String errorSource;
        private final String reason;
        private final String validationId;

        public Error(String validationId, String errorCode, String errorSource, String reason) {
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(errorSource, "errorSource");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.validationId = validationId;
            this.errorCode = errorCode;
            this.errorSource = errorSource;
            this.reason = reason;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, String str2, String str3, String str4, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = error.validationId;
            }
            if ((i2 & 2) != 0) {
                str2 = error.errorCode;
            }
            if ((i2 & 4) != 0) {
                str3 = error.errorSource;
            }
            if ((i2 & 8) != 0) {
                str4 = error.reason;
            }
            return error.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValidationId() {
            return this.validationId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorSource() {
            return this.errorSource;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Error copy(String validationId, String errorCode, String errorSource, String reason) {
            Intrinsics.checkNotNullParameter(validationId, "validationId");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            Intrinsics.checkNotNullParameter(errorSource, "errorSource");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Error(validationId, errorCode, errorSource, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.areEqual(this.validationId, error.validationId) && Intrinsics.areEqual(this.errorCode, error.errorCode) && Intrinsics.areEqual(this.errorSource, error.errorSource) && Intrinsics.areEqual(this.reason, error.reason);
        }

        public final String getErrorCode() {
            return this.errorCode;
        }

        public final String getErrorSource() {
            return this.errorSource;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getValidationId() {
            return this.validationId;
        }

        public int hashCode() {
            return this.reason.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.validationId.hashCode() * 31, 31, this.errorCode), 31, this.errorSource);
        }

        public String toString() {
            String str = this.validationId;
            String str2 = this.errorCode;
            return C0742g$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("Error(validationId=", str, ", errorCode=", str2, ", errorSource="), this.errorSource, ", reason=", this.reason, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }
}
