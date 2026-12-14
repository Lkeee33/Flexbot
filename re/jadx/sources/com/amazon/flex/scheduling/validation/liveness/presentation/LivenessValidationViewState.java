package com.amazon.flex.scheduling.validation.liveness.presentation;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.flex.scheduling.validation.models.LivenessChallengeMetadata;
import com.amazon.flex.scheduling.validation.models.LivenessErrorType;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LivenessValidationViewState.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState;", "", "LaunchLivenessSession", "OnLivenessSessionCompleted", "OnLivenessSessionError", "ShowLoadingView", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface LivenessValidationViewState {

    /* JADX INFO: compiled from: LivenessValidationViewState.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState$LaunchLivenessSession;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState;", "livenessChallengeMetadata", "Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "<init>", "(Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;)V", "getLivenessChallengeMetadata", "()Lcom/amazon/flex/scheduling/validation/models/LivenessChallengeMetadata;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class LaunchLivenessSession implements LivenessValidationViewState {
        public static final int $stable = 8;
        private final LivenessChallengeMetadata livenessChallengeMetadata;

        public LaunchLivenessSession(LivenessChallengeMetadata livenessChallengeMetadata) {
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            this.livenessChallengeMetadata = livenessChallengeMetadata;
        }

        public static /* synthetic */ LaunchLivenessSession copy$default(LaunchLivenessSession launchLivenessSession, LivenessChallengeMetadata livenessChallengeMetadata, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                livenessChallengeMetadata = launchLivenessSession.livenessChallengeMetadata;
            }
            return launchLivenessSession.copy(livenessChallengeMetadata);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public final LaunchLivenessSession copy(LivenessChallengeMetadata livenessChallengeMetadata) {
            Intrinsics.checkNotNullParameter(livenessChallengeMetadata, "livenessChallengeMetadata");
            return new LaunchLivenessSession(livenessChallengeMetadata);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LaunchLivenessSession) && Intrinsics.areEqual(this.livenessChallengeMetadata, ((LaunchLivenessSession) other).livenessChallengeMetadata);
        }

        public final LivenessChallengeMetadata getLivenessChallengeMetadata() {
            return this.livenessChallengeMetadata;
        }

        public int hashCode() {
            return this.livenessChallengeMetadata.hashCode();
        }

        public String toString() {
            return "LaunchLivenessSession(livenessChallengeMetadata=" + this.livenessChallengeMetadata + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessValidationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState$OnLivenessSessionCompleted;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnLivenessSessionCompleted implements LivenessValidationViewState {
        public static final int $stable = 0;
        public static final OnLivenessSessionCompleted INSTANCE = new OnLivenessSessionCompleted();

        private OnLivenessSessionCompleted() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OnLivenessSessionCompleted);
        }

        public int hashCode() {
            return -1155336495;
        }

        public String toString() {
            return "OnLivenessSessionCompleted";
        }
    }

    /* JADX INFO: compiled from: LivenessValidationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState$OnLivenessSessionError;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState;", "errorName", "", "errorType", "Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "<init>", "(Ljava/lang/String;Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;)V", "getErrorName", "()Ljava/lang/String;", "getErrorType", "()Lcom/amazon/flex/scheduling/validation/models/LivenessErrorType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class OnLivenessSessionError implements LivenessValidationViewState {
        public static final int $stable = 0;
        private final String errorName;
        private final LivenessErrorType errorType;

        public OnLivenessSessionError(String errorName, LivenessErrorType errorType) {
            Intrinsics.checkNotNullParameter(errorName, "errorName");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            this.errorName = errorName;
            this.errorType = errorType;
        }

        public /* synthetic */ OnLivenessSessionError(String str, LivenessErrorType livenessErrorType, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? LivenessErrorType.UNKNOWN : livenessErrorType);
        }

        public static /* synthetic */ OnLivenessSessionError copy$default(OnLivenessSessionError onLivenessSessionError, String str, LivenessErrorType livenessErrorType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = onLivenessSessionError.errorName;
            }
            if ((i2 & 2) != 0) {
                livenessErrorType = onLivenessSessionError.errorType;
            }
            return onLivenessSessionError.copy(str, livenessErrorType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getErrorName() {
            return this.errorName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LivenessErrorType getErrorType() {
            return this.errorType;
        }

        public final OnLivenessSessionError copy(String errorName, LivenessErrorType errorType) {
            Intrinsics.checkNotNullParameter(errorName, "errorName");
            Intrinsics.checkNotNullParameter(errorType, "errorType");
            return new OnLivenessSessionError(errorName, errorType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnLivenessSessionError)) {
                return false;
            }
            OnLivenessSessionError onLivenessSessionError = (OnLivenessSessionError) other;
            return Intrinsics.areEqual(this.errorName, onLivenessSessionError.errorName) && this.errorType == onLivenessSessionError.errorType;
        }

        public final String getErrorName() {
            return this.errorName;
        }

        public final LivenessErrorType getErrorType() {
            return this.errorType;
        }

        public int hashCode() {
            return this.errorType.hashCode() + (this.errorName.hashCode() * 31);
        }

        public String toString() {
            return "OnLivenessSessionError(errorName=" + this.errorName + ", errorType=" + this.errorType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: LivenessValidationViewState.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState$ShowLoadingView;", "Lcom/amazon/flex/scheduling/validation/liveness/presentation/LivenessValidationViewState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ShowLoadingView implements LivenessValidationViewState {
        public static final int $stable = 0;
        public static final ShowLoadingView INSTANCE = new ShowLoadingView();

        private ShowLoadingView() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowLoadingView);
        }

        public int hashCode() {
            return 2086963434;
        }

        public String toString() {
            return "ShowLoadingView";
        }
    }
}
