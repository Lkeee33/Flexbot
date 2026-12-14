package com.amazon.rabbit.android.presentation.autoassign.workflow;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState;", "", "<init>", "()V", "Loading", "Ready", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState$Loading;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState$Ready;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignWorkflowLoadingViewState {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState$Loading;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Loading extends AssignWorkflowLoadingViewState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AutoAssignWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState$Ready;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowLoadingViewState;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Ready extends AssignWorkflowLoadingViewState {
        public static final int $stable = 0;
        public static final Ready INSTANCE = new Ready();

        private Ready() {
            super(null);
        }
    }

    private AssignWorkflowLoadingViewState() {
    }

    public /* synthetic */ AssignWorkflowLoadingViewState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
