package com.amazon.rabbit.platform.tasks.statemachine.runtimecontroller;

import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import com.google.gson.JsonObject;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateMachineCoordinatorInternal.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/amazon/rabbit/platform/tasks/statemachine/runtimecontroller/StateMachineCoordinator;", "", "createNewStateMachine", "Lcom/amazon/rabbit/platform/tasks/statemachine/runtimecontroller/StateMachineInfo;", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_INPUT, "Lcom/google/gson/JsonObject;", "intrinsicId", "launchId", "verifyStateMachineCanBeLaunched", "", "stateMachineInfo", "RabbitPlatformInternal-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface StateMachineCoordinator {

    /* JADX INFO: compiled from: StateMachineCoordinatorInternal.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ StateMachineInfo createNewStateMachine$default(StateMachineCoordinator stateMachineCoordinator, String str, JsonObject jsonObject, String str2, String str3, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNewStateMachine");
        }
        if ((i2 & 2) != 0) {
            jsonObject = new JsonObject();
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            str3 = AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m("toString(...)");
        }
        return stateMachineCoordinator.createNewStateMachine(str, jsonObject, str2, str3);
    }

    StateMachineInfo createNewStateMachine(String stateMachineName, JsonObject stateMachineInput, String intrinsicId, String launchId);

    void verifyStateMachineCanBeLaunched(StateMachineInfo stateMachineInfo);
}
