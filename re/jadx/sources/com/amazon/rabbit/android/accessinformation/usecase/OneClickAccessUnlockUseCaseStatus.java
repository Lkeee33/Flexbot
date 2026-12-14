package com.amazon.rabbit.android.accessinformation.usecase;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.accessinformation.data.OneClickAccessUnlockActionStateModel;
import com.amazon.rabbit.android.communication.business.CommunicationMetricFailedReason;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OneClickAccessUnlockUseCase.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0004\n\u000b\f\rR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "getStatus", "()Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "state", "Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "getState", "()Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "InProgress", CommunicationMetricFailedReason.SUCCESS, "Failure", "Reset", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Failure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$InProgress;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Reset;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Success;", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface OneClickAccessUnlockUseCaseStatus {

    /* JADX INFO: compiled from: OneClickAccessUnlockUseCase.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Failure;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "state", "Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "reason", "Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;)V", "getState", "()Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "getReason", "()Lcom/amazon/rabbit/android/accessinformation/usecase/UnlockFailureReason;", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "getStatus", "()Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failure implements OneClickAccessUnlockUseCaseStatus {
        public static final int $stable = 8;
        private final UnlockFailureReason reason;
        private final OneClickAccessUnlockActionStateModel state;
        private final OneClickAccessUnlockStatus status;

        public Failure(OneClickAccessUnlockActionStateModel state, UnlockFailureReason reason) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.state = state;
            this.reason = reason;
            this.status = OneClickAccessUnlockStatus.FAILURE;
        }

        public /* synthetic */ Failure(OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, UnlockFailureReason unlockFailureReason, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(oneClickAccessUnlockActionStateModel, (i2 & 2) != 0 ? UnlockFailureReason.General.INSTANCE : unlockFailureReason);
        }

        public static /* synthetic */ Failure copy$default(Failure failure, OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, UnlockFailureReason unlockFailureReason, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oneClickAccessUnlockActionStateModel = failure.state;
            }
            if ((i2 & 2) != 0) {
                unlockFailureReason = failure.reason;
            }
            return failure.copy(oneClickAccessUnlockActionStateModel, unlockFailureReason);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final UnlockFailureReason getReason() {
            return this.reason;
        }

        public final Failure copy(OneClickAccessUnlockActionStateModel state, UnlockFailureReason reason) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Failure(state, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            return Intrinsics.areEqual(this.state, failure.state) && Intrinsics.areEqual(this.reason, failure.reason);
        }

        public final UnlockFailureReason getReason() {
            return this.reason;
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.reason.hashCode() + (this.state.hashCode() * 31);
        }

        public String toString() {
            return "Failure(state=" + this.state + ", reason=" + this.reason + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OneClickAccessUnlockUseCase.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$InProgress;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "state", "Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;)V", "getState", "()Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "getStatus", "()Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class InProgress implements OneClickAccessUnlockUseCaseStatus {
        public static final int $stable = 0;
        private final OneClickAccessUnlockActionStateModel state;
        private final OneClickAccessUnlockStatus status;

        public InProgress(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.status = OneClickAccessUnlockStatus.IN_PROGRESS;
        }

        public static /* synthetic */ InProgress copy$default(InProgress inProgress, OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oneClickAccessUnlockActionStateModel = inProgress.state;
            }
            return inProgress.copy(oneClickAccessUnlockActionStateModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        public final InProgress copy(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new InProgress(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InProgress) && Intrinsics.areEqual(this.state, ((InProgress) other).state);
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "InProgress(state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OneClickAccessUnlockUseCase.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Reset;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "state", "Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;)V", "getState", "()Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "getStatus", "()Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Reset implements OneClickAccessUnlockUseCaseStatus {
        public static final int $stable = 0;
        private final OneClickAccessUnlockActionStateModel state;
        private final OneClickAccessUnlockStatus status;

        public Reset(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.status = OneClickAccessUnlockStatus.SUCCESS;
        }

        public static /* synthetic */ Reset copy$default(Reset reset, OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oneClickAccessUnlockActionStateModel = reset.state;
            }
            return reset.copy(oneClickAccessUnlockActionStateModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        public final Reset copy(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Reset(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reset) && Intrinsics.areEqual(this.state, ((Reset) other).state);
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "Reset(state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: OneClickAccessUnlockUseCase.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus$Success;", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockUseCaseStatus;", "state", "Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "<init>", "(Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;)V", "getState", "()Lcom/amazon/rabbit/android/accessinformation/data/OneClickAccessUnlockActionStateModel;", "status", "Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "getStatus", "()Lcom/amazon/rabbit/android/accessinformation/usecase/OneClickAccessUnlockStatus;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidAccessInformation_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Success implements OneClickAccessUnlockUseCaseStatus {
        public static final int $stable = 0;
        private final OneClickAccessUnlockActionStateModel state;
        private final OneClickAccessUnlockStatus status;

        public Success(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            this.state = state;
            this.status = OneClickAccessUnlockStatus.SUCCESS;
        }

        public static /* synthetic */ Success copy$default(Success success, OneClickAccessUnlockActionStateModel oneClickAccessUnlockActionStateModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                oneClickAccessUnlockActionStateModel = success.state;
            }
            return success.copy(oneClickAccessUnlockActionStateModel);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        public final Success copy(OneClickAccessUnlockActionStateModel state) {
            Intrinsics.checkNotNullParameter(state, "state");
            return new Success(state);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.areEqual(this.state, ((Success) other).state);
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockActionStateModel getState() {
            return this.state;
        }

        @Override // com.amazon.rabbit.android.accessinformation.usecase.OneClickAccessUnlockUseCaseStatus
        public OneClickAccessUnlockStatus getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "Success(state=" + this.state + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    OneClickAccessUnlockActionStateModel getState();

    OneClickAccessUnlockStatus getStatus();
}
