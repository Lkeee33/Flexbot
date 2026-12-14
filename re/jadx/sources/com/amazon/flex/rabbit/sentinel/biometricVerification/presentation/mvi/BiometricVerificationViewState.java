package com.amazon.flex.rabbit.sentinel.biometricVerification.presentation.mvi;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.mvi.ViewState;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.raus.UpdaterImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BiometricVerificationViewState.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0004\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState;", "Lcom/amazon/flex/scheduling/mvi/ViewState;", "Loading", "LaunchLegacySelfie", "LaunchLivenessTask", "OnTaskStatus", "LivenessStartAction", "VerificationTaskStatus", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LaunchLegacySelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LaunchLivenessTask;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$Loading;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$OnTaskStatus;", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface BiometricVerificationViewState extends ViewState {

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LaunchLegacySelfie;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchLegacySelfie implements BiometricVerificationViewState {
        public static final int $stable = 0;
        public static final LaunchLegacySelfie INSTANCE = new LaunchLegacySelfie();

        private LaunchLegacySelfie() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof LaunchLegacySelfie);
        }

        public int hashCode() {
            return 575325472;
        }

        public String toString() {
            return "LaunchLegacySelfie";
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LaunchLivenessTask;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState;", "startAction", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LivenessStartAction;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LivenessStartAction;)V", "getStartAction", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LivenessStartAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchLivenessTask implements BiometricVerificationViewState {
        public static final int $stable = 0;
        private final LivenessStartAction startAction;

        public LaunchLivenessTask(LivenessStartAction startAction) {
            Intrinsics.checkNotNullParameter(startAction, "startAction");
            this.startAction = startAction;
        }

        public static /* synthetic */ LaunchLivenessTask copy$default(LaunchLivenessTask launchLivenessTask, LivenessStartAction livenessStartAction, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                livenessStartAction = launchLivenessTask.startAction;
            }
            return launchLivenessTask.copy(livenessStartAction);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LivenessStartAction getStartAction() {
            return this.startAction;
        }

        public final LaunchLivenessTask copy(LivenessStartAction startAction) {
            Intrinsics.checkNotNullParameter(startAction, "startAction");
            return new LaunchLivenessTask(startAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchLivenessTask) && this.startAction == ((LaunchLivenessTask) other).startAction;
        }

        public final LivenessStartAction getStartAction() {
            return this.startAction;
        }

        public int hashCode() {
            return this.startAction.hashCode();
        }

        public String toString() {
            return "LaunchLivenessTask(startAction=" + this.startAction + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$LivenessStartAction;", "", "<init>", "(Ljava/lang/String;I)V", "INITIALIZE", "SHOW_TERMINAL_BLOCK", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum LivenessStartAction {
        INITIALIZE,
        SHOW_TERMINAL_BLOCK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<LivenessStartAction> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$Loading;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Loading implements BiometricVerificationViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Loading);
        }

        public int hashCode() {
            return 376089472;
        }

        public String toString() {
            return "Loading";
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$OnTaskStatus;", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState;", "status", "Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$VerificationTaskStatus;", "<init>", "(Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$VerificationTaskStatus;)V", "getStatus", "()Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$VerificationTaskStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnTaskStatus implements BiometricVerificationViewState {
        public static final int $stable = 0;
        private final VerificationTaskStatus status;

        public OnTaskStatus(VerificationTaskStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
        }

        public static /* synthetic */ OnTaskStatus copy$default(OnTaskStatus onTaskStatus, VerificationTaskStatus verificationTaskStatus, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                verificationTaskStatus = onTaskStatus.status;
            }
            return onTaskStatus.copy(verificationTaskStatus);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final VerificationTaskStatus getStatus() {
            return this.status;
        }

        public final OnTaskStatus copy(VerificationTaskStatus status) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new OnTaskStatus(status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnTaskStatus) && this.status == ((OnTaskStatus) other).status;
        }

        public final VerificationTaskStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.status.hashCode();
        }

        public String toString() {
            return "OnTaskStatus(status=" + this.status + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: BiometricVerificationViewState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/flex/rabbit/sentinel/biometricVerification/presentation/mvi/BiometricVerificationViewState$VerificationTaskStatus;", "", "<init>", "(Ljava/lang/String;I)V", UpdaterImpl.NOT_FOUND, "COMPLETED", "REJECTED", "FAILED_TO_FETCH", "RabbitSentinelAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum VerificationTaskStatus {
        NOT_FOUND,
        COMPLETED,
        REJECTED,
        FAILED_TO_FETCH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<VerificationTaskStatus> getEntries() {
            return $ENTRIES;
        }
    }
}
