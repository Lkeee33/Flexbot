package com.amazon.rabbit.android.accesspoints.presentation.connecttoelocker;

import a.B$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.collection.ArraySet$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.bundles.FulfillmentBundle;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectToELockerContract.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0017J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÀ\u0003¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001bJ\u000e\u0010\u001c\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u001dJ\u0018\u0010\u001e\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bHÀ\u0003¢\u0006\u0002\b\u001fJ\u0018\u0010 \u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bHÀ\u0003¢\u0006\u0002\b!J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\b2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bHÆ\u0001J\u0014\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u0003HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0007\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u000b\u001a\f\u0012\b\u0012\u00060\tj\u0002`\n0\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/accesspoints/presentation/connecttoelocker/CheckInModel;", "", "stopId", "", "addressId", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "lockerData", "actionableFulfillments", "", "Lcom/amazon/lastmile/itinerary/models/bundles/FulfillmentBundle;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/FulfillmentBundle;", "completedFulfillments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getStopId$RabbitAndroidAccessPoints_release", "()Ljava/lang/String;", "getAddressId$RabbitAndroidAccessPoints_release", "getAccessPointId$RabbitAndroidAccessPoints_release", "getLockerData$RabbitAndroidAccessPoints_release", "getActionableFulfillments$RabbitAndroidAccessPoints_release", "()Ljava/util/List;", "getCompletedFulfillments$RabbitAndroidAccessPoints_release", "component1", "component1$RabbitAndroidAccessPoints_release", "component2", "component2$RabbitAndroidAccessPoints_release", "component3", "component3$RabbitAndroidAccessPoints_release", "component4", "component4$RabbitAndroidAccessPoints_release", "component5", "component5$RabbitAndroidAccessPoints_release", "component6", "component6$RabbitAndroidAccessPoints_release", "copy", "equals", "", "other", "hashCode", "", "toString", "RabbitAndroidAccessPoints_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CheckInModel {
    private final String accessPointId;
    private final List<FulfillmentBundle> actionableFulfillments;
    private final String addressId;
    private final List<FulfillmentBundle> completedFulfillments;
    private final String lockerData;
    private final String stopId;

    public CheckInModel(String stopId, String str, String accessPointId, String lockerData, List<FulfillmentBundle> actionableFulfillments, List<FulfillmentBundle> completedFulfillments) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(lockerData, "lockerData");
        Intrinsics.checkNotNullParameter(actionableFulfillments, "actionableFulfillments");
        Intrinsics.checkNotNullParameter(completedFulfillments, "completedFulfillments");
        this.stopId = stopId;
        this.addressId = str;
        this.accessPointId = accessPointId;
        this.lockerData = lockerData;
        this.actionableFulfillments = actionableFulfillments;
        this.completedFulfillments = completedFulfillments;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckInModel copy$default(CheckInModel checkInModel, String str, String str2, String str3, String str4, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = checkInModel.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = checkInModel.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = checkInModel.accessPointId;
        }
        if ((i2 & 8) != 0) {
            str4 = checkInModel.lockerData;
        }
        if ((i2 & 16) != 0) {
            list = checkInModel.actionableFulfillments;
        }
        if ((i2 & 32) != 0) {
            list2 = checkInModel.completedFulfillments;
        }
        List list3 = list;
        List list4 = list2;
        return checkInModel.copy(str, str2, str3, str4, list3, list4);
    }

    /* JADX INFO: renamed from: component1$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component4$RabbitAndroidAccessPoints_release, reason: from getter */
    public final String getLockerData() {
        return this.lockerData;
    }

    public final List<FulfillmentBundle> component5$RabbitAndroidAccessPoints_release() {
        return this.actionableFulfillments;
    }

    public final List<FulfillmentBundle> component6$RabbitAndroidAccessPoints_release() {
        return this.completedFulfillments;
    }

    public final CheckInModel copy(String stopId, String addressId, String accessPointId, String lockerData, List<FulfillmentBundle> actionableFulfillments, List<FulfillmentBundle> completedFulfillments) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(lockerData, "lockerData");
        Intrinsics.checkNotNullParameter(actionableFulfillments, "actionableFulfillments");
        Intrinsics.checkNotNullParameter(completedFulfillments, "completedFulfillments");
        return new CheckInModel(stopId, addressId, accessPointId, lockerData, actionableFulfillments, completedFulfillments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInModel)) {
            return false;
        }
        CheckInModel checkInModel = (CheckInModel) other;
        return Intrinsics.areEqual(this.stopId, checkInModel.stopId) && Intrinsics.areEqual(this.addressId, checkInModel.addressId) && Intrinsics.areEqual(this.accessPointId, checkInModel.accessPointId) && Intrinsics.areEqual(this.lockerData, checkInModel.lockerData) && Intrinsics.areEqual(this.actionableFulfillments, checkInModel.actionableFulfillments) && Intrinsics.areEqual(this.completedFulfillments, checkInModel.completedFulfillments);
    }

    public final String getAccessPointId$RabbitAndroidAccessPoints_release() {
        return this.accessPointId;
    }

    public final List<FulfillmentBundle> getActionableFulfillments$RabbitAndroidAccessPoints_release() {
        return this.actionableFulfillments;
    }

    public final String getAddressId$RabbitAndroidAccessPoints_release() {
        return this.addressId;
    }

    public final List<FulfillmentBundle> getCompletedFulfillments$RabbitAndroidAccessPoints_release() {
        return this.completedFulfillments;
    }

    public final String getLockerData$RabbitAndroidAccessPoints_release() {
        return this.lockerData;
    }

    public final String getStopId$RabbitAndroidAccessPoints_release() {
        return this.stopId;
    }

    public int hashCode() {
        int iHashCode = this.stopId.hashCode() * 31;
        String str = this.addressId;
        return this.completedFulfillments.hashCode() + B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.accessPointId), 31, this.lockerData), 31, this.actionableFulfillments);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        String str3 = this.accessPointId;
        String str4 = this.lockerData;
        List<FulfillmentBundle> list = this.actionableFulfillments;
        List<FulfillmentBundle> list2 = this.completedFulfillments;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("CheckInModel(stopId=", str, ", addressId=", str2, ", accessPointId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", lockerData=", str4, ", actionableFulfillments=");
        return ArraySet$$ExternalSyntheticOutline0.m(sbM, list, ", completedFulfillments=", list2, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
