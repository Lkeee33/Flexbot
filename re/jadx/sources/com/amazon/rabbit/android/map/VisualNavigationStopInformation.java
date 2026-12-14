package com.amazon.rabbit.android.map;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VisualNavigationStopInformation.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0014\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0006\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/amazon/rabbit/android/map/VisualNavigationStopInformation;", "", "stopId", "", "addressId", "sequenceNumber", "isRTSStop", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getStopId", "()Ljava/lang/String;", "getAddressId", "getSequenceNumber", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/amazon/rabbit/android/map/VisualNavigationStopInformation;", "equals", "other", "hashCode", "", "toString", "RabbitMappingComponentsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VisualNavigationStopInformation {
    private final String addressId;
    private final Boolean isRTSStop;
    private final String sequenceNumber;
    private final String stopId;

    public VisualNavigationStopInformation(String str, String str2, String str3, Boolean bool) {
        this.stopId = str;
        this.addressId = str2;
        this.sequenceNumber = str3;
        this.isRTSStop = bool;
    }

    public static /* synthetic */ VisualNavigationStopInformation copy$default(VisualNavigationStopInformation visualNavigationStopInformation, String str, String str2, String str3, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = visualNavigationStopInformation.stopId;
        }
        if ((i2 & 2) != 0) {
            str2 = visualNavigationStopInformation.addressId;
        }
        if ((i2 & 4) != 0) {
            str3 = visualNavigationStopInformation.sequenceNumber;
        }
        if ((i2 & 8) != 0) {
            bool = visualNavigationStopInformation.isRTSStop;
        }
        return visualNavigationStopInformation.copy(str, str2, str3, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStopId() {
        return this.stopId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAddressId() {
        return this.addressId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSequenceNumber() {
        return this.sequenceNumber;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getIsRTSStop() {
        return this.isRTSStop;
    }

    public final VisualNavigationStopInformation copy(String stopId, String addressId, String sequenceNumber, Boolean isRTSStop) {
        return new VisualNavigationStopInformation(stopId, addressId, sequenceNumber, isRTSStop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VisualNavigationStopInformation)) {
            return false;
        }
        VisualNavigationStopInformation visualNavigationStopInformation = (VisualNavigationStopInformation) other;
        return Intrinsics.areEqual(this.stopId, visualNavigationStopInformation.stopId) && Intrinsics.areEqual(this.addressId, visualNavigationStopInformation.addressId) && Intrinsics.areEqual(this.sequenceNumber, visualNavigationStopInformation.sequenceNumber) && Intrinsics.areEqual(this.isRTSStop, visualNavigationStopInformation.isRTSStop);
    }

    public final String getAddressId() {
        return this.addressId;
    }

    public final String getSequenceNumber() {
        return this.sequenceNumber;
    }

    public final String getStopId() {
        return this.stopId;
    }

    public int hashCode() {
        String str = this.stopId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.addressId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sequenceNumber;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isRTSStop;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isRTSStop() {
        return this.isRTSStop;
    }

    public String toString() {
        String str = this.stopId;
        String str2 = this.addressId;
        String str3 = this.sequenceNumber;
        Boolean bool = this.isRTSStop;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("VisualNavigationStopInformation(stopId=", str, ", addressId=", str2, ", sequenceNumber=");
        sbM.append(str3);
        sbM.append(", isRTSStop=");
        sbM.append(bool);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
