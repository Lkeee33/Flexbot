package com.amazon.rabbit.android.presentation.dsplite;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "", "<init>", "()V", "AttachWaitScreen", "AttachRouteOverviewScreen", "AttachConfirmScanScreen", "DetachCurrentAttachedChildRouter", "AttachContactDSPScreen", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachConfirmScanScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachContactDSPScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachRouteOverviewScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachWaitScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class DSPLiteWorkflowManagerCommand {
    public static final int $stable = 0;

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachConfirmScanScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachConfirmScanScreen extends DSPLiteWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final AttachConfirmScanScreen INSTANCE = new AttachConfirmScanScreen();

        private AttachConfirmScanScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachContactDSPScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachContactDSPScreen extends DSPLiteWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final AttachContactDSPScreen INSTANCE = new AttachContactDSPScreen();

        private AttachContactDSPScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachRouteOverviewScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachRouteOverviewScreen extends DSPLiteWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final AttachRouteOverviewScreen INSTANCE = new AttachRouteOverviewScreen();

        private AttachRouteOverviewScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$AttachWaitScreen;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AttachWaitScreen extends DSPLiteWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final AttachWaitScreen INSTANCE = new AttachWaitScreen();

        private AttachWaitScreen() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: DSPLiteWorkflowManagerInteractor.kt */
    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand$DetachCurrentAttachedChildRouter;", "Lcom/amazon/rabbit/android/presentation/dsplite/DSPLiteWorkflowManagerCommand;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class DetachCurrentAttachedChildRouter extends DSPLiteWorkflowManagerCommand {
        public static final int $stable = 0;
        public static final DetachCurrentAttachedChildRouter INSTANCE = new DetachCurrentAttachedChildRouter();

        private DetachCurrentAttachedChildRouter() {
            super(null);
        }
    }

    private DSPLiteWorkflowManagerCommand() {
    }

    public /* synthetic */ DSPLiteWorkflowManagerCommand(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
