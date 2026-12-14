package com.amazon.rabbit.android.presentation.reviewitems.rejectitems;

import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.ReturnMenuReason;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent;", "", "<init>", "()V", "RejectItemsSubmitButtonClicked", "CancelButtonPressed", "CloseIconPressed", "ReturnReasonCountChanged", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$CancelButtonPressed;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$CloseIconPressed;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$RejectItemsSubmitButtonClicked;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$ReturnReasonCountChanged;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReturnReasonSelectionEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$CancelButtonPressed;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CancelButtonPressed extends ReturnReasonSelectionEvent {
        public static final int $stable = 0;
        public static final CancelButtonPressed INSTANCE = new CancelButtonPressed();

        private CancelButtonPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$CloseIconPressed;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseIconPressed extends ReturnReasonSelectionEvent {
        public static final int $stable = 0;
        public static final CloseIconPressed INSTANCE = new CloseIconPressed();

        private CloseIconPressed() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$RejectItemsSubmitButtonClicked;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class RejectItemsSubmitButtonClicked extends ReturnReasonSelectionEvent {
        public static final int $stable = 0;
        public static final RejectItemsSubmitButtonClicked INSTANCE = new RejectItemsSubmitButtonClicked();

        private RejectItemsSubmitButtonClicked() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent$ReturnReasonCountChanged;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionEvent;", "returnReason", "Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "currentCount", "", "countUpdateActionType", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/CountUpdateActionType;", "<init>", "(Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;Ljava/lang/String;Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/CountUpdateActionType;)V", "getReturnReason", "()Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "getCurrentCount", "()Ljava/lang/String;", "getCountUpdateActionType", "()Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/CountUpdateActionType;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class ReturnReasonCountChanged extends ReturnReasonSelectionEvent {
        public static final int $stable = 0;
        private final CountUpdateActionType countUpdateActionType;
        private final String currentCount;
        private final ReturnMenuReason returnReason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReturnReasonCountChanged(ReturnMenuReason returnReason, String currentCount, CountUpdateActionType countUpdateActionType) {
            super(null);
            Intrinsics.checkNotNullParameter(returnReason, "returnReason");
            Intrinsics.checkNotNullParameter(currentCount, "currentCount");
            Intrinsics.checkNotNullParameter(countUpdateActionType, "countUpdateActionType");
            this.returnReason = returnReason;
            this.currentCount = currentCount;
            this.countUpdateActionType = countUpdateActionType;
        }

        public static /* synthetic */ ReturnReasonCountChanged copy$default(ReturnReasonCountChanged returnReasonCountChanged, ReturnMenuReason returnMenuReason, String str, CountUpdateActionType countUpdateActionType, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                returnMenuReason = returnReasonCountChanged.returnReason;
            }
            if ((i2 & 2) != 0) {
                str = returnReasonCountChanged.currentCount;
            }
            if ((i2 & 4) != 0) {
                countUpdateActionType = returnReasonCountChanged.countUpdateActionType;
            }
            return returnReasonCountChanged.copy(returnMenuReason, str, countUpdateActionType);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ReturnMenuReason getReturnReason() {
            return this.returnReason;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCurrentCount() {
            return this.currentCount;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final CountUpdateActionType getCountUpdateActionType() {
            return this.countUpdateActionType;
        }

        public final ReturnReasonCountChanged copy(ReturnMenuReason returnReason, String currentCount, CountUpdateActionType countUpdateActionType) {
            Intrinsics.checkNotNullParameter(returnReason, "returnReason");
            Intrinsics.checkNotNullParameter(currentCount, "currentCount");
            Intrinsics.checkNotNullParameter(countUpdateActionType, "countUpdateActionType");
            return new ReturnReasonCountChanged(returnReason, currentCount, countUpdateActionType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReturnReasonCountChanged)) {
                return false;
            }
            ReturnReasonCountChanged returnReasonCountChanged = (ReturnReasonCountChanged) other;
            return this.returnReason == returnReasonCountChanged.returnReason && Intrinsics.areEqual(this.currentCount, returnReasonCountChanged.currentCount) && this.countUpdateActionType == returnReasonCountChanged.countUpdateActionType;
        }

        public final CountUpdateActionType getCountUpdateActionType() {
            return this.countUpdateActionType;
        }

        public final String getCurrentCount() {
            return this.currentCount;
        }

        public final ReturnMenuReason getReturnReason() {
            return this.returnReason;
        }

        public int hashCode() {
            return this.countUpdateActionType.hashCode() + c$$ExternalSyntheticOutline0.m(this.returnReason.hashCode() * 31, 31, this.currentCount);
        }

        public String toString() {
            return "ReturnReasonCountChanged(returnReason=" + this.returnReason + ", currentCount=" + this.currentCount + ", countUpdateActionType=" + this.countUpdateActionType + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private ReturnReasonSelectionEvent() {
    }

    public /* synthetic */ ReturnReasonSelectionEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
