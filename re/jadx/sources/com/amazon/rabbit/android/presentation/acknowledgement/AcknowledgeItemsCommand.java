package com.amazon.rabbit.android.presentation.acknowledgement;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsCommand;", "", "<init>", "()V", "Complete", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsCommand$Complete;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AcknowledgeItemsCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AcknowledgeItemsInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsCommand;", "isAcknowledged", "", "acknowledgeItemsResult", "Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResult;", "<init>", "(ZLcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResult;)V", "()Z", "getAcknowledgeItemsResult", "()Lcom/amazon/rabbit/android/presentation/acknowledgement/AcknowledgeItemsResult;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends AcknowledgeItemsCommand {
        public static final int $stable = 8;
        private final AcknowledgeItemsResult acknowledgeItemsResult;
        private final boolean isAcknowledged;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(boolean z2, AcknowledgeItemsResult acknowledgeItemsResult) {
            super(null);
            Intrinsics.checkNotNullParameter(acknowledgeItemsResult, "acknowledgeItemsResult");
            this.isAcknowledged = z2;
            this.acknowledgeItemsResult = acknowledgeItemsResult;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, boolean z2, AcknowledgeItemsResult acknowledgeItemsResult, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                z2 = complete.isAcknowledged;
            }
            if ((i2 & 2) != 0) {
                acknowledgeItemsResult = complete.acknowledgeItemsResult;
            }
            return complete.copy(z2, acknowledgeItemsResult);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsAcknowledged() {
            return this.isAcknowledged;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AcknowledgeItemsResult getAcknowledgeItemsResult() {
            return this.acknowledgeItemsResult;
        }

        public final Complete copy(boolean isAcknowledged, AcknowledgeItemsResult acknowledgeItemsResult) {
            Intrinsics.checkNotNullParameter(acknowledgeItemsResult, "acknowledgeItemsResult");
            return new Complete(isAcknowledged, acknowledgeItemsResult);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            Complete complete = (Complete) other;
            return this.isAcknowledged == complete.isAcknowledged && Intrinsics.areEqual(this.acknowledgeItemsResult, complete.acknowledgeItemsResult);
        }

        public final AcknowledgeItemsResult getAcknowledgeItemsResult() {
            return this.acknowledgeItemsResult;
        }

        public int hashCode() {
            return this.acknowledgeItemsResult.hashCode() + (Boolean.hashCode(this.isAcknowledged) * 31);
        }

        public final boolean isAcknowledged() {
            return this.isAcknowledged;
        }

        public String toString() {
            return "Complete(isAcknowledged=" + this.isAcknowledged + ", acknowledgeItemsResult=" + this.acknowledgeItemsResult + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private AcknowledgeItemsCommand() {
    }

    public /* synthetic */ AcknowledgeItemsCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
