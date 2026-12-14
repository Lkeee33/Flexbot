package com.amazon.rabbit.android.communication.brics.selectmessage;

import a.D$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.LaunchSecureDeliveryWorkflowStateMachineActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectMessageContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003JA\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/amazon/rabbit/android/communication/brics/selectmessage/SelectMessageByPassInfo;", "", "customerPhoneNumber", "", "customerCountryCode", ExecutionEventDaoConstants.COLUMN_CUSTOMER_DIRECTED_ID, "addressId", LaunchSecureDeliveryWorkflowStateMachineActivity.TR_IDS_EXTRA, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCustomerPhoneNumber", "()Ljava/lang/String;", "getCustomerCountryCode", "getCustomerDirectedId", "getAddressId", "getTrIds", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitCommunication-android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SelectMessageByPassInfo {
    private final String addressId;
    private final String customerCountryCode;
    private final String customerDirectedId;
    private final String customerPhoneNumber;
    private final List<String> trIds;

    public SelectMessageByPassInfo(String customerPhoneNumber, String customerCountryCode, String customerDirectedId, String addressId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(customerPhoneNumber, "customerPhoneNumber");
        Intrinsics.checkNotNullParameter(customerCountryCode, "customerCountryCode");
        Intrinsics.checkNotNullParameter(customerDirectedId, "customerDirectedId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        this.customerPhoneNumber = customerPhoneNumber;
        this.customerCountryCode = customerCountryCode;
        this.customerDirectedId = customerDirectedId;
        this.addressId = addressId;
        this.trIds = trIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectMessageByPassInfo copy$default(SelectMessageByPassInfo selectMessageByPassInfo, String str, String str2, String str3, String str4, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = selectMessageByPassInfo.customerPhoneNumber;
        }
        if ((i2 & 2) != 0) {
            str2 = selectMessageByPassInfo.customerCountryCode;
        }
        if ((i2 & 4) != 0) {
            str3 = selectMessageByPassInfo.customerDirectedId;
        }
        if ((i2 & 8) != 0) {
            str4 = selectMessageByPassInfo.addressId;
        }
        if ((i2 & 16) != 0) {
            list = selectMessageByPassInfo.trIds;
        }
        List list2 = list;
        String str5 = str3;
        return selectMessageByPassInfo.copy(str, str2, str5, str4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCustomerPhoneNumber() {
        return this.customerPhoneNumber;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCustomerCountryCode() {
        return this.customerCountryCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCustomerDirectedId() {
        return this.customerDirectedId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component5() {
        return this.trIds;
    }

    public final SelectMessageByPassInfo copy(String customerPhoneNumber, String customerCountryCode, String customerDirectedId, String addressId, List<String> trIds) {
        Intrinsics.checkNotNullParameter(customerPhoneNumber, "customerPhoneNumber");
        Intrinsics.checkNotNullParameter(customerCountryCode, "customerCountryCode");
        Intrinsics.checkNotNullParameter(customerDirectedId, "customerDirectedId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(trIds, "trIds");
        return new SelectMessageByPassInfo(customerPhoneNumber, customerCountryCode, customerDirectedId, addressId, trIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectMessageByPassInfo)) {
            return false;
        }
        SelectMessageByPassInfo selectMessageByPassInfo = (SelectMessageByPassInfo) other;
        return Intrinsics.areEqual(this.customerPhoneNumber, selectMessageByPassInfo.customerPhoneNumber) && Intrinsics.areEqual(this.customerCountryCode, selectMessageByPassInfo.customerCountryCode) && Intrinsics.areEqual(this.customerDirectedId, selectMessageByPassInfo.customerDirectedId) && Intrinsics.areEqual(this.addressId, selectMessageByPassInfo.addressId) && Intrinsics.areEqual(this.trIds, selectMessageByPassInfo.trIds);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getCustomerCountryCode() {
        return this.customerCountryCode;
    }

    public final String getCustomerDirectedId() {
        return this.customerDirectedId;
    }

    public final String getCustomerPhoneNumber() {
        return this.customerPhoneNumber;
    }

    public final List<String> getTrIds() {
        return this.trIds;
    }

    public int hashCode() {
        return this.trIds.hashCode() + c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.customerPhoneNumber.hashCode() * 31, 31, this.customerCountryCode), 31, this.customerDirectedId), 31, this.addressId);
    }

    public String toString() {
        String str = this.customerPhoneNumber;
        String str2 = this.customerCountryCode;
        String str3 = this.customerDirectedId;
        String str4 = this.addressId;
        List<String> list = this.trIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SelectMessageByPassInfo(customerPhoneNumber=", str, ", customerCountryCode=", str2, ", customerDirectedId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", addressId=", str4, ", trIds=");
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
