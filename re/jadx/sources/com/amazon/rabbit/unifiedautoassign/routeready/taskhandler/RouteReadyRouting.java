package com.amazon.rabbit.unifiedautoassign.routeready.taskhandler;

import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazon.rabbit.unifiedautoassign.routeready.RouteReadyContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: RouteReadyTaskHandlerRouter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/unifiedautoassign/routeready/taskhandler/RouteReadyRouting;", "", "addChild", "", "contract", "Lcom/amazon/rabbit/unifiedautoassign/routeready/RouteReadyContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "detachChild", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface RouteReadyRouting {
    void addChild(RouteReadyContract contract, TaskListener taskListener);

    void detachChild();
}
