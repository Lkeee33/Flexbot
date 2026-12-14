package com.amazon.rabbit.doorstepservices.presentation.updateevcamountsync;

import com.amazon.rabbit.android.bunny.DeltaItinerarySyncManager;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent;", "", "<init>", "()V", "Initialize", "Retry", "Synced", "Failed", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Failed;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Initialize;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Retry;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Synced;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UpdateEVCAmountSyncEvent {

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Failed;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent;", DeltaItinerarySyncManager.METRIC_ITINERARY_SYNC_ATTEMPT_FAILURE, "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncFailure;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncFailure;)V", "getFailure", "()Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncFailure;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Failed extends UpdateEVCAmountSyncEvent {
        private final UpdateEVCAmountSyncFailure failure;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(UpdateEVCAmountSyncFailure failure) {
            super(null);
            Intrinsics.checkNotNullParameter(failure, "failure");
            this.failure = failure;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, UpdateEVCAmountSyncFailure updateEVCAmountSyncFailure, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                updateEVCAmountSyncFailure = failed.failure;
            }
            return failed.copy(updateEVCAmountSyncFailure);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdateEVCAmountSyncFailure getFailure() {
            return this.failure;
        }

        public final Failed copy(UpdateEVCAmountSyncFailure failure) {
            Intrinsics.checkNotNullParameter(failure, "failure");
            return new Failed(failure);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && this.failure == ((Failed) other).failure;
        }

        public final UpdateEVCAmountSyncFailure getFailure() {
            return this.failure;
        }

        public int hashCode() {
            return this.failure.hashCode();
        }

        public String toString() {
            return "Failed(failure=" + this.failure + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Initialize;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Initialize extends UpdateEVCAmountSyncEvent {
        public static final Initialize INSTANCE = new Initialize();

        private Initialize() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Initialize);
        }

        public int hashCode() {
            return 672836953;
        }

        public String toString() {
            return "Initialize";
        }
    }

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Retry;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Retry extends UpdateEVCAmountSyncEvent {
        public static final Retry INSTANCE = new Retry();

        private Retry() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Retry);
        }

        public int hashCode() {
            return -579762369;
        }

        public String toString() {
            return "Retry";
        }
    }

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0083\u0004J\n\u0010\b\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\n\u001a\u00020\u000bHÖ\u0081\u0004¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent$Synced;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Synced extends UpdateEVCAmountSyncEvent {
        public static final Synced INSTANCE = new Synced();

        private Synced() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Synced);
        }

        public int hashCode() {
            return -745858365;
        }

        public String toString() {
            return "Synced";
        }
    }

    private UpdateEVCAmountSyncEvent() {
    }

    public /* synthetic */ UpdateEVCAmountSyncEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
