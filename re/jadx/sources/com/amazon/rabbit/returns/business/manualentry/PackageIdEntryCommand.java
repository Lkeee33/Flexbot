package com.amazon.rabbit.returns.business.manualentry;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand;", "", "<init>", "()V", "Complete", "DisplayNetworkConnectivityError", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand$Complete;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand$DisplayNetworkConnectivityError;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PackageIdEntryCommand {

    /* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand$Complete;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand;", "updatedContract", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryOutput;", "<init>", "(Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryOutput;)V", "getUpdatedContract", "()Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryOutput;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PackageIdEntryCommand {
        private final PackageIdEntryOutput updatedContract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PackageIdEntryOutput updatedContract) {
            super(null);
            Intrinsics.checkNotNullParameter(updatedContract, "updatedContract");
            this.updatedContract = updatedContract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PackageIdEntryOutput packageIdEntryOutput, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                packageIdEntryOutput = complete.updatedContract;
            }
            return complete.copy(packageIdEntryOutput);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PackageIdEntryOutput getUpdatedContract() {
            return this.updatedContract;
        }

        public final Complete copy(PackageIdEntryOutput updatedContract) {
            Intrinsics.checkNotNullParameter(updatedContract, "updatedContract");
            return new Complete(updatedContract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.updatedContract, ((Complete) other).updatedContract);
        }

        public final PackageIdEntryOutput getUpdatedContract() {
            return this.updatedContract;
        }

        public int hashCode() {
            return this.updatedContract.hashCode();
        }

        public String toString() {
            return "Complete(updatedContract=" + this.updatedContract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PackageIdEntryInteractor.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand$DisplayNetworkConnectivityError;", "Lcom/amazon/rabbit/returns/business/manualentry/PackageIdEntryCommand;", "<init>", "()V", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DisplayNetworkConnectivityError extends PackageIdEntryCommand {
        public static final DisplayNetworkConnectivityError INSTANCE = new DisplayNetworkConnectivityError();

        private DisplayNetworkConnectivityError() {
            super(null);
        }
    }

    private PackageIdEntryCommand() {
    }

    public /* synthetic */ PackageIdEntryCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
