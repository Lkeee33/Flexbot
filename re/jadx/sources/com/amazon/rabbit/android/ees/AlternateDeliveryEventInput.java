package com.amazon.rabbit.android.ees;

import a.B$$ExternalSyntheticOutline0;
import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import com.amazon.rabbit.android.presentation.reason.FallbackReasonCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EESEventModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JK\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006&"}, d2 = {"Lcom/amazon/rabbit/android/ees/AlternateDeliveryEventInput;", "Lcom/amazon/rabbit/android/ees/EESEventModel;", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "Lcom/amazon/rabbit/android/ees/AlternativeDeliveryEventName;", "addressId", "", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "reason", "Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "deliveryMethod", "fallbackDeliveryType", "<init>", "(Lcom/amazon/rabbit/android/ees/AlternativeDeliveryEventName;Ljava/lang/String;Ljava/util/List;Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;Ljava/lang/String;Ljava/lang/String;)V", "getEventName", "()Lcom/amazon/rabbit/android/ees/AlternativeDeliveryEventName;", "getAddressId", "()Ljava/lang/String;", "getTrIds", "()Ljava/util/List;", "getReason", "()Lcom/amazon/rabbit/android/presentation/reason/FallbackReasonCode;", "getDeliveryMethod", "getFallbackDeliveryType", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "RabbitExecutionEventsService-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AlternateDeliveryEventInput implements EESEventModel {
    private final String addressId;
    private final String deliveryMethod;
    private final AlternativeDeliveryEventName eventName;
    private final String fallbackDeliveryType;
    private final FallbackReasonCode reason;
    private final List<String> trIds;

    public AlternateDeliveryEventInput(AlternativeDeliveryEventName eventName, String addressId, List<String> trIds, FallbackReasonCode reason, String deliveryMethod, String fallbackDeliveryType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(fallbackDeliveryType, "fallbackDeliveryType");
        this.eventName = eventName;
        this.addressId = addressId;
        this.trIds = trIds;
        this.reason = reason;
        this.deliveryMethod = deliveryMethod;
        this.fallbackDeliveryType = fallbackDeliveryType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AlternateDeliveryEventInput copy$default(AlternateDeliveryEventInput alternateDeliveryEventInput, AlternativeDeliveryEventName alternativeDeliveryEventName, String str, List list, FallbackReasonCode fallbackReasonCode, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            alternativeDeliveryEventName = alternateDeliveryEventInput.eventName;
        }
        if ((i2 & 2) != 0) {
            str = alternateDeliveryEventInput.addressId;
        }
        if ((i2 & 4) != 0) {
            list = alternateDeliveryEventInput.trIds;
        }
        if ((i2 & 8) != 0) {
            fallbackReasonCode = alternateDeliveryEventInput.reason;
        }
        if ((i2 & 16) != 0) {
            str2 = alternateDeliveryEventInput.deliveryMethod;
        }
        if ((i2 & 32) != 0) {
            str3 = alternateDeliveryEventInput.fallbackDeliveryType;
        }
        String str4 = str2;
        String str5 = str3;
        return alternateDeliveryEventInput.copy(alternativeDeliveryEventName, str, list, fallbackReasonCode, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AlternativeDeliveryEventName getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component3() {
        return this.trIds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FallbackReasonCode getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFallbackDeliveryType() {
        return this.fallbackDeliveryType;
    }

    public final AlternateDeliveryEventInput copy(AlternativeDeliveryEventName eventName, String addressId, List<String> trIds, FallbackReasonCode reason, String deliveryMethod, String fallbackDeliveryType) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(deliveryMethod, "deliveryMethod");
        Intrinsics.checkNotNullParameter(fallbackDeliveryType, "fallbackDeliveryType");
        return new AlternateDeliveryEventInput(eventName, addressId, trIds, reason, deliveryMethod, fallbackDeliveryType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlternateDeliveryEventInput)) {
            return false;
        }
        AlternateDeliveryEventInput alternateDeliveryEventInput = (AlternateDeliveryEventInput) other;
        return this.eventName == alternateDeliveryEventInput.eventName && Intrinsics.areEqual(this.addressId, alternateDeliveryEventInput.addressId) && Intrinsics.areEqual(this.trIds, alternateDeliveryEventInput.trIds) && this.reason == alternateDeliveryEventInput.reason && Intrinsics.areEqual(this.deliveryMethod, alternateDeliveryEventInput.deliveryMethod) && Intrinsics.areEqual(this.fallbackDeliveryType, alternateDeliveryEventInput.fallbackDeliveryType);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getDeliveryMethod() {
        return this.deliveryMethod;
    }

    public final AlternativeDeliveryEventName getEventName() {
        return this.eventName;
    }

    public final String getFallbackDeliveryType() {
        return this.fallbackDeliveryType;
    }

    public final FallbackReasonCode getReason() {
        return this.reason;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        return this.fallbackDeliveryType.hashCode() + c$$ExternalSyntheticOutline0.m((this.reason.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.eventName.hashCode() * 31, 31, this.addressId), 31, this.trIds)) * 31, 31, this.deliveryMethod);
    }

    public String toString() {
        AlternativeDeliveryEventName alternativeDeliveryEventName = this.eventName;
        String str = this.addressId;
        List<String> list = this.trIds;
        FallbackReasonCode fallbackReasonCode = this.reason;
        String str2 = this.deliveryMethod;
        String str3 = this.fallbackDeliveryType;
        StringBuilder sb = new StringBuilder("AlternateDeliveryEventInput(eventName=");
        sb.append(alternativeDeliveryEventName);
        sb.append(", addressId=");
        sb.append(str);
        sb.append(", trIds=");
        sb.append(list);
        sb.append(", reason=");
        sb.append(fallbackReasonCode);
        sb.append(", deliveryMethod=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", fallbackDeliveryType=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
