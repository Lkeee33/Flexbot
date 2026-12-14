package com.amazon.rabbit.android.presentation.dsplite;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent;", "", "<init>", "()V", "LaunchWaitScreen", "LaunchRouteOverviewScreen", "LaunchConfirmRouteScreen", "LaunchContactDSPScreen", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchConfirmRouteScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchContactDSPScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchRouteOverviewScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchWaitScreen;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DSPLiteWorkflowManagerEvent {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchConfirmRouteScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchConfirmRouteScreen extends DSPLiteWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LaunchConfirmRouteScreen INSTANCE = new LaunchConfirmRouteScreen();

        private LaunchConfirmRouteScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchContactDSPScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchContactDSPScreen extends DSPLiteWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LaunchContactDSPScreen INSTANCE = new LaunchContactDSPScreen();

        private LaunchContactDSPScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchRouteOverviewScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchRouteOverviewScreen extends DSPLiteWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LaunchRouteOverviewScreen INSTANCE = new LaunchRouteOverviewScreen();

        private LaunchRouteOverviewScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent$LaunchWaitScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerEvent;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class LaunchWaitScreen extends DSPLiteWorkflowManagerEvent {
        public static final int $stable = 0;
        public static final LaunchWaitScreen INSTANCE = new LaunchWaitScreen();

        private LaunchWaitScreen() {
            super(null);
        }
    }

    private DSPLiteWorkflowManagerEvent() {
    }

    public /* synthetic */ DSPLiteWorkflowManagerEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
