package com.amazon.rabbit.pickupstatemachinegating;

import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickupStateMachineGatingManager.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001c\u0010\u0004\u001a\u0016\u0012\b\u0012\u00060\u0006j\u0002`\u0007\u0012\b\u0012\u00060\bj\u0002`\t0\u0005H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/pickupstatemachinegating/PickupStateMachineGatingManager;", "", "isStateMachineGatingEnabled", "", "provideEnablementVariablesMap", "", "Lcom/amazon/rabbit/pickupstatemachinegating/PickupStateMachineEnablementVariable;", "Lcom/amazon/rabbit/pickupstatemachinegating/EnablementVar;", "Lcom/amazon/rabbit/pickupstatemachinegating/PickupStateMachineEnablementVariableStatus;", "Lcom/amazon/rabbit/pickupstatemachinegating/Status;", "RabbitUTRGating-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface PickupStateMachineGatingManager {
    boolean isStateMachineGatingEnabled();

    Map<PickupStateMachineEnablementVariable, PickupStateMachineEnablementVariableStatus> provideEnablementVariablesMap();
}
