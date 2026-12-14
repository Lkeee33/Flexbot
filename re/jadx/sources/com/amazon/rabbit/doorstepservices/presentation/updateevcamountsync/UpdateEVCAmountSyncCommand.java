package com.amazon.rabbit.doorstepservices.presentation.updateevcamountsync;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand;", "", "<init>", "()V", "Sync", "Complete", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand$Sync;", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class UpdateEVCAmountSyncCommand {

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand$Complete;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand;", "result", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncResult;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncResult;)V", "getResult", "()Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends UpdateEVCAmountSyncCommand {
        private final UpdateEVCAmountSyncResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(UpdateEVCAmountSyncResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, UpdateEVCAmountSyncResult updateEVCAmountSyncResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                updateEVCAmountSyncResult = complete.result;
            }
            return complete.copy(updateEVCAmountSyncResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdateEVCAmountSyncResult getResult() {
            return this.result;
        }

        public final Complete copy(UpdateEVCAmountSyncResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Complete(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.result, ((Complete) other).result);
        }

        public final UpdateEVCAmountSyncResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "Complete(result=" + this.result + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: UpdateEVCAmountSyncInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand$Sync;", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncCommand;", "contract", "Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncContract;", "<init>", "(Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncContract;)V", "getContract", "()Lcom/amazon/rabbit/doorstepservices/presentation/updateevcamountsync/UpdateEVCAmountSyncContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Sync extends UpdateEVCAmountSyncCommand {
        private final UpdateEVCAmountSyncContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sync(UpdateEVCAmountSyncContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Sync copy$default(Sync sync, UpdateEVCAmountSyncContract updateEVCAmountSyncContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                updateEVCAmountSyncContract = sync.contract;
            }
            return sync.copy(updateEVCAmountSyncContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UpdateEVCAmountSyncContract getContract() {
            return this.contract;
        }

        public final Sync copy(UpdateEVCAmountSyncContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Sync(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Sync) && Intrinsics.areEqual(this.contract, ((Sync) other).contract);
        }

        public final UpdateEVCAmountSyncContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Sync(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private UpdateEVCAmountSyncCommand() {
    }

    public /* synthetic */ UpdateEVCAmountSyncCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
