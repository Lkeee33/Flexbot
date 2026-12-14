package com.amazon.rabbit.lasthundredyards.models;

import a.D$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.core.flagging.Flags$Companion$$ExternalSyntheticApiModelOutline0;
import com.amazon.driversafety.telematics.event.Event$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Location.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\tHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0003Jr\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eHÆ\u0001¢\u0006\u0002\u0010)J\u0014\u0010*\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020-HÖ\u0081\u0004J\n\u0010.\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "deviceName", "smallImage", "deliveryInstructions", "accessPointType", "hasOneClickExit", "", "latitude", "", "longitude", "unitNumbers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)V", "getAccessPointId", "()Ljava/lang/String;", "getDeviceName", "getSmallImage", "getDeliveryInstructions", "getAccessPointType", "getHasOneClickExit", "()Z", "getLatitude", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getLongitude", "getUnitNumbers", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Double;Ljava/lang/Double;Ljava/util/List;)Lcom/amazon/rabbit/lasthundredyards/models/AccessPointAttributes;", "equals", "other", "hashCode", "", "toString", "LastHundredYardsModels-Kotlin"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointAttributes {
    private final String accessPointId;
    private final String accessPointType;
    private final String deliveryInstructions;
    private final String deviceName;
    private final boolean hasOneClickExit;
    private final Double latitude;
    private final Double longitude;
    private final String smallImage;
    private final List<String> unitNumbers;

    public AccessPointAttributes(String accessPointId, String deviceName, String smallImage, String deliveryInstructions, String accessPointType, boolean z2, Double d2, Double d3, List<String> unitNumbers) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(smallImage, "smallImage");
        Intrinsics.checkNotNullParameter(deliveryInstructions, "deliveryInstructions");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(unitNumbers, "unitNumbers");
        this.accessPointId = accessPointId;
        this.deviceName = deviceName;
        this.smallImage = smallImage;
        this.deliveryInstructions = deliveryInstructions;
        this.accessPointType = accessPointType;
        this.hasOneClickExit = z2;
        this.latitude = d2;
        this.longitude = d3;
        this.unitNumbers = unitNumbers;
    }

    public /* synthetic */ AccessPointAttributes(String str, String str2, String str3, String str4, String str5, boolean z2, Double d2, Double d3, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, z2, (i2 & 64) != 0 ? null : d2, (i2 & 128) != 0 ? null : d3, (i2 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AccessPointAttributes copy$default(AccessPointAttributes accessPointAttributes, String str, String str2, String str3, String str4, String str5, boolean z2, Double d2, Double d3, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessPointAttributes.accessPointId;
        }
        if ((i2 & 2) != 0) {
            str2 = accessPointAttributes.deviceName;
        }
        if ((i2 & 4) != 0) {
            str3 = accessPointAttributes.smallImage;
        }
        if ((i2 & 8) != 0) {
            str4 = accessPointAttributes.deliveryInstructions;
        }
        if ((i2 & 16) != 0) {
            str5 = accessPointAttributes.accessPointType;
        }
        if ((i2 & 32) != 0) {
            z2 = accessPointAttributes.hasOneClickExit;
        }
        if ((i2 & 64) != 0) {
            d2 = accessPointAttributes.latitude;
        }
        if ((i2 & 128) != 0) {
            d3 = accessPointAttributes.longitude;
        }
        if ((i2 & 256) != 0) {
            list = accessPointAttributes.unitNumbers;
        }
        Double d4 = d3;
        List list2 = list;
        boolean z3 = z2;
        Double d5 = d2;
        String str6 = str5;
        String str7 = str3;
        return accessPointAttributes.copy(str, str2, str7, str4, str6, z3, d5, d4, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSmallImage() {
        return this.smallImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDeliveryInstructions() {
        return this.deliveryInstructions;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAccessPointType() {
        return this.accessPointType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getHasOneClickExit() {
        return this.hasOneClickExit;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Double getLongitude() {
        return this.longitude;
    }

    public final List<String> component9() {
        return this.unitNumbers;
    }

    public final AccessPointAttributes copy(String accessPointId, String deviceName, String smallImage, String deliveryInstructions, String accessPointType, boolean hasOneClickExit, Double latitude, Double longitude, List<String> unitNumbers) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(smallImage, "smallImage");
        Intrinsics.checkNotNullParameter(deliveryInstructions, "deliveryInstructions");
        Intrinsics.checkNotNullParameter(accessPointType, "accessPointType");
        Intrinsics.checkNotNullParameter(unitNumbers, "unitNumbers");
        return new AccessPointAttributes(accessPointId, deviceName, smallImage, deliveryInstructions, accessPointType, hasOneClickExit, latitude, longitude, unitNumbers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointAttributes)) {
            return false;
        }
        AccessPointAttributes accessPointAttributes = (AccessPointAttributes) other;
        return Intrinsics.areEqual(this.accessPointId, accessPointAttributes.accessPointId) && Intrinsics.areEqual(this.deviceName, accessPointAttributes.deviceName) && Intrinsics.areEqual(this.smallImage, accessPointAttributes.smallImage) && Intrinsics.areEqual(this.deliveryInstructions, accessPointAttributes.deliveryInstructions) && Intrinsics.areEqual(this.accessPointType, accessPointAttributes.accessPointType) && this.hasOneClickExit == accessPointAttributes.hasOneClickExit && Intrinsics.areEqual((Object) this.latitude, (Object) accessPointAttributes.latitude) && Intrinsics.areEqual((Object) this.longitude, (Object) accessPointAttributes.longitude) && Intrinsics.areEqual(this.unitNumbers, accessPointAttributes.unitNumbers);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final String getAccessPointType() {
        return this.accessPointType;
    }

    public final String getDeliveryInstructions() {
        return this.deliveryInstructions;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final boolean getHasOneClickExit() {
        return this.hasOneClickExit;
    }

    public final Double getLatitude() {
        return this.latitude;
    }

    public final Double getLongitude() {
        return this.longitude;
    }

    public final String getSmallImage() {
        return this.smallImage;
    }

    public final List<String> getUnitNumbers() {
        return this.unitNumbers;
    }

    public int hashCode() {
        int iM = J$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(this.accessPointId.hashCode() * 31, 31, this.deviceName), 31, this.smallImage), 31, this.deliveryInstructions), 31, this.accessPointType), 31, this.hasOneClickExit);
        Double d2 = this.latitude;
        int iHashCode = (iM + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.longitude;
        return this.unitNumbers.hashCode() + ((iHashCode + (d3 != null ? d3.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.accessPointId;
        String str2 = this.deviceName;
        String str3 = this.smallImage;
        String str4 = this.deliveryInstructions;
        String str5 = this.accessPointType;
        boolean z2 = this.hasOneClickExit;
        Double d2 = this.latitude;
        Double d3 = this.longitude;
        List<String> list = this.unitNumbers;
        StringBuilder sbM = MetricSchema$$ExternalSyntheticOutline2.m("AccessPointAttributes(accessPointId=", str, ", deviceName=", str2, ", smallImage=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str3, ", deliveryInstructions=", str4, ", accessPointType=");
        Flags$Companion$$ExternalSyntheticApiModelOutline0.m(str5, ", hasOneClickExit=", ", latitude=", sbM, z2);
        Event$$ExternalSyntheticOutline0.m(sbM, d2, ", longitude=", d3, ", unitNumbers=");
        return D$$ExternalSyntheticOutline0.m(sbM, list, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
