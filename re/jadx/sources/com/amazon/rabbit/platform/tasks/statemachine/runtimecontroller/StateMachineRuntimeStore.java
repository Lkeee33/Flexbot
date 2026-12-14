package com.amazon.rabbit.platform.tasks.statemachine.runtimecontroller;

import com.amazon.rabbit.platform.tasks.statemachine.runtime.StateMachineRuntime;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineRuntimeStore.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H&J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000eH&J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/runtimecontroller/StateMachineRuntimeStore;", "", "getStateMachineRuntime", "Lcom/amazon/rabbit/platform/tasks/statemachine/runtime/StateMachineRuntime;", "stateMachineId", "", "isStateMachineRunning", "", "addStateMachineRuntime", "", "stateMachineRuntime", "getAllStateMachines", "", "getAllStateMachineIds", "", "removeStateMachineRuntime", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineRuntimeStore {
    void addStateMachineRuntime(String stateMachineId, StateMachineRuntime stateMachineRuntime);

    Set<String> getAllStateMachineIds();

    List<StateMachineRuntime> getAllStateMachines();

    StateMachineRuntime getStateMachineRuntime(String stateMachineId);

    boolean isStateMachineRunning(String stateMachineId);

    void removeStateMachineRuntime(String stateMachineId);
}
