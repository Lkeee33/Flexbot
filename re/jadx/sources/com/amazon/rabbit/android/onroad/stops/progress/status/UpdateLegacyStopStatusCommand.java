package com.amazon.rabbit.android.onroad.stops.progress.status;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateLegacyStopStatusInteractor.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand;", "", "<init>", "()V", "UpdateStatus", "OnStatusUpdated", "Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand$OnStatusUpdated;", "Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand$UpdateStatus;", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UpdateLegacyStopStatusCommand {

    /* JADX INFO: compiled from: UpdateLegacyStopStatusInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand$OnStatusUpdated;", "Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand;", "<init>", "()V", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnStatusUpdated extends UpdateLegacyStopStatusCommand {
        public static final OnStatusUpdated INSTANCE = new OnStatusUpdated();

        private OnStatusUpdated() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: UpdateLegacyStopStatusInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand$UpdateStatus;", "Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusCommand;", "contract", "Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusContract;", "updateHistoryRecords", "", "<init>", "(Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusContract;Z)V", "getContract", "()Lcom/amazon/rabbit/android/onroad/stops/progress/status/UpdateLegacyStopStatusContract;", "getUpdateHistoryRecords", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "RabbitAndroidOnRoad_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateStatus extends UpdateLegacyStopStatusCommand {
        private final UpdateLegacyStopStatusContract contract;
        private final boolean updateHistoryRecords;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateStatus(UpdateLegacyStopStatusContract contract, boolean z2) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
            this.updateHistoryRecords = z2;
        }

        public static /* synthetic */ UpdateStatus copy$default(UpdateStatus updateStatus, UpdateLegacyStopStatusContract updateLegacyStopStatusContract, boolean z2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                updateLegacyStopStatusContract = updateStatus.contract;
            }
            if ((i2 & 2) != 0) {
                z2 = updateStatus.updateHistoryRecords;
            }
            return updateStatus.copy(updateLegacyStopStatusContract, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdateLegacyStopStatusContract getContract() {
            return this.contract;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getUpdateHistoryRecords() {
            return this.updateHistoryRecords;
        }

        public final UpdateStatus copy(UpdateLegacyStopStatusContract contract, boolean updateHistoryRecords) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new UpdateStatus(contract, updateHistoryRecords);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateStatus)) {
                return false;
            }
            UpdateStatus updateStatus = (UpdateStatus) other;
            return Intrinsics.areEqual(this.contract, updateStatus.contract) && this.updateHistoryRecords == updateStatus.updateHistoryRecords;
        }

        public final UpdateLegacyStopStatusContract getContract() {
            return this.contract;
        }

        public final boolean getUpdateHistoryRecords() {
            return this.updateHistoryRecords;
        }

        public int hashCode() {
            return Boolean.hashCode(this.updateHistoryRecords) + (this.contract.hashCode() * 31);
        }

        public String toString() {
            return "UpdateStatus(contract=" + this.contract + ", updateHistoryRecords=" + this.updateHistoryRecords + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private UpdateLegacyStopStatusCommand() {
    }

    public /* synthetic */ UpdateLegacyStopStatusCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
