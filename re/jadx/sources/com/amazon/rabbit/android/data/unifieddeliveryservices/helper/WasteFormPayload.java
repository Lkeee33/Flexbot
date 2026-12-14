package com.amazon.rabbit.android.data.unifieddeliveryservices.helper;

import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.doorstepservices.tasks.FetchOTPStateMachineInfoTask;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransportationWasteFormDocumentConverterHelper.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/WasteFormPayload;", "", "requestId", "", FetchOTPStateMachineInfoTask.CONTRACT_ID_KEY, "requestType", "requestBody", "Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/WasteRequestBody;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/WasteRequestBody;)V", "getRequestId", "()Ljava/lang/String;", "getContractId", "getRequestType", "getRequestBody", "()Lcom/amazon/rabbit/android/data/unifieddeliveryservices/helper/WasteRequestBody;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidFramework_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class WasteFormPayload {
    private final String contractId;
    private final WasteRequestBody requestBody;
    private final String requestId;
    private final String requestType;

    public WasteFormPayload(String requestId, String contractId, String requestType, WasteRequestBody requestBody) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(contractId, "contractId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.requestId = requestId;
        this.contractId = contractId;
        this.requestType = requestType;
        this.requestBody = requestBody;
    }

    public /* synthetic */ WasteFormPayload(String str, String str2, String str3, WasteRequestBody wasteRequestBody, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? "EWASTE_FORM_SUBMITTED" : str3, wasteRequestBody);
    }

    public static /* synthetic */ WasteFormPayload copy$default(WasteFormPayload wasteFormPayload, String str, String str2, String str3, WasteRequestBody wasteRequestBody, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wasteFormPayload.requestId;
        }
        if ((i2 & 2) != 0) {
            str2 = wasteFormPayload.contractId;
        }
        if ((i2 & 4) != 0) {
            str3 = wasteFormPayload.requestType;
        }
        if ((i2 & 8) != 0) {
            wasteRequestBody = wasteFormPayload.requestBody;
        }
        return wasteFormPayload.copy(str, str2, str3, wasteRequestBody);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContractId() {
        return this.contractId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRequestType() {
        return this.requestType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final WasteRequestBody getRequestBody() {
        return this.requestBody;
    }

    public final WasteFormPayload copy(String requestId, String contractId, String requestType, WasteRequestBody requestBody) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(contractId, "contractId");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        return new WasteFormPayload(requestId, contractId, requestType, requestBody);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WasteFormPayload)) {
            return false;
        }
        WasteFormPayload wasteFormPayload = (WasteFormPayload) other;
        return Intrinsics.areEqual(this.requestId, wasteFormPayload.requestId) && Intrinsics.areEqual(this.contractId, wasteFormPayload.contractId) && Intrinsics.areEqual(this.requestType, wasteFormPayload.requestType) && Intrinsics.areEqual(this.requestBody, wasteFormPayload.requestBody);
    }

    public final String getContractId() {
        return this.contractId;
    }

    public final WasteRequestBody getRequestBody() {
        return this.requestBody;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRequestType() {
        return this.requestType;
    }

    public int hashCode() {
        return c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.requestId.hashCode() * 31, 31, this.contractId), 31, this.requestType) + this.requestBody.hashCode();
    }

    public String toString() {
        String str = this.requestId;
        String str2 = this.contractId;
        String str3 = this.requestType;
        WasteRequestBody wasteRequestBody = this.requestBody;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("WasteFormPayload(requestId=", str, ", contractId=", str2, ", requestType=");
        sbM.append(str3);
        sbM.append(", requestBody=");
        sbM.append(wasteRequestBody);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
