package com.amazon.rabbit.android.presentation.pickup.pickupreview;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupReviewInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "", "<init>", "()V", "Complete", "SwipeToFinish", "OnPickupComplete", "PostPickupComplete", "UpdateUI", "PickupWithStopLevelException", "SuccessfulPickup", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$OnPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$PickupWithStopLevelException;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$PostPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$SuccessfulPickup;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$SwipeToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$UpdateUI;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupReviewCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\tJ\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0083\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$Complete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "contract", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewContract;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewContract;)V", "getContract$app_StandaloneDefaultPermProdRelease", "()Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewContract;", "component1", "component1$app_StandaloneDefaultPermProdRelease", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class Complete extends PickupReviewCommand {
        public static final int $stable = 8;
        private final PickupReviewContract contract;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Complete(PickupReviewContract contract) {
            super(null);
            Intrinsics.checkNotNullParameter(contract, "contract");
            this.contract = contract;
        }

        public static /* synthetic */ Complete copy$default(Complete complete, PickupReviewContract pickupReviewContract, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                pickupReviewContract = complete.contract;
            }
            return complete.copy(pickupReviewContract);
        }

        /* JADX INFO: renamed from: component1$app_StandaloneDefaultPermProdRelease, reason: from getter */
        public final PickupReviewContract getContract() {
            return this.contract;
        }

        public final Complete copy(PickupReviewContract contract) {
            Intrinsics.checkNotNullParameter(contract, "contract");
            return new Complete(contract);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Complete) && Intrinsics.areEqual(this.contract, ((Complete) other).contract);
        }

        public final PickupReviewContract getContract$app_StandaloneDefaultPermProdRelease() {
            return this.contract;
        }

        public int hashCode() {
            return this.contract.hashCode();
        }

        public String toString() {
            return "Complete(contract=" + this.contract + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$OnPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class OnPickupComplete extends PickupReviewCommand {
        public static final int $stable = 0;
        public static final OnPickupComplete INSTANCE = new OnPickupComplete();

        private OnPickupComplete() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$PickupWithStopLevelException;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class PickupWithStopLevelException extends PickupReviewCommand {
        public static final int $stable = 0;
        public static final PickupWithStopLevelException INSTANCE = new PickupWithStopLevelException();

        private PickupWithStopLevelException() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$PostPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostPickupComplete extends PickupReviewCommand {
        public static final int $stable = 8;
        private final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PostPickupComplete(Context context) {
            super(null);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
        }

        public static /* synthetic */ PostPickupComplete copy$default(PostPickupComplete postPickupComplete, Context context, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                context = postPickupComplete.context;
            }
            return postPickupComplete.copy(context);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        public final PostPickupComplete copy(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new PostPickupComplete(context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PostPickupComplete) && Intrinsics.areEqual(this.context, ((PostPickupComplete) other).context);
        }

        public final Context getContext() {
            return this.context;
        }

        public int hashCode() {
            return this.context.hashCode();
        }

        public String toString() {
            return "PostPickupComplete(context=" + this.context + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$SuccessfulPickup;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SuccessfulPickup extends PickupReviewCommand {
        public static final int $stable = 0;
        public static final SuccessfulPickup INSTANCE = new SuccessfulPickup();

        private SuccessfulPickup() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$SwipeToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwipeToFinish extends PickupReviewCommand {
        public static final int $stable = 0;
        public static final SwipeToFinish INSTANCE = new SwipeToFinish();

        private SwipeToFinish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand$UpdateUI;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewCommand;", "data", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;)V", "getData", "()Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateUI extends PickupReviewCommand {
        public static final int $stable = 0;
        private final UIData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpdateUI(UIData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ UpdateUI copy$default(UpdateUI updateUI, UIData uIData, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                uIData = updateUI.data;
            }
            return updateUI.copy(uIData);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final UIData getData() {
            return this.data;
        }

        public final UpdateUI copy(UIData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new UpdateUI(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateUI) && Intrinsics.areEqual(this.data, ((UpdateUI) other).data);
        }

        public final UIData getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        public String toString() {
            return "UpdateUI(data=" + this.data + CrashDetailKeys.CLOSED_PARENTHESIS;
        }
    }

    private PickupReviewCommand() {
    }

    public /* synthetic */ PickupReviewCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
