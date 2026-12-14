package com.amazon.rabbit.doorstepservices.metrics.otp;

import a.C0742g$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.onetimepassword.OTPStateMachineConstants;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OTPTimedMetricContract.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jc\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/metrics/otp/OTPTimedMetricContract;", "", "action", "Lcom/amazon/rabbit/doorstepservices/metrics/otp/MetricAction;", ExecutionEventDaoConstants.COLUMN_EVENT_NAME, "", "workflowType", OTPStateMachineConstants.TR_ID, "stopId", "scannableId", "addressId", "status", "<init>", "(Lcom/amazon/rabbit/doorstepservices/metrics/otp/MetricAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAction", "()Lcom/amazon/rabbit/doorstepservices/metrics/otp/MetricAction;", "getEventName", "()Ljava/lang/String;", "getWorkflowType", "getTrIdList", "getStopId", "getScannableId", "getAddressId", "getStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OTPTimedMetricContract {
    private final MetricAction action;
    private final String addressId;
    private final String eventName;
    private final String scannableId;
    private final String status;
    private final String stopId;
    private final String trIdList;
    private final String workflowType;

    public OTPTimedMetricContract(MetricAction action, String eventName, String workflowType, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        this.action = action;
        this.eventName = eventName;
        this.workflowType = workflowType;
        this.trIdList = str;
        this.stopId = str2;
        this.scannableId = str3;
        this.addressId = str4;
        this.status = str5;
    }

    public static /* synthetic */ OTPTimedMetricContract copy$default(OTPTimedMetricContract oTPTimedMetricContract, MetricAction metricAction, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            metricAction = oTPTimedMetricContract.action;
        }
        if ((i2 & 2) != 0) {
            str = oTPTimedMetricContract.eventName;
        }
        if ((i2 & 4) != 0) {
            str2 = oTPTimedMetricContract.workflowType;
        }
        if ((i2 & 8) != 0) {
            str3 = oTPTimedMetricContract.trIdList;
        }
        if ((i2 & 16) != 0) {
            str4 = oTPTimedMetricContract.stopId;
        }
        if ((i2 & 32) != 0) {
            str5 = oTPTimedMetricContract.scannableId;
        }
        if ((i2 & 64) != 0) {
            str6 = oTPTimedMetricContract.addressId;
        }
        if ((i2 & 128) != 0) {
            str7 = oTPTimedMetricContract.status;
        }
        String str8 = str6;
        String str9 = str7;
        String str10 = str4;
        String str11 = str5;
        return oTPTimedMetricContract.copy(metricAction, str, str2, str3, str10, str11, str8, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MetricAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrIdList() {
        return this.trIdList;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScannableId() {
        return this.scannableId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final OTPTimedMetricContract copy(MetricAction action, String eventName, String workflowType, String trIdList, String stopId, String scannableId, String addressId, String status) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(workflowType, "workflowType");
        return new OTPTimedMetricContract(action, eventName, workflowType, trIdList, stopId, scannableId, addressId, status);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OTPTimedMetricContract)) {
            return false;
        }
        OTPTimedMetricContract oTPTimedMetricContract = (OTPTimedMetricContract) other;
        return this.action == oTPTimedMetricContract.action && Intrinsics.areEqual(this.eventName, oTPTimedMetricContract.eventName) && Intrinsics.areEqual(this.workflowType, oTPTimedMetricContract.workflowType) && Intrinsics.areEqual(this.trIdList, oTPTimedMetricContract.trIdList) && Intrinsics.areEqual(this.stopId, oTPTimedMetricContract.stopId) && Intrinsics.areEqual(this.scannableId, oTPTimedMetricContract.scannableId) && Intrinsics.areEqual(this.addressId, oTPTimedMetricContract.addressId) && Intrinsics.areEqual(this.status, oTPTimedMetricContract.status);
    }

    public final MetricAction getAction() {
        return this.action;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getScannableId() {
        return this.scannableId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getTrIdList() {
        return this.trIdList;
    }

    public final String getWorkflowType() {
        return this.workflowType;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.action.hashCode() * 31, 31, this.eventName), 31, this.workflowType);
        String str = this.trIdList;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.stopId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scannableId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.addressId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.status;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        MetricAction metricAction = this.action;
        String str = this.eventName;
        String str2 = this.workflowType;
        String str3 = this.trIdList;
        String str4 = this.stopId;
        String str5 = this.scannableId;
        String str6 = this.addressId;
        String str7 = this.status;
        StringBuilder sb = new StringBuilder("OTPTimedMetricContract(action=");
        sb.append(metricAction);
        sb.append(", eventName=");
        sb.append(str);
        sb.append(", workflowType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str2, ", trIdList=", str3, ", stopId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str4, ", scannableId=", str5, ", addressId=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str6, ", status=", str7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
