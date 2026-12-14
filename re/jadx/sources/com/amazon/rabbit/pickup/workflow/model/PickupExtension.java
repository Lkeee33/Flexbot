package com.amazon.rabbit.pickup.workflow.model;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.video.internal.config.AudioConfigUtil$$ExternalSyntheticOutline1;
import com.amazon.rabbit.android.guidance.DriverGuidanceExecutorFragmentKt;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.gson.JsonElement;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickupExtension.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J5\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/pickup/workflow/model/PickupExtension;", "", DriverGuidanceExecutorFragmentKt.STATE_MACHINE_NAME, "", "sequenceNumber", "", "predicate", "Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicate;", "config", "Lcom/google/gson/JsonElement;", "<init>", "(Ljava/lang/String;ILcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicate;Lcom/google/gson/JsonElement;)V", "getStateMachineName", "()Ljava/lang/String;", "getSequenceNumber", "()I", "getPredicate", "()Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicate;", "setPredicate", "(Lcom/amazon/rabbit/pickup/workflow/model/ExtensionPredicate;)V", "getConfig", "()Lcom/google/gson/JsonElement;", "setConfig", "(Lcom/google/gson/JsonElement;)V", "type", "Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;", "getType", "()Lcom/amazon/rabbit/pickup/workflow/model/PickupExtensionType;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "RabbitPickup-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PickupExtension {
    private JsonElement config;
    private ExtensionPredicate predicate;
    private final int sequenceNumber;
    private final String stateMachineName;

    public PickupExtension(String stateMachineName, int i2, ExtensionPredicate extensionPredicate, JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        this.stateMachineName = stateMachineName;
        this.sequenceNumber = i2;
        this.predicate = extensionPredicate;
        this.config = jsonElement;
    }

    public /* synthetic */ PickupExtension(String str, int i2, ExtensionPredicate extensionPredicate, JsonElement jsonElement, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, extensionPredicate, (i3 & 8) != 0 ? null : jsonElement);
    }

    public static /* synthetic */ PickupExtension copy$default(PickupExtension pickupExtension, String str, int i2, ExtensionPredicate extensionPredicate, JsonElement jsonElement, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = pickupExtension.stateMachineName;
        }
        if ((i3 & 2) != 0) {
            i2 = pickupExtension.sequenceNumber;
        }
        if ((i3 & 4) != 0) {
            extensionPredicate = pickupExtension.predicate;
        }
        if ((i3 & 8) != 0) {
            jsonElement = pickupExtension.config;
        }
        return pickupExtension.copy(str, i2, extensionPredicate, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ExtensionPredicate getPredicate() {
        return this.predicate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final JsonElement getConfig() {
        return this.config;
    }

    public final PickupExtension copy(String stateMachineName, int sequenceNumber, ExtensionPredicate predicate, JsonElement config) {
        Intrinsics.checkNotNullParameter(stateMachineName, "stateMachineName");
        return new PickupExtension(stateMachineName, sequenceNumber, predicate, config);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupExtension)) {
            return false;
        }
        PickupExtension pickupExtension = (PickupExtension) other;
        return Intrinsics.areEqual(this.stateMachineName, pickupExtension.stateMachineName) && this.sequenceNumber == pickupExtension.sequenceNumber && Intrinsics.areEqual(this.predicate, pickupExtension.predicate) && Intrinsics.areEqual(this.config, pickupExtension.config);
    }

    public final JsonElement getConfig() {
        return this.config;
    }

    public final ExtensionPredicate getPredicate() {
        return this.predicate;
    }

    public final int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final String getStateMachineName() {
        return this.stateMachineName;
    }

    public final PickupExtensionType getType() {
        PickupExtensionType next;
        Iterator<PickupExtensionType> it = PickupExtensionType.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(PickupExtensionKt.getStateMachineName(next), this.stateMachineName)) {
                return next;
            }
        }
        next = null;
        return next;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.sequenceNumber, this.stateMachineName.hashCode() * 31, 31);
        ExtensionPredicate extensionPredicate = this.predicate;
        int iHashCode = (iM + (extensionPredicate == null ? 0 : extensionPredicate.hashCode())) * 31;
        JsonElement jsonElement = this.config;
        return iHashCode + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final void setConfig(JsonElement jsonElement) {
        this.config = jsonElement;
    }

    public final void setPredicate(ExtensionPredicate extensionPredicate) {
        this.predicate = extensionPredicate;
    }

    public String toString() {
        String str = this.stateMachineName;
        int i2 = this.sequenceNumber;
        ExtensionPredicate extensionPredicate = this.predicate;
        JsonElement jsonElement = this.config;
        StringBuilder sbM = AudioConfigUtil$$ExternalSyntheticOutline1.m(i2, "PickupExtension(stateMachineName=", str, ", sequenceNumber=", ", predicate=");
        sbM.append(extensionPredicate);
        sbM.append(", config=");
        sbM.append(jsonElement);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
