package com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal.taskhandler;

import com.amazon.rabbit.blockextension.taskhandlers.extensionoffermodal.ExtensionOfferModalContract;
import com.amazon.rabbit.platform.tasks.TaskListener;
import kotlin.Metadata;

/* JADX INFO: compiled from: ExtensionOfferModalTaskHandlerRouter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/taskhandler/ExtensionOfferModalRouting;", "", "addChild", "", "contract", "Lcom/amazon/rabbit/blockextension/taskhandlers/extensionoffermodal/ExtensionOfferModalContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "detachChild", "RabbitRouteAssignment-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ExtensionOfferModalRouting {
    void addChild(ExtensionOfferModalContract contract, TaskListener taskListener);

    void detachChild();
}
