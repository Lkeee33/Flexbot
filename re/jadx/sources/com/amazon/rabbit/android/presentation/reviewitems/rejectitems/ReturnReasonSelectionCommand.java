package com.amazon.rabbit.android.presentation.reviewitems.rejectitems;

import androidx.collection.DoubleList$$ExternalSyntheticOutline1;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.reason.ReturnMenuReason;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand;", "", "<init>", "()V", "CloseReturnReasonDialog", "UpdateRejectedItemsReturnReasonCount", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand$CloseReturnReasonDialog;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand$UpdateRejectedItemsReturnReasonCount;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class ReturnReasonSelectionCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand$CloseReturnReasonDialog;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class CloseReturnReasonDialog extends ReturnReasonSelectionCommand {
        public static final int $stable = 0;
        public static final CloseReturnReasonDialog INSTANCE = new CloseReturnReasonDialog();

        private CloseReturnReasonDialog() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: ReturnReasonSelectionDialogInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand$UpdateRejectedItemsReturnReasonCount;", "Lcom/amazon/rabbit/android/presentation/reviewitems/rejectitems/ReturnReasonSelectionCommand;", "returnReasonCountMap", "", "Lcom/amazon/rabbit/android/presentation/reason/ReturnMenuReason;", "", "<init>", "(Ljava/util/Map;)V", "getReturnReasonCountMap", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateRejectedItemsReturnReasonCount extends ReturnReasonSelectionCommand {
        public static final int $stable = 8;
        private final Map<ReturnMenuReason, Integer> returnReasonCountMap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateRejectedItemsReturnReasonCount(Map<ReturnMenuReason, Integer> returnReasonCountMap) {
            super(null);
            Intrinsics.checkNotNullParameter(returnReasonCountMap, "returnReasonCountMap");
            this.returnReasonCountMap = returnReasonCountMap;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdateRejectedItemsReturnReasonCount copy$default(UpdateRejectedItemsReturnReasonCount updateRejectedItemsReturnReasonCount, Map map, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                map = updateRejectedItemsReturnReasonCount.returnReasonCountMap;
            }
            return updateRejectedItemsReturnReasonCount.copy(map);
        }

        public final Map<ReturnMenuReason, Integer> component1() {
            return this.returnReasonCountMap;
        }

        public final UpdateRejectedItemsReturnReasonCount copy(Map<ReturnMenuReason, Integer> returnReasonCountMap) {
            Intrinsics.checkNotNullParameter(returnReasonCountMap, "returnReasonCountMap");
            return new UpdateRejectedItemsReturnReasonCount(returnReasonCountMap);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateRejectedItemsReturnReasonCount) && Intrinsics.areEqual(this.returnReasonCountMap, ((UpdateRejectedItemsReturnReasonCount) other).returnReasonCountMap);
        }

        public final Map<ReturnMenuReason, Integer> getReturnReasonCountMap() {
            return this.returnReasonCountMap;
        }

        public int hashCode() {
            return this.returnReasonCountMap.hashCode();
        }

        public String toString() {
            return DoubleList$$ExternalSyntheticOutline1.m("UpdateRejectedItemsReturnReasonCount(returnReasonCountMap=", CrashDetailKeys.CLOSED_PARENTHESIS, this.returnReasonCountMap);
        }
    }

    private ReturnReasonSelectionCommand() {
    }

    public /* synthetic */ ReturnReasonSelectionCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
