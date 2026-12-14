package com.amazon.rabbit.doorstepservices.android.data.otp.ondemandotp.model;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnDemandOtpGenerationRequest.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/OnDemandOtpGenerationRequest;", "", "customerAddressId", "", "directedCustomerId", "useCase", "transporterMarketplaceId", "shipmentDataList", "", "Lcom/amazon/rabbit/doorstepservices/android/data/otp/ondemandotp/model/ShipmentData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCustomerAddressId", "()Ljava/lang/String;", "getDirectedCustomerId", "getUseCase", "getTransporterMarketplaceId", "getShipmentDataList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OnDemandOtpGenerationRequest {
    private final String customerAddressId;
    private final String directedCustomerId;
    private final List<ShipmentData> shipmentDataList;
    private final String transporterMarketplaceId;
    private final String useCase;

    public OnDemandOtpGenerationRequest(String customerAddressId, String str, String useCase, String transporterMarketplaceId, List<ShipmentData> shipmentDataList) {
        Intrinsics.checkNotNullParameter(customerAddressId, "customerAddressId");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(transporterMarketplaceId, "transporterMarketplaceId");
        Intrinsics.checkNotNullParameter(shipmentDataList, "shipmentDataList");
        this.customerAddressId = customerAddressId;
        this.directedCustomerId = str;
        this.useCase = useCase;
        this.transporterMarketplaceId = transporterMarketplaceId;
        this.shipmentDataList = shipmentDataList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OnDemandOtpGenerationRequest copy$default(OnDemandOtpGenerationRequest onDemandOtpGenerationRequest, String str, String str2, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = onDemandOtpGenerationRequest.customerAddressId;
        }
        if ((i2 & 2) != 0) {
            str2 = onDemandOtpGenerationRequest.directedCustomerId;
        }
        if ((i2 & 4) != 0) {
            str3 = onDemandOtpGenerationRequest.useCase;
        }
        if ((i2 & 8) != 0) {
            str4 = onDemandOtpGenerationRequest.transporterMarketplaceId;
        }
        if ((i2 & 16) != 0) {
            list = onDemandOtpGenerationRequest.shipmentDataList;
        }
        List list2 = list;
        String str5 = str3;
        return onDemandOtpGenerationRequest.copy(str, str2, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCustomerAddressId() {
        return this.customerAddressId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDirectedCustomerId() {
        return this.directedCustomerId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUseCase() {
        return this.useCase;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTransporterMarketplaceId() {
        return this.transporterMarketplaceId;
    }

    public final List<ShipmentData> component5() {
        return this.shipmentDataList;
    }

    public final OnDemandOtpGenerationRequest copy(String customerAddressId, String directedCustomerId, String useCase, String transporterMarketplaceId, List<ShipmentData> shipmentDataList) {
        Intrinsics.checkNotNullParameter(customerAddressId, "customerAddressId");
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(transporterMarketplaceId, "transporterMarketplaceId");
        Intrinsics.checkNotNullParameter(shipmentDataList, "shipmentDataList");
        return new OnDemandOtpGenerationRequest(customerAddressId, directedCustomerId, useCase, transporterMarketplaceId, shipmentDataList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnDemandOtpGenerationRequest)) {
            return false;
        }
        OnDemandOtpGenerationRequest onDemandOtpGenerationRequest = (OnDemandOtpGenerationRequest) other;
        return Intrinsics.areEqual(this.customerAddressId, onDemandOtpGenerationRequest.customerAddressId) && Intrinsics.areEqual(this.directedCustomerId, onDemandOtpGenerationRequest.directedCustomerId) && Intrinsics.areEqual(this.useCase, onDemandOtpGenerationRequest.useCase) && Intrinsics.areEqual(this.transporterMarketplaceId, onDemandOtpGenerationRequest.transporterMarketplaceId) && Intrinsics.areEqual(this.shipmentDataList, onDemandOtpGenerationRequest.shipmentDataList);
    }

    public final String getCustomerAddressId() {
        return this.customerAddressId;
    }

    public final String getDirectedCustomerId() {
        return this.directedCustomerId;
    }

    public final List<ShipmentData> getShipmentDataList() {
        return this.shipmentDataList;
    }

    public final String getTransporterMarketplaceId() {
        return this.transporterMarketplaceId;
    }

    public final String getUseCase() {
        return this.useCase;
    }

    public int hashCode() {
        int iHashCode = this.customerAddressId.hashCode() * 31;
        String str = this.directedCustomerId;
        return this.shipmentDataList.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.useCase), 31, this.transporterMarketplaceId);
    }

    public String toString() {
        String str = this.customerAddressId;
        String str2 = this.directedCustomerId;
        String str3 = this.useCase;
        String str4 = this.transporterMarketplaceId;
        List<ShipmentData> list = this.shipmentDataList;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("OnDemandOtpGenerationRequest(customerAddressId=", str, ", directedCustomerId=", str2, ", useCase=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", transporterMarketplaceId=", str4, ", shipmentDataList=");
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
