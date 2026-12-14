package com.amazon.rabbit.pickup.workflow.task;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.pickup.workflow.model.PickupExtension;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DetermineNextExtensionTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\nHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u0002`\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/task/DetermineNextExtensionInput;", "", "pickupWorkflowConfiguration", "", "", "Lcom/amazon/rabbit/pickup/workflow/model/PickupExtension;", "Lcom/amazon/rabbit/pickup/workflow/model/PickupWorkflowConfiguration;", "pickupContext", "Lcom/google/gson/JsonElement;", "currentExtension", "Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "<init>", "(Ljava/util/Map;Lcom/google/gson/JsonElement;Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;)V", "getPickupWorkflowConfiguration", "()Ljava/util/Map;", "getPickupContext", "()Lcom/google/gson/JsonElement;", "getCurrentExtension", "()Lcom/amazon/rabbit/pickup/workflow/task/ExtensionExecution;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DetermineNextExtensionInput {
    private final ExtensionExecution currentExtension;
    private final JsonElement pickupContext;

    @SerializedName("pickupConfiguration")
    private final Map<String, PickupExtension> pickupWorkflowConfiguration;

    public DetermineNextExtensionInput(Map<String, PickupExtension> pickupWorkflowConfiguration, JsonElement pickupContext, ExtensionExecution extensionExecution) {
        Intrinsics.checkNotNullParameter(pickupWorkflowConfiguration, "pickupWorkflowConfiguration");
        Intrinsics.checkNotNullParameter(pickupContext, "pickupContext");
        this.pickupWorkflowConfiguration = pickupWorkflowConfiguration;
        this.pickupContext = pickupContext;
        this.currentExtension = extensionExecution;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetermineNextExtensionInput copy$default(DetermineNextExtensionInput determineNextExtensionInput, Map map, JsonElement jsonElement, ExtensionExecution extensionExecution, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = determineNextExtensionInput.pickupWorkflowConfiguration;
        }
        if ((i2 & 2) != 0) {
            jsonElement = determineNextExtensionInput.pickupContext;
        }
        if ((i2 & 4) != 0) {
            extensionExecution = determineNextExtensionInput.currentExtension;
        }
        return determineNextExtensionInput.copy(map, jsonElement, extensionExecution);
    }

    public final Map<String, PickupExtension> component1() {
        return this.pickupWorkflowConfiguration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final JsonElement getPickupContext() {
        return this.pickupContext;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExtensionExecution getCurrentExtension() {
        return this.currentExtension;
    }

    public final DetermineNextExtensionInput copy(Map<String, PickupExtension> pickupWorkflowConfiguration, JsonElement pickupContext, ExtensionExecution currentExtension) {
        Intrinsics.checkNotNullParameter(pickupWorkflowConfiguration, "pickupWorkflowConfiguration");
        Intrinsics.checkNotNullParameter(pickupContext, "pickupContext");
        return new DetermineNextExtensionInput(pickupWorkflowConfiguration, pickupContext, currentExtension);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetermineNextExtensionInput)) {
            return false;
        }
        DetermineNextExtensionInput determineNextExtensionInput = (DetermineNextExtensionInput) other;
        return Intrinsics.areEqual(this.pickupWorkflowConfiguration, determineNextExtensionInput.pickupWorkflowConfiguration) && Intrinsics.areEqual(this.pickupContext, determineNextExtensionInput.pickupContext) && Intrinsics.areEqual(this.currentExtension, determineNextExtensionInput.currentExtension);
    }

    public final ExtensionExecution getCurrentExtension() {
        return this.currentExtension;
    }

    public final JsonElement getPickupContext() {
        return this.pickupContext;
    }

    public final Map<String, PickupExtension> getPickupWorkflowConfiguration() {
        return this.pickupWorkflowConfiguration;
    }

    public int hashCode() {
        int iHashCode = (this.pickupContext.hashCode() + (this.pickupWorkflowConfiguration.hashCode() * 31)) * 31;
        ExtensionExecution extensionExecution = this.currentExtension;
        return iHashCode + (extensionExecution == null ? 0 : extensionExecution.hashCode());
    }

    public String toString() {
        return "DetermineNextExtensionInput(pickupWorkflowConfiguration=" + this.pickupWorkflowConfiguration + ", pickupContext=" + this.pickupContext + ", currentExtension=" + this.currentExtension + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
