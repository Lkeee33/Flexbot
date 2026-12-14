package com.amazon.rabbit.pickup.statemachine;

import androidx.room.RoomMasterTable$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PickupStateMachineException.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/amazon/rabbit/pickup/statemachine/PickupStateMachineDependencyException;", "Lcom/amazon/rabbit/pickup/statemachine/PickupStateMachineException;", "name", "", "<init>", "(Ljava/lang/String;)V", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PickupStateMachineDependencyException extends PickupStateMachineException {
    public PickupStateMachineDependencyException(String str) {
        super(RoomMasterTable$$ExternalSyntheticOutline0.m(str, "name", "Dependency ", str, " failed"));
    }
}
