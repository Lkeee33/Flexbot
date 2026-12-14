package com.amazon.rabbit.android.presentation.autoassign.workflow;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AssignWorkflowThrowables.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables;", "", "<init>", "()V", "AssignWorkflowRouteOverridenThrowable", "AssignWorkflowPickupBlockedThrowable", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables$AssignWorkflowPickupBlockedThrowable;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables$AssignWorkflowRouteOverridenThrowable;", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class AssignWorkflowThrowables extends Throwable {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: AssignWorkflowThrowables.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables$AssignWorkflowPickupBlockedThrowable;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AssignWorkflowPickupBlockedThrowable extends AssignWorkflowThrowables {
        public static final AssignWorkflowPickupBlockedThrowable INSTANCE = new AssignWorkflowPickupBlockedThrowable();
        public static final int $stable = 8;

        private AssignWorkflowPickupBlockedThrowable() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: AssignWorkflowThrowables.kt */
    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables$AssignWorkflowRouteOverridenThrowable;", "Lcom/amazon/rabbit/android/presentation/autoassign/workflow/AssignWorkflowThrowables;", "<init>", "()V", "app_StandaloneDefaultPermProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class AssignWorkflowRouteOverridenThrowable extends AssignWorkflowThrowables {
        public static final AssignWorkflowRouteOverridenThrowable INSTANCE = new AssignWorkflowRouteOverridenThrowable();
        public static final int $stable = 8;

        private AssignWorkflowRouteOverridenThrowable() {
            super(null);
        }
    }

    private AssignWorkflowThrowables() {
    }

    public /* synthetic */ AssignWorkflowThrowables(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
