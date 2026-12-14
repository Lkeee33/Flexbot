package com.amazon.rabbit.android.presentation.checkin.helpoption.pairWithDriver;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.checkin.partner.helper.QRGeneratorContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "", "<init>", "()V", "DetachCurrentAttachedChildRouter", "SyncPairedProviderDetailsDocument", "PauseSyncPairedProviderDetailsDocument", "SyncItinerary", "AttachHelperQRGeneratorRouter", "FinishPairWithDriverWorkflow", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$AttachHelperQRGeneratorRouter;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$FinishPairWithDriverWorkflow;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$SyncItinerary;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$SyncPairedProviderDetailsDocument;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class IronhidePairWithDriverCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$AttachHelperQRGeneratorRouter;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorContract;)V", "getContract", "()Lcom/amazon/rabbit/android/presentation/checkin/partner/helper/QRGeneratorContract;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class AttachHelperQRGeneratorRouter extends IronhidePairWithDriverCommand {
        public static final int $stable = 8;
        private final QRGeneratorContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AttachHelperQRGeneratorRouter(QRGeneratorContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ AttachHelperQRGeneratorRouter copy$default(AttachHelperQRGeneratorRouter attachHelperQRGeneratorRouter, QRGeneratorContract qRGeneratorContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                qRGeneratorContract = attachHelperQRGeneratorRouter.contract;
            }
            return attachHelperQRGeneratorRouter.copy(qRGeneratorContract);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final QRGeneratorContract getContract() {
            return this.contract;
        }

        public final AttachHelperQRGeneratorRouter copy(QRGeneratorContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new AttachHelperQRGeneratorRouter(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AttachHelperQRGeneratorRouter) && Intrinsics.areEqual(this.contract, ((AttachHelperQRGeneratorRouter) other).contract);
        }

        public final QRGeneratorContract getContract() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "AttachHelperQRGeneratorRouter(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachCurrentAttachedChildRouter extends IronhidePairWithDriverCommand {
        public static final int $stable = 0;
        public static final DetachCurrentAttachedChildRouter INSTANCE = new DetachCurrentAttachedChildRouter();

        private DetachCurrentAttachedChildRouter() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$FinishPairWithDriverWorkflow;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "success", "", "skipNotification", "<init>", "(ZZ)V", "getSuccess", "()Z", "getSkipNotification", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class FinishPairWithDriverWorkflow extends IronhidePairWithDriverCommand {
        public static final int $stable = 0;
        private final boolean skipNotification;
        private final boolean success;

        public FinishPairWithDriverWorkflow(boolean z2, boolean z3) {
            super(null);
            this.success = z2;
            this.skipNotification = z3;
        }

        public /* synthetic */ FinishPairWithDriverWorkflow(boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(z2, (i2 & 2) != 0 ? false : z3);
        }

        public static /* synthetic */ FinishPairWithDriverWorkflow copy$default(FinishPairWithDriverWorkflow finishPairWithDriverWorkflow, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = finishPairWithDriverWorkflow.success;
            }
            if ((i2 & 2) != 0) {
                z3 = finishPairWithDriverWorkflow.skipNotification;
            }
            return finishPairWithDriverWorkflow.copy(z2, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSkipNotification() {
            return this.skipNotification;
        }

        public final FinishPairWithDriverWorkflow copy(boolean success, boolean skipNotification) {
            return new FinishPairWithDriverWorkflow(success, skipNotification);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FinishPairWithDriverWorkflow)) {
                return false;
            }
            FinishPairWithDriverWorkflow finishPairWithDriverWorkflow = (FinishPairWithDriverWorkflow) other;
            return this.success == finishPairWithDriverWorkflow.success && this.skipNotification == finishPairWithDriverWorkflow.skipNotification;
        }

        public final boolean getSkipNotification() {
            return this.skipNotification;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            return Boolean.hashCode(this.skipNotification) + (Boolean.hashCode(this.success) * 31);
        }

        public String toString() {
            return LMSigParameters$1$$ExternalSyntheticOutline0.m("FinishPairWithDriverWorkflow(success=", ", skipNotification=", CrashDetailKeys.CLOSED_PARENTHESIS, this.success, this.skipNotification);
        }
    }

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$PauseSyncPairedProviderDetailsDocument;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PauseSyncPairedProviderDetailsDocument extends IronhidePairWithDriverCommand {
        public static final int $stable = 0;
        public static final PauseSyncPairedProviderDetailsDocument INSTANCE = new PauseSyncPairedProviderDetailsDocument();

        private PauseSyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$SyncItinerary;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SyncItinerary extends IronhidePairWithDriverCommand {
        public static final int $stable = 0;
        public static final SyncItinerary INSTANCE = new SyncItinerary();

        private SyncItinerary() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: IronhidePairWithDriverInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand$SyncPairedProviderDetailsDocument;", "Lcom/amazon/rabbit/android/presentation/checkin/helpoption/pairWithDriver/IronhidePairWithDriverCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SyncPairedProviderDetailsDocument extends IronhidePairWithDriverCommand {
        public static final int $stable = 0;
        public static final SyncPairedProviderDetailsDocument INSTANCE = new SyncPairedProviderDetailsDocument();

        private SyncPairedProviderDetailsDocument() {
            super(null);
        }
    }

    private IronhidePairWithDriverCommand() {
    }

    public /* synthetic */ IronhidePairWithDriverCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
