package com.amazon.flex.scheduling.mvi.navigation;

import androidx.activity.result.contract.ActivityResultContract;
import com.amazon.flex.scheduling.validation.models.ChallengeType;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewRouter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R\u001e\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/amazon/flex/scheduling/mvi/navigation/ViewRouter;", "ViewEvent", "", "filterActivityResultContract", "Landroidx/activity/result/contract/ActivityResultContract;", "getFilterActivityResultContract", "()Landroidx/activity/result/contract/ActivityResultContract;", "instantOffersMapResultContract", "getInstantOffersMapResultContract", "validateChallengeContract", "Lcom/amazon/flex/scheduling/validation/models/ChallengeType;", "getValidateChallengeContract", "FlexSchedulingGUI-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ViewRouter<ViewEvent> {

    /* JADX INFO: compiled from: ViewRouter.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static <ViewEvent> ActivityResultContract<?, ViewEvent> getFilterActivityResultContract(ViewRouter<ViewEvent> viewRouter) {
            return ViewRouter.super.getFilterActivityResultContract();
        }

        @Deprecated
        public static <ViewEvent> ActivityResultContract<?, ViewEvent> getInstantOffersMapResultContract(ViewRouter<ViewEvent> viewRouter) {
            return ViewRouter.super.getInstantOffersMapResultContract();
        }

        @Deprecated
        public static <ViewEvent> ActivityResultContract<ChallengeType, ViewEvent> getValidateChallengeContract(ViewRouter<ViewEvent> viewRouter) {
            return ViewRouter.super.getValidateChallengeContract();
        }
    }

    default ActivityResultContract<?, ViewEvent> getFilterActivityResultContract() {
        throw new IllegalStateException("Implement filters contract before accessing it");
    }

    default ActivityResultContract<?, ViewEvent> getInstantOffersMapResultContract() {
        throw new IllegalStateException("Implement IO Map contract before accessing it");
    }

    default ActivityResultContract<ChallengeType, ViewEvent> getValidateChallengeContract() {
        throw new IllegalStateException("Implement Validate Challenge contract before accessing it");
    }
}
