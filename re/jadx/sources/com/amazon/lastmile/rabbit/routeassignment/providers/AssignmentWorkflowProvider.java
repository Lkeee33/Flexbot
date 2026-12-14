package com.amazon.lastmile.rabbit.routeassignment.providers;

import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.lastmile.rabbit.routeassignment.models.AssignmentWorkflowInfo;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteAssignmentProvider.kt */
/* JADX INFO: loaded from: classes25.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/AssignmentWorkflowProvider;", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/RouteAssignmentProviderInternal;", "Lcom/amazon/lastmile/rabbit/routeassignment/models/AssignmentWorkflowInfo;", "<init>", "()V", "Component", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class AssignmentWorkflowProvider extends RouteAssignmentProviderInternal<AssignmentWorkflowInfo> {
    public static final int $stable = 8;

    /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0017¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/amazon/lastmile/rabbit/routeassignment/providers/AssignmentWorkflowProvider$Component;", "", "provideAssignmentWorkflowProvider", "Lcom/amazon/lastmile/rabbit/routeassignment/providers/AssignmentWorkflowProvider;", "route-assignment-internal.release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public interface Component {

        /* JADX INFO: compiled from: RouteAssignmentProvider.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static AssignmentWorkflowProvider provideAssignmentWorkflowProvider(Component component) {
                return Component.super.provideAssignmentWorkflowProvider();
            }
        }

        default AssignmentWorkflowProvider provideAssignmentWorkflowProvider() {
            return new AssignmentWorkflowProvider();
        }
    }

    public AssignmentWorkflowProvider() {
        super(AssignmentWorkflowInfo.INSTANCE.unknown());
    }
}
