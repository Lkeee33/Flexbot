package com.amazon.rabbit.android.accessinformation.citibox;

import a.G$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CitiboxSdkWrapper.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult;", "", CommunicationMetricFailedReason.SUCCESS, "Failure", "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Failure;", "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Success;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface CitiboxUnlockResult {

    /* JADX INFO: compiled from: CitiboxSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Failure;", "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult;", TypedValues.CycleType.S_WAVE_PHASE, "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxBlePhase;", "reason", "", "errorMessage", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxBlePhase;Ljava/lang/String;Ljava/lang/String;)V", "getPhase", "()Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxBlePhase;", "getReason", "()Ljava/lang/String;", "getErrorMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements CitiboxUnlockResult {
        public static final int $stable = 0;
        private final String errorMessage;
        private final CitiboxBlePhase phase;
        private final String reason;

        public Failure(CitiboxBlePhase phase, String str, String str2) {
            Intrinsics.checkNotNullParameter(phase, "phase");
            this.phase = phase;
            this.reason = str;
            this.errorMessage = str2;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, CitiboxBlePhase citiboxBlePhase, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                citiboxBlePhase = failure.phase;
            }
            if ((i2 & 2) != 0) {
                str = failure.reason;
            }
            if ((i2 & 4) != 0) {
                str2 = failure.errorMessage;
            }
            return failure.copy(citiboxBlePhase, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final CitiboxBlePhase getPhase() {
            return this.phase;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final Failure copy(CitiboxBlePhase phase, String reason, String errorMessage) {
            Intrinsics.checkNotNullParameter(phase, "phase");
            return new Failure(phase, reason, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return this.phase == failure.phase && Intrinsics.areEqual(this.reason, failure.reason) && Intrinsics.areEqual(this.errorMessage, failure.errorMessage);
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final CitiboxBlePhase getPhase() {
            return this.phase;
        }

        public final String getReason() {
            return this.reason;
        }

        public int hashCode() {
            int iHashCode = this.phase.hashCode() * 31;
            String str = this.reason;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.errorMessage;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            CitiboxBlePhase citiboxBlePhase = this.phase;
            String str = this.reason;
            String str2 = this.errorMessage;
            StringBuilder sb = new StringBuilder("Failure(phase=");
            sb.append(citiboxBlePhase);
            sb.append(", reason=");
            sb.append(str);
            sb.append(", errorMessage=");
            return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
        }
    }

    /* JADX INFO: compiled from: CitiboxSdkWrapper.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult$Success;", "Lcom/amazon/rabbit/android/accessinformation/citibox/CitiboxUnlockResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements CitiboxUnlockResult {
        public static final int $stable = 0;
        public static final Success INSTANCE = new Success();

        private Success() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return 1460916652;
        }

        public String toString() {
            return CommunicationMetricFailedReason.SUCCESS;
        }
    }
}
