package com.amazon.rabbit.android.presentation.alert.notification;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupExceptionDialog.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult;", "", "<init>", "()V", "ApprovalCanceled", "ApprovalCompleted", "Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult$ApprovalCanceled;", "Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult$ApprovalCompleted;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupExceptionsApprovalResult {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PickupExceptionDialog.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult$ApprovalCanceled;", "Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult;", "approvedExceptionScannableIds", "", "", "canceledExceptionScannableIds", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getApprovedExceptionScannableIds", "()Ljava/util/List;", "getCanceledExceptionScannableIds", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ApprovalCanceled extends PickupExceptionsApprovalResult {
        public static final int $stable = 8;
        private final List<String> approvedExceptionScannableIds;
        private final List<String> canceledExceptionScannableIds;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApprovalCanceled(List<String> approvedExceptionScannableIds, List<String> canceledExceptionScannableIds) {
            super(null);
            Intrinsics.checkNotNullParameter(approvedExceptionScannableIds, "approvedExceptionScannableIds");
            Intrinsics.checkNotNullParameter(canceledExceptionScannableIds, "canceledExceptionScannableIds");
            this.approvedExceptionScannableIds = approvedExceptionScannableIds;
            this.canceledExceptionScannableIds = canceledExceptionScannableIds;
        }

        public final List<String> getApprovedExceptionScannableIds() {
            return this.approvedExceptionScannableIds;
        }

        public final List<String> getCanceledExceptionScannableIds() {
            return this.canceledExceptionScannableIds;
        }
    }

    /* JADX INFO: compiled from: PickupExceptionDialog.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult$ApprovalCompleted;", "Lcom/amazon/rabbit/android/presentation/alert/notification/PickupExceptionsApprovalResult;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class ApprovalCompleted extends PickupExceptionsApprovalResult {
        public static final int $stable = 0;

        public ApprovalCompleted() {
            super(null);
        }
    }

    private PickupExceptionsApprovalResult() {
    }

    public /* synthetic */ PickupExceptionsApprovalResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
