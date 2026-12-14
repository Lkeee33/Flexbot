package com.amazon.rabbit.returns.business.instationinstructions.taskhandler;

import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazon.rabbit.returns.business.instationinstructions.InStationInstructionsContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: InStationInstructionsTaskHandlerRouter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bV\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationinstructions/taskhandler/InStationInstructionsTaskHandlerRouting;", "", "addChild", "", "contract", "Lcom/amazon/rabbit/returns/business/instationinstructions/InStationInstructionsContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InStationInstructionsTaskHandlerRouting {
    void addChild(InStationInstructionsContract contract, TaskListener taskListener);
}
