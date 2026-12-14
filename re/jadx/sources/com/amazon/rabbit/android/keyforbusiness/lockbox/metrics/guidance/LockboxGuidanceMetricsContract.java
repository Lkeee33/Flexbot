package com.amazon.rabbit.android.keyforbusiness.lockbox.metrics.guidance;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.ees.dao.ExecutionEventDaoConstants;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockboxGuidanceMetricsContract.kt */
/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050\bHÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0082\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010,J\u0014\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001f¨\u00063"}, d2 = {"Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/LockboxGuidanceMetricsContract;", "", ExecutionEventDaoConstants.COLUMN_EVENT_TYPE, "Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/EventType;", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "", "stopId", QueryValidator.TR_ID_PARAM, "", "addressId", "substopKey", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "unitPlaceId", "buildingPlaceIds", "duration", "", "<init>", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/EventType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)V", "getEventType", "()Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/EventType;", "getIngressPoint", "()Ljava/lang/String;", "getStopId", "getTransportRequestIds", "()Ljava/util/List;", "getAddressId", "getSubstopKey", "getAccessPointId", "getUnitPlaceId", "getBuildingPlaceIds", "getDuration", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "(Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/EventType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Long;)Lcom/amazon/rabbit/android/keyforbusiness/lockbox/metrics/guidance/LockboxGuidanceMetricsContract;", "equals", "", "other", "hashCode", "", "toString", "RabbitSecureAccessLockbox-Android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LockboxGuidanceMetricsContract {
    public static final int $stable = 8;
    private final String accessPointId;
    private final String addressId;
    private final List<String> buildingPlaceIds;
    private final Long duration;
    private final EventType eventType;
    private final String ingressPoint;
    private final String stopId;
    private final String substopKey;
    private final List<String> transportRequestIds;
    private final String unitPlaceId;

    public LockboxGuidanceMetricsContract(EventType eventType, String ingressPoint, String stopId, List<String> transportRequestIds, String addressId, String substopKey, String str, String unitPlaceId, List<String> buildingPlaceIds, Long l2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(unitPlaceId, "unitPlaceId");
        Intrinsics.checkNotNullParameter(buildingPlaceIds, "buildingPlaceIds");
        this.eventType = eventType;
        this.ingressPoint = ingressPoint;
        this.stopId = stopId;
        this.transportRequestIds = transportRequestIds;
        this.addressId = addressId;
        this.substopKey = substopKey;
        this.accessPointId = str;
        this.unitPlaceId = unitPlaceId;
        this.buildingPlaceIds = buildingPlaceIds;
        this.duration = l2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LockboxGuidanceMetricsContract copy$default(LockboxGuidanceMetricsContract lockboxGuidanceMetricsContract, EventType eventType, String str, String str2, List list, String str3, String str4, String str5, String str6, List list2, Long l2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            eventType = lockboxGuidanceMetricsContract.eventType;
        }
        if ((i2 & 2) != 0) {
            str = lockboxGuidanceMetricsContract.ingressPoint;
        }
        if ((i2 & 4) != 0) {
            str2 = lockboxGuidanceMetricsContract.stopId;
        }
        if ((i2 & 8) != 0) {
            list = lockboxGuidanceMetricsContract.transportRequestIds;
        }
        if ((i2 & 16) != 0) {
            str3 = lockboxGuidanceMetricsContract.addressId;
        }
        if ((i2 & 32) != 0) {
            str4 = lockboxGuidanceMetricsContract.substopKey;
        }
        if ((i2 & 64) != 0) {
            str5 = lockboxGuidanceMetricsContract.accessPointId;
        }
        if ((i2 & 128) != 0) {
            str6 = lockboxGuidanceMetricsContract.unitPlaceId;
        }
        if ((i2 & 256) != 0) {
            list2 = lockboxGuidanceMetricsContract.buildingPlaceIds;
        }
        if ((i2 & 512) != 0) {
            l2 = lockboxGuidanceMetricsContract.duration;
        }
        List list3 = list2;
        Long l3 = l2;
        String str7 = str5;
        String str8 = str6;
        String str9 = str3;
        String str10 = str4;
        return lockboxGuidanceMetricsContract.copy(eventType, str, str2, list, str9, str10, str7, str8, list3, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final EventType getEventType() {
        return this.eventType;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Long getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getIngressPoint() {
        return this.ingressPoint;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    public final List<String> component4() {
        return this.transportRequestIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSubstopKey() {
        return this.substopKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public final List<String> component9() {
        return this.buildingPlaceIds;
    }

    public final LockboxGuidanceMetricsContract copy(EventType eventType, String ingressPoint, String stopId, List<String> transportRequestIds, String addressId, String substopKey, String accessPointId, String unitPlaceId, List<String> buildingPlaceIds, Long duration) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(unitPlaceId, "unitPlaceId");
        Intrinsics.checkNotNullParameter(buildingPlaceIds, "buildingPlaceIds");
        return new LockboxGuidanceMetricsContract(eventType, ingressPoint, stopId, transportRequestIds, addressId, substopKey, accessPointId, unitPlaceId, buildingPlaceIds, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LockboxGuidanceMetricsContract)) {
            return false;
        }
        LockboxGuidanceMetricsContract lockboxGuidanceMetricsContract = (LockboxGuidanceMetricsContract) other;
        return this.eventType == lockboxGuidanceMetricsContract.eventType && Intrinsics.areEqual(this.ingressPoint, lockboxGuidanceMetricsContract.ingressPoint) && Intrinsics.areEqual(this.stopId, lockboxGuidanceMetricsContract.stopId) && Intrinsics.areEqual(this.transportRequestIds, lockboxGuidanceMetricsContract.transportRequestIds) && Intrinsics.areEqual(this.addressId, lockboxGuidanceMetricsContract.addressId) && Intrinsics.areEqual(this.substopKey, lockboxGuidanceMetricsContract.substopKey) && Intrinsics.areEqual(this.accessPointId, lockboxGuidanceMetricsContract.accessPointId) && Intrinsics.areEqual(this.unitPlaceId, lockboxGuidanceMetricsContract.unitPlaceId) && Intrinsics.areEqual(this.buildingPlaceIds, lockboxGuidanceMetricsContract.buildingPlaceIds) && Intrinsics.areEqual(this.duration, lockboxGuidanceMetricsContract.duration);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final List<String> getBuildingPlaceIds() {
        return this.buildingPlaceIds;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final EventType getEventType() {
        return this.eventType;
    }

    public final String getIngressPoint() {
        return this.ingressPoint;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public final String getSubstopKey() {
        return this.substopKey;
    }

    public final List<String> getTransportRequestIds() {
        return this.transportRequestIds;
    }

    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public int hashCode() {
        int iM = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.eventType.hashCode() * 31, 31, this.ingressPoint), 31, this.stopId), 31, this.transportRequestIds), 31, this.addressId), 31, this.substopKey);
        String str = this.accessPointId;
        int iM2 = B$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.unitPlaceId), 31, this.buildingPlaceIds);
        Long l2 = this.duration;
        return iM2 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        EventType eventType = this.eventType;
        String str = this.ingressPoint;
        String str2 = this.stopId;
        List<String> list = this.transportRequestIds;
        String str3 = this.addressId;
        String str4 = this.substopKey;
        String str5 = this.accessPointId;
        String str6 = this.unitPlaceId;
        List<String> list2 = this.buildingPlaceIds;
        Long l2 = this.duration;
        StringBuilder sb = new StringBuilder("LockboxGuidanceMetricsContract(eventType=");
        sb.append(eventType);
        sb.append(", ingressPoint=");
        sb.append(str);
        sb.append(", stopId=");
        D$$ExternalSyntheticOutline1.m(str2, ", transportRequestIds=", ", addressId=", sb, list);
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str3, ", substopKey=", str4, ", accessPointId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sb, str5, ", unitPlaceId=", str6, ", buildingPlaceIds=");
        sb.append(list2);
        sb.append(", duration=");
        sb.append(l2);
        sb.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sb.toString();
    }
}
