package com.amazon.rabbit.android.presentation.pickup.pickupreview;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.business.metrics.PickupPreReqMetricsDelegateImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupReviewInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "", "<init>", "()V", PickupPreReqMetricsDelegateImpl.FINISH, PickupPreReqMetricsDelegateImpl.START, "SwipedToFinish", "PostPickupComplete", "UpdateUI", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$Finish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$PostPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$Start;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$SwipedToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$UpdateUI;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PickupReviewEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$Finish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Finish extends PickupReviewEvent {
        public static final int $stable = 0;
        public static final Finish INSTANCE = new Finish();

        private Finish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$PostPickupComplete;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getContext", "()Landroid/content/Context;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class PostPickupComplete extends PickupReviewEvent {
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$Start;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Start extends PickupReviewEvent {
        public static final int $stable = 0;
        public static final Start INSTANCE = new Start();

        private Start() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$SwipedToFinish;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class SwipedToFinish extends PickupReviewEvent {
        public static final int $stable = 0;
        public static final SwipedToFinish INSTANCE = new SwipedToFinish();

        private SwipedToFinish() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PickupReviewInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent$UpdateUI;", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/PickupReviewEvent;", "data", "Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "<init>", "(Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;)V", "getData", "()Lcom/amazon/rabbit/android/presentation/pickup/pickupreview/UIData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class UpdateUI extends PickupReviewEvent {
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

    private PickupReviewEvent() {
    }

    public /* synthetic */ PickupReviewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
