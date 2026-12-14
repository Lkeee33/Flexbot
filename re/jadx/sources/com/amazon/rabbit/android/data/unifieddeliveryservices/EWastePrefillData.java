package com.amazon.rabbit.android.data.unifieddeliveryservices;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EWastePrefillData.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/EWastePrefillData;", "", "referenceId", "", "deliveryServiceProviderDetails", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryServiceProviderPrefillDetails;", "deliveryStationDetails", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationPrefillDetails;", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryServiceProviderPrefillDetails;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationPrefillDetails;)V", "getReferenceId", "()Ljava/lang/String;", "getDeliveryServiceProviderDetails", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryServiceProviderPrefillDetails;", "getDeliveryStationDetails", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/DeliveryStationPrefillDetails;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "public_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EWastePrefillData {
    private final DeliveryServiceProviderPrefillDetails deliveryServiceProviderDetails;
    private final DeliveryStationPrefillDetails deliveryStationDetails;
    private final String referenceId;

    public EWastePrefillData(String referenceId, DeliveryServiceProviderPrefillDetails deliveryServiceProviderPrefillDetails, DeliveryStationPrefillDetails deliveryStationPrefillDetails) {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        this.referenceId = referenceId;
        this.deliveryServiceProviderDetails = deliveryServiceProviderPrefillDetails;
        this.deliveryStationDetails = deliveryStationPrefillDetails;
    }

    public /* synthetic */ EWastePrefillData(String str, DeliveryServiceProviderPrefillDetails deliveryServiceProviderPrefillDetails, DeliveryStationPrefillDetails deliveryStationPrefillDetails, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : deliveryServiceProviderPrefillDetails, (i2 & 4) != 0 ? null : deliveryStationPrefillDetails);
    }

    public static /* synthetic */ EWastePrefillData copy$default(EWastePrefillData eWastePrefillData, String str, DeliveryServiceProviderPrefillDetails deliveryServiceProviderPrefillDetails, DeliveryStationPrefillDetails deliveryStationPrefillDetails, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = eWastePrefillData.referenceId;
        }
        if ((i2 & 2) != 0) {
            deliveryServiceProviderPrefillDetails = eWastePrefillData.deliveryServiceProviderDetails;
        }
        if ((i2 & 4) != 0) {
            deliveryStationPrefillDetails = eWastePrefillData.deliveryStationDetails;
        }
        return eWastePrefillData.copy(str, deliveryServiceProviderPrefillDetails, deliveryStationPrefillDetails);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceId() {
        return this.referenceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DeliveryServiceProviderPrefillDetails getDeliveryServiceProviderDetails() {
        return this.deliveryServiceProviderDetails;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DeliveryStationPrefillDetails getDeliveryStationDetails() {
        return this.deliveryStationDetails;
    }

    public final EWastePrefillData copy(String referenceId, DeliveryServiceProviderPrefillDetails deliveryServiceProviderDetails, DeliveryStationPrefillDetails deliveryStationDetails) {
        Intrinsics.checkNotNullParameter(referenceId, "referenceId");
        return new EWastePrefillData(referenceId, deliveryServiceProviderDetails, deliveryStationDetails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EWastePrefillData)) {
            return false;
        }
        EWastePrefillData eWastePrefillData = (EWastePrefillData) other;
        return Intrinsics.areEqual(this.referenceId, eWastePrefillData.referenceId) && Intrinsics.areEqual(this.deliveryServiceProviderDetails, eWastePrefillData.deliveryServiceProviderDetails) && Intrinsics.areEqual(this.deliveryStationDetails, eWastePrefillData.deliveryStationDetails);
    }

    public final DeliveryServiceProviderPrefillDetails getDeliveryServiceProviderDetails() {
        return this.deliveryServiceProviderDetails;
    }

    public final DeliveryStationPrefillDetails getDeliveryStationDetails() {
        return this.deliveryStationDetails;
    }

    public final String getReferenceId() {
        return this.referenceId;
    }

    public int hashCode() {
        int iHashCode = this.referenceId.hashCode() * 31;
        DeliveryServiceProviderPrefillDetails deliveryServiceProviderPrefillDetails = this.deliveryServiceProviderDetails;
        int iHashCode2 = (iHashCode + (deliveryServiceProviderPrefillDetails == null ? 0 : deliveryServiceProviderPrefillDetails.hashCode())) * 31;
        DeliveryStationPrefillDetails deliveryStationPrefillDetails = this.deliveryStationDetails;
        return iHashCode2 + (deliveryStationPrefillDetails != null ? deliveryStationPrefillDetails.hashCode() : 0);
    }

    public String toString() {
        return "EWastePrefillData(referenceId=" + this.referenceId + ", deliveryServiceProviderDetails=" + this.deliveryServiceProviderDetails + ", deliveryStationDetails=" + this.deliveryStationDetails + CrashDetailKeys.CLOSED_PARENTHESIS;
    }
}
