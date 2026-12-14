package com.amazon.rabbit.returns.business.instationconfirmation.taskhandler;

import com.amazon.rabbit.platform.tasks.TaskListener;
import com.amazon.rabbit.returns.business.instationconfirmation.InStationConfirmationContract;
import kotlin.Metadata;

/* JADX INFO: compiled from: InStationConfirmationTaskHandlerRouter.kt */
/* JADX INFO: loaded from: classes17.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bV\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/returns/business/instationconfirmation/taskhandler/InStationConfirmationTaskHandlerRouting;", "", "addChild", "", "contract", "Lcom/amazon/rabbit/returns/business/instationconfirmation/InStationConfirmationContract;", "taskListener", "Lcom/amazon/rabbit/platform/tasks/TaskListener;", "RabbitReturns-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface InStationConfirmationTaskHandlerRouting {
    void addChild(InStationConfirmationContract contract, TaskListener taskListener);
}
