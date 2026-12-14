package com.amazon.rabbit.smartpackage.qr.metrics;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.state.Transition$$ExternalSyntheticLambda2;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SmartPackageMetricsContext.kt */
/* JADX INFO: loaded from: classes17.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0015J`\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\nHÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageMetricsContext;", "", "stopId", "", HandleDeliveryExceptionTask.KEY_BUILDING_ID, HandleDeliveryExceptionTask.KEY_TRANSPORT_REQUEST_ID, "addressId", "substopKey", HandleDeliveryExceptionTask.KEY_SUBSTOP_PLACE_ID, "transportRequestCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getStopId", "()Ljava/lang/String;", "getBuildingId", "getTransportRequestId", "getAddressId", "getSubstopKey", "getSubstopPlaceId", "getTransportRequestCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/amazon/rabbit/smartpackage/qr/metrics/SmartPackageMetricsContext;", "equals", "", "other", "hashCode", "toString", "RabbitAndroidSmartPackage_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SmartPackageMetricsContext {
    public static final int $stable = 0;
    private final String addressId;
    private final String buildingId;
    private final String stopId;
    private final String substopKey;
    private final String substopPlaceId;
    private final Integer transportRequestCount;
    private final String transportRequestId;

    public SmartPackageMetricsContext(String stopId, String str, String str2, String str3, String str4, String str5, Integer num) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        this.stopId = stopId;
        this.buildingId = str;
        this.transportRequestId = str2;
        this.addressId = str3;
        this.substopKey = str4;
        this.substopPlaceId = str5;
        this.transportRequestCount = num;
    }

    public /* synthetic */ SmartPackageMetricsContext(String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? null : str6, (i2 & 64) != 0 ? null : num);
    }

    public static /* synthetic */ SmartPackageMetricsContext copy$default(SmartPackageMetricsContext smartPackageMetricsContext, String str, String str2, String str3, String str4, String str5, String str6, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = smartPackageMetricsContext.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = smartPackageMetricsContext.buildingId;
        }
        if ((i2 & 4) != 0) {
            str3 = smartPackageMetricsContext.transportRequestId;
        }
        if ((i2 & 8) != 0) {
            str4 = smartPackageMetricsContext.addressId;
        }
        if ((i2 & 16) != 0) {
            str5 = smartPackageMetricsContext.substopKey;
        }
        if ((i2 & 32) != 0) {
            str6 = smartPackageMetricsContext.substopPlaceId;
        }
        if ((i2 & 64) != 0) {
            num = smartPackageMetricsContext.transportRequestCount;
        }
        String str7 = str6;
        Integer num2 = num;
        String str8 = str5;
        String str9 = str3;
        return smartPackageMetricsContext.copy(str, str2, str9, str4, str8, str7, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildingId() {
        return this.buildingId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubstopPlaceId() {
        return this.substopPlaceId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getTransportRequestCount() {
        return this.transportRequestCount;
    }

    public final SmartPackageMetricsContext copy(String stopId, String buildingId, String transportRequestId, String addressId, String substopKey, String substopPlaceId, Integer transportRequestCount) {
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        return new SmartPackageMetricsContext(stopId, buildingId, transportRequestId, addressId, substopKey, substopPlaceId, transportRequestCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartPackageMetricsContext)) {
            return false;
        }
        SmartPackageMetricsContext smartPackageMetricsContext = (SmartPackageMetricsContext) other;
        return Intrinsics.areEqual(this.stopId, smartPackageMetricsContext.stopId) && Intrinsics.areEqual(this.buildingId, smartPackageMetricsContext.buildingId) && Intrinsics.areEqual(this.transportRequestId, smartPackageMetricsContext.transportRequestId) && Intrinsics.areEqual(this.addressId, smartPackageMetricsContext.addressId) && Intrinsics.areEqual(this.substopKey, smartPackageMetricsContext.substopKey) && Intrinsics.areEqual(this.substopPlaceId, smartPackageMetricsContext.substopPlaceId) && Intrinsics.areEqual(this.transportRequestCount, smartPackageMetricsContext.transportRequestCount);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getBuildingId() {
        return this.buildingId;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final String getSubstopPlaceId() {
        return this.substopPlaceId;
    }

    public final Integer getTransportRequestCount() {
        return this.transportRequestCount;
    }

    public final String getTransportRequestId() {
        return this.transportRequestId;
    }

    public int hashCode() {
        int iHashCode = this.stopId.hashCode() * 31;
        String str = this.buildingId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.transportRequestId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.addressId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.substopKey;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.substopPlaceId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.transportRequestCount;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.buildingId;
        String str3 = this.transportRequestId;
        String str4 = this.addressId;
        String str5 = this.substopKey;
        String str6 = this.substopPlaceId;
        Integer num = this.transportRequestCount;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("SmartPackageMetricsContext(stopId=", str, ", buildingId=", str2, ", transportRequestId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", addressId=", str4, ", substopKey=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str5, ", substopPlaceId=", str6, ", transportRequestCount=");
        return Transition$$ExternalSyntheticLambda2.m(sbM, num, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
