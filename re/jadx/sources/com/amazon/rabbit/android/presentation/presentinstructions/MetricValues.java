package com.amazon.rabbit.android.presentation.presentinstructions;

import a.Z$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.presentation.stops.DeliveryActivity;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentInstructionsContract.kt */
/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0015J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÀ\u0003¢\u0006\u0002\b\u001fJW\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010$\u001a\u00020%HÖ\u0081\u0004J\n\u0010&\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006'"}, d2 = {"Lcom/amazon/rabbit/android/presentation/presentinstructions/MetricValues;", "", "screenName", "", "stopId", DeliveryActivity.STOP_TYPE, "workflowType", "addressId", "fulfillmentIds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getScreenName$RabbitAndroidCommon_release", "()Ljava/lang/String;", "getStopId$RabbitAndroidCommon_release", "getStopType$RabbitAndroidCommon_release", "getWorkflowType$RabbitAndroidCommon_release", "getAddressId$RabbitAndroidCommon_release", "getFulfillmentIds$RabbitAndroidCommon_release", "()Ljava/util/List;", "component1", "component1$RabbitAndroidCommon_release", "component2", "component2$RabbitAndroidCommon_release", "component3", "component3$RabbitAndroidCommon_release", "component4", "component4$RabbitAndroidCommon_release", "component5", "component5$RabbitAndroidCommon_release", "component6", "component6$RabbitAndroidCommon_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidCommon_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MetricValues {
    public static final int $stable = 8;
    private final String addressId;
    private final List<String> fulfillmentIds;
    private final String screenName;
    private final String stopId;
    private final String stopType;
    private final String workflowType;

    public MetricValues(String str, String str2, String str3, String str4, String str5, List<String> list) {
        this.screenName = str;
        this.stopId = str2;
        this.stopType = str3;
        this.workflowType = str4;
        this.addressId = str5;
        this.fulfillmentIds = list;
    }

    public /* synthetic */ MetricValues(String str, String str2, String str3, String str4, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? "" : str4, str5, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MetricValues copy$default(MetricValues metricValues, String str, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = metricValues.screenName;
        }
        if ((i2 & 2) != 0) {
            str2 = metricValues.stopId;
        }
        if ((i2 & 4) != 0) {
            str3 = metricValues.stopType;
        }
        if ((i2 & 8) != 0) {
            str4 = metricValues.workflowType;
        }
        if ((i2 & 16) != 0) {
            str5 = metricValues.addressId;
        }
        if ((i2 & 32) != 0) {
            list = metricValues.fulfillmentIds;
        }
        String str6 = str5;
        List list2 = list;
        return metricValues.copy(str, str2, str3, str4, str6, list2);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidCommon_release, reason: from getter */
    public final String getScreenName() {
        return this.screenName;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidCommon_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidCommon_release, reason: from getter */
    public final String getStopType() {
        return this.stopType;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidCommon_release, reason: from getter */
    public final String getWorkflowType() {
        return this.workflowType;
    }

    /* JADX INFO: renamed from: component5$RabbitAndroidCommon_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> component6$RabbitAndroidCommon_release() {
        return this.fulfillmentIds;
    }

    public final MetricValues copy(String screenName, String stopId, String stopType, String workflowType, String addressId, List<String> fulfillmentIds) {
        return new MetricValues(screenName, stopId, stopType, workflowType, addressId, fulfillmentIds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetricValues)) {
            return false;
        }
        MetricValues metricValues = (MetricValues) other;
        return Intrinsics.areEqual(this.screenName, metricValues.screenName) && Intrinsics.areEqual(this.stopId, metricValues.stopId) && Intrinsics.areEqual(this.stopType, metricValues.stopType) && Intrinsics.areEqual(this.workflowType, metricValues.workflowType) && Intrinsics.areEqual(this.addressId, metricValues.addressId) && Intrinsics.areEqual(this.fulfillmentIds, metricValues.fulfillmentIds);
    }

    public final String getAddressId$RabbitAndroidCommon_release() {
        return this.addressId;
    }

    public final List<String> getFulfillmentIds$RabbitAndroidCommon_release() {
        return this.fulfillmentIds;
    }

    public final String getScreenName$RabbitAndroidCommon_release() {
        return this.screenName;
    }

    public final String getStopId$RabbitAndroidCommon_release() {
        return this.stopId;
    }

    public final String getStopType$RabbitAndroidCommon_release() {
        return this.stopType;
    }

    public final String getWorkflowType$RabbitAndroidCommon_release() {
        return this.workflowType;
    }

    public int hashCode() {
        String str = this.screenName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.stopId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.stopType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.workflowType;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addressId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.fulfillmentIds;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        String str = this.screenName;
        String str2 = this.stopId;
        String str3 = this.stopType;
        String str4 = this.workflowType;
        String str5 = this.addressId;
        List<String> list = this.fulfillmentIds;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("MetricValues(screenName=", str, ", stopId=", str2, ", stopType=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", workflowType=", str4, ", addressId=");
        return Z$$ExternalSyntheticOutline0.m(str5, ", fulfillmentIds=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, list);
    }
}
