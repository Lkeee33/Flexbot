package com.amazon.rabbit.android.forwardnode.data;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnchorPointStateMachineInput.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/amazon/rabbit/android/forwardnode/data/AnchorPointStateMachineInput;", "", "models", "Lcom/google/gson/JsonElement;", "metadata", "Lcom/amazon/rabbit/android/forwardnode/data/StopExecutionStateMachineInputMetaData;", "isForwardNodeAnyMOTEnabled", "", "<init>", "(Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/android/forwardnode/data/StopExecutionStateMachineInputMetaData;Z)V", "getModels", "()Lcom/google/gson/JsonElement;", "getMetadata", "()Lcom/amazon/rabbit/android/forwardnode/data/StopExecutionStateMachineInputMetaData;", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitForwardNode-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AnchorPointStateMachineInput {
    private final boolean isForwardNodeAnyMOTEnabled;
    private final StopExecutionStateMachineInputMetaData metadata;
    private final JsonElement models;

    public AnchorPointStateMachineInput(JsonElement models, StopExecutionStateMachineInputMetaData metadata, boolean z2) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.models = models;
        this.metadata = metadata;
        this.isForwardNodeAnyMOTEnabled = z2;
    }

    public /* synthetic */ AnchorPointStateMachineInput(JsonElement jsonElement, StopExecutionStateMachineInputMetaData stopExecutionStateMachineInputMetaData, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(jsonElement, stopExecutionStateMachineInputMetaData, (i2 & 4) != 0 ? false : z2);
    }

    public static /* synthetic */ AnchorPointStateMachineInput copy$default(AnchorPointStateMachineInput anchorPointStateMachineInput, JsonElement jsonElement, StopExecutionStateMachineInputMetaData stopExecutionStateMachineInputMetaData, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jsonElement = anchorPointStateMachineInput.models;
        }
        if ((i2 & 2) != 0) {
            stopExecutionStateMachineInputMetaData = anchorPointStateMachineInput.metadata;
        }
        if ((i2 & 4) != 0) {
            z2 = anchorPointStateMachineInput.isForwardNodeAnyMOTEnabled;
        }
        return anchorPointStateMachineInput.copy(jsonElement, stopExecutionStateMachineInputMetaData, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JsonElement getModels() {
        return this.models;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StopExecutionStateMachineInputMetaData getMetadata() {
        return this.metadata;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsForwardNodeAnyMOTEnabled() {
        return this.isForwardNodeAnyMOTEnabled;
    }

    public final AnchorPointStateMachineInput copy(JsonElement models, StopExecutionStateMachineInputMetaData metadata, boolean isForwardNodeAnyMOTEnabled) {
        Intrinsics.checkNotNullParameter(models, "models");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        return new AnchorPointStateMachineInput(models, metadata, isForwardNodeAnyMOTEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnchorPointStateMachineInput)) {
            return false;
        }
        AnchorPointStateMachineInput anchorPointStateMachineInput = (AnchorPointStateMachineInput) other;
        return Intrinsics.areEqual(this.models, anchorPointStateMachineInput.models) && Intrinsics.areEqual(this.metadata, anchorPointStateMachineInput.metadata) && this.isForwardNodeAnyMOTEnabled == anchorPointStateMachineInput.isForwardNodeAnyMOTEnabled;
    }

    public final StopExecutionStateMachineInputMetaData getMetadata() {
        return this.metadata;
    }

    public final JsonElement getModels() {
        return this.models;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isForwardNodeAnyMOTEnabled) + ((this.metadata.hashCode() + (this.models.hashCode() * 31)) * 31);
    }

    public final boolean isForwardNodeAnyMOTEnabled() {
        return this.isForwardNodeAnyMOTEnabled;
    }

    public String toString() {
        JsonElement jsonElement = this.models;
        StopExecutionStateMachineInputMetaData stopExecutionStateMachineInputMetaData = this.metadata;
        boolean z2 = this.isForwardNodeAnyMOTEnabled;
        StringBuilder sb = new StringBuilder("AnchorPointStateMachineInput(models=");
        sb.append(jsonElement);
        sb.append(", metadata=");
        sb.append(stopExecutionStateMachineInputMetaData);
        sb.append(", isForwardNodeAnyMOTEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
