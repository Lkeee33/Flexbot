package com.amazon.rabbit.android.amxl.onroad.unifieddeliveryservices.servicesworkflowmanager;

import a.G$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.stops.StopKeysAndSubstopKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServicesWorkflowManagerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/amazon/rabbit/android/amxl/onroad/unifieddeliveryservices/servicesworkflowmanager/ServicesWorkflowManagerContract;", "", LaunchSecureDeliveryWorkflowStateMachineActivity.STOP_KEYS_EXTRA, "Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "wasteFormTriggerButton", "", "scannableId", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;Ljava/lang/String;Ljava/lang/String;)V", "getStopKeysAndSubstopKeys", "()Lcom/amazon/rabbit/android/onroad/core/stops/StopKeysAndSubstopKeys;", "getWasteFormTriggerButton", "()Ljava/lang/String;", "getScannableId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAMXLOnroad-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ServicesWorkflowManagerContract {
    private final String scannableId;
    private final StopKeysAndSubstopKeys stopKeysAndSubstopKeys;
    private final String wasteFormTriggerButton;

    public ServicesWorkflowManagerContract(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str, String str2) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        this.stopKeysAndSubstopKeys = stopKeysAndSubstopKeys;
        this.wasteFormTriggerButton = str;
        this.scannableId = str2;
    }

    public /* synthetic */ ServicesWorkflowManagerContract(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(stopKeysAndSubstopKeys, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ ServicesWorkflowManagerContract copy$default(ServicesWorkflowManagerContract servicesWorkflowManagerContract, StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            stopKeysAndSubstopKeys = servicesWorkflowManagerContract.stopKeysAndSubstopKeys;
        }
        if ((i2 & 2) != 0) {
            str = servicesWorkflowManagerContract.wasteFormTriggerButton;
        }
        if ((i2 & 4) != 0) {
            str2 = servicesWorkflowManagerContract.scannableId;
        }
        return servicesWorkflowManagerContract.copy(stopKeysAndSubstopKeys, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWasteFormTriggerButton() {
        return this.wasteFormTriggerButton;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    public final ServicesWorkflowManagerContract copy(StopKeysAndSubstopKeys stopKeysAndSubstopKeys, String wasteFormTriggerButton, String scannableId) {
        Intrinsics.checkNotNullParameter(stopKeysAndSubstopKeys, "stopKeysAndSubstopKeys");
        return new ServicesWorkflowManagerContract(stopKeysAndSubstopKeys, wasteFormTriggerButton, scannableId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServicesWorkflowManagerContract)) {
            return false;
        }
        ServicesWorkflowManagerContract servicesWorkflowManagerContract = (ServicesWorkflowManagerContract) other;
        return Intrinsics.areEqual(this.stopKeysAndSubstopKeys, servicesWorkflowManagerContract.stopKeysAndSubstopKeys) && Intrinsics.areEqual(this.wasteFormTriggerButton, servicesWorkflowManagerContract.wasteFormTriggerButton) && Intrinsics.areEqual(this.scannableId, servicesWorkflowManagerContract.scannableId);
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final StopKeysAndSubstopKeys getStopKeysAndSubstopKeys() {
        return this.stopKeysAndSubstopKeys;
    }

    public final String getWasteFormTriggerButton() {
        return this.wasteFormTriggerButton;
    }

    public int hashCode() {
        int iHashCode = this.stopKeysAndSubstopKeys.hashCode() * 31;
        String str = this.wasteFormTriggerButton;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.scannableId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StopKeysAndSubstopKeys stopKeysAndSubstopKeys = this.stopKeysAndSubstopKeys;
        String str = this.wasteFormTriggerButton;
        String str2 = this.scannableId;
        StringBuilder sb = new StringBuilder("ServicesWorkflowManagerContract(stopKeysAndSubstopKeys=");
        sb.append(stopKeysAndSubstopKeys);
        sb.append(", wasteFormTriggerButton=");
        sb.append(str);
        sb.append(", scannableId=");
        return G$$ExternalSyntheticOutline0.m(sb, str2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
