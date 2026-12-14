package com.amazon.rabbit.pickup.workflow.task;

import com.amazon.rabbit.pickup.workflow.model.PickupExtensionType;
import com.google.gson.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetermineNextExtensionTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"execution", "Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;", "getExecution", "(Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;)Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "RabbitPickup-Kotlin_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DetermineNextExtensionTaskKt {
    public static final ExtensionExecution getExecution(PickupExtensionType pickupExtensionType) {
        Intrinsics.checkNotNullParameter(pickupExtensionType, "<this>");
        return new ExtensionExecution(pickupExtensionType.getExtensionName(), new JsonObject());
    }
}
