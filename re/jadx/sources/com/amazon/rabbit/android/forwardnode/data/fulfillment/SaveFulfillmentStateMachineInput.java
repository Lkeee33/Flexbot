package com.amazon.rabbit.android.forwardnode.data.fulfillment;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaveFulfillmentStateMachineInput.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/fulfillment/SaveFulfillmentStateMachineInput;", "", "fulfillmentIds", "", "", "fulfillmentUpdatesMap", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/util/List;Lcom/google/gson/JsonElement;)V", "getFulfillmentIds", "()Ljava/util/List;", "getFulfillmentUpdatesMap", "()Lcom/google/gson/JsonElement;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SaveFulfillmentStateMachineInput {
    private final List<String> fulfillmentIds;
    private final JsonElement fulfillmentUpdatesMap;

    public SaveFulfillmentStateMachineInput(List<String> fulfillmentIds, JsonElement fulfillmentUpdatesMap) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(fulfillmentUpdatesMap, "fulfillmentUpdatesMap");
        this.fulfillmentIds = fulfillmentIds;
        this.fulfillmentUpdatesMap = fulfillmentUpdatesMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SaveFulfillmentStateMachineInput copy$default(SaveFulfillmentStateMachineInput saveFulfillmentStateMachineInput, List list, JsonElement jsonElement, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = saveFulfillmentStateMachineInput.fulfillmentIds;
        }
        if ((i2 & 2) != 0) {
            jsonElement = saveFulfillmentStateMachineInput.fulfillmentUpdatesMap;
        }
        return saveFulfillmentStateMachineInput.copy(list, jsonElement);
    }

    public final List<String> component1() {
        return this.fulfillmentIds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getFulfillmentUpdatesMap() {
        return this.fulfillmentUpdatesMap;
    }

    public final SaveFulfillmentStateMachineInput copy(List<String> fulfillmentIds, JsonElement fulfillmentUpdatesMap) {
        Intrinsics.checkNotNullParameter(fulfillmentIds, "fulfillmentIds");
        Intrinsics.checkNotNullParameter(fulfillmentUpdatesMap, "fulfillmentUpdatesMap");
        return new SaveFulfillmentStateMachineInput(fulfillmentIds, fulfillmentUpdatesMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveFulfillmentStateMachineInput)) {
            return false;
        }
        SaveFulfillmentStateMachineInput saveFulfillmentStateMachineInput = (SaveFulfillmentStateMachineInput) other;
        return Intrinsics.areEqual(this.fulfillmentIds, saveFulfillmentStateMachineInput.fulfillmentIds) && Intrinsics.areEqual(this.fulfillmentUpdatesMap, saveFulfillmentStateMachineInput.fulfillmentUpdatesMap);
    }

    public final List<String> getFulfillmentIds() {
        return this.fulfillmentIds;
    }

    public final JsonElement getFulfillmentUpdatesMap() {
        return this.fulfillmentUpdatesMap;
    }

    public int hashCode() {
        return this.fulfillmentUpdatesMap.hashCode() + (this.fulfillmentIds.hashCode() * 31);
    }

    public String toString() {
        return "SaveFulfillmentStateMachineInput(fulfillmentIds=" + this.fulfillmentIds + ", fulfillmentUpdatesMap=" + this.fulfillmentUpdatesMap + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
