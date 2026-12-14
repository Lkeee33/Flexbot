package com.amazon.rabbit.android.accessinformation.api.navigation;

import a.B$$ExternalSyntheticOutline0;
import a.D$$ExternalSyntheticOutline1;
import a.V$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.accessinformation.ftux.SecureAccessGuidanceInputBuilderImpl;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.motivation.utils.QueryValidator;
import defpackage.MetricSchema$$ExternalSyntheticOutline3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecureAccessLockboxGuidanceInput.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000eHÆ\u0003J\u007f\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0014\u0010(\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001c¨\u0006-"}, d2 = {"Lcom/amazon/rabbit/android/accessinformation/api/navigation/SecureAccessLockboxGuidanceInput;", "", SecureAccessGuidanceInputBuilderImpl.SECURE_ACCESS_GUIDANCE_KEY_ID, "", QueryValidator.TR_ID_PARAM, "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "stopId", "addressId", "substopKey", "unitPlaceId", "buildingPlaceIds", HandleDeliveryExceptionTask.KEY_INGRESS_POINT, "isManualLaunch", "", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "getGuidanceId", "()Ljava/lang/String;", "getTransportRequestIds", "()Ljava/util/List;", "getAccessPointId", "getStopId", "getAddressId", "getSubstopKey", "getUnitPlaceId", "getBuildingPlaceIds", "getIngressPoint", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidAccessInformationApi_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SecureAccessLockboxGuidanceInput {
    private final String accessPointId;
    private final String addressId;
    private final List<String> buildingPlaceIds;
    private final String guidanceId;
    private final String ingressPoint;
    private final boolean isManualLaunch;
    private final String stopId;
    private final String substopKey;
    private final List<String> transportRequestIds;
    private final String unitPlaceId;

    public SecureAccessLockboxGuidanceInput(String guidanceId, List<String> transportRequestIds, String str, String stopId, String addressId, String substopKey, String str2, List<String> buildingPlaceIds, String ingressPoint, boolean z2) {
        Intrinsics.checkNotNullParameter(guidanceId, "guidanceId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(buildingPlaceIds, "buildingPlaceIds");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        this.guidanceId = guidanceId;
        this.transportRequestIds = transportRequestIds;
        this.accessPointId = str;
        this.stopId = stopId;
        this.addressId = addressId;
        this.substopKey = substopKey;
        this.unitPlaceId = str2;
        this.buildingPlaceIds = buildingPlaceIds;
        this.ingressPoint = ingressPoint;
        this.isManualLaunch = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SecureAccessLockboxGuidanceInput copy$default(SecureAccessLockboxGuidanceInput secureAccessLockboxGuidanceInput, String str, List list, String str2, String str3, String str4, String str5, String str6, List list2, String str7, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = secureAccessLockboxGuidanceInput.guidanceId;
        }
        if ((i2 & 2) != 0) {
            list = secureAccessLockboxGuidanceInput.transportRequestIds;
        }
        if ((i2 & 4) != 0) {
            str2 = secureAccessLockboxGuidanceInput.accessPointId;
        }
        if ((i2 & 8) != 0) {
            str3 = secureAccessLockboxGuidanceInput.stopId;
        }
        if ((i2 & 16) != 0) {
            str4 = secureAccessLockboxGuidanceInput.addressId;
        }
        if ((i2 & 32) != 0) {
            str5 = secureAccessLockboxGuidanceInput.substopKey;
        }
        if ((i2 & 64) != 0) {
            str6 = secureAccessLockboxGuidanceInput.unitPlaceId;
        }
        if ((i2 & 128) != 0) {
            list2 = secureAccessLockboxGuidanceInput.buildingPlaceIds;
        }
        if ((i2 & 256) != 0) {
            str7 = secureAccessLockboxGuidanceInput.ingressPoint;
        }
        if ((i2 & 512) != 0) {
            z2 = secureAccessLockboxGuidanceInput.isManualLaunch;
        }
        String str8 = str7;
        boolean z3 = z2;
        String str9 = str6;
        List list3 = list2;
        String str10 = str4;
        String str11 = str5;
        return secureAccessLockboxGuidanceInput.copy(str, list, str2, str3, str10, str11, str9, list3, str8, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuidanceId() {
        return this.guidanceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsManualLaunch() {
        return this.isManualLaunch;
    }

    public final List<String> component2() {
        return this.transportRequestIds;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStopId() {
        return this.stopId;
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
    public final String getUnitPlaceId() {
        return this.unitPlaceId;
    }

    public final List<String> component8() {
        return this.buildingPlaceIds;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIngressPoint() {
        return this.ingressPoint;
    }

    public final SecureAccessLockboxGuidanceInput copy(String guidanceId, List<String> transportRequestIds, String accessPointId, String stopId, String addressId, String substopKey, String unitPlaceId, List<String> buildingPlaceIds, String ingressPoint, boolean isManualLaunch) {
        Intrinsics.checkNotNullParameter(guidanceId, "guidanceId");
        Intrinsics.checkNotNullParameter(transportRequestIds, "transportRequestIds");
        Intrinsics.checkNotNullParameter(stopId, "stopId");
        Intrinsics.checkNotNullParameter(addressId, "addressId");
        Intrinsics.checkNotNullParameter(substopKey, "substopKey");
        Intrinsics.checkNotNullParameter(buildingPlaceIds, "buildingPlaceIds");
        Intrinsics.checkNotNullParameter(ingressPoint, "ingressPoint");
        return new SecureAccessLockboxGuidanceInput(guidanceId, transportRequestIds, accessPointId, stopId, addressId, substopKey, unitPlaceId, buildingPlaceIds, ingressPoint, isManualLaunch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SecureAccessLockboxGuidanceInput)) {
            return false;
        }
        SecureAccessLockboxGuidanceInput secureAccessLockboxGuidanceInput = (SecureAccessLockboxGuidanceInput) other;
        return Intrinsics.areEqual(this.guidanceId, secureAccessLockboxGuidanceInput.guidanceId) && Intrinsics.areEqual(this.transportRequestIds, secureAccessLockboxGuidanceInput.transportRequestIds) && Intrinsics.areEqual(this.accessPointId, secureAccessLockboxGuidanceInput.accessPointId) && Intrinsics.areEqual(this.stopId, secureAccessLockboxGuidanceInput.stopId) && Intrinsics.areEqual(this.addressId, secureAccessLockboxGuidanceInput.addressId) && Intrinsics.areEqual(this.substopKey, secureAccessLockboxGuidanceInput.substopKey) && Intrinsics.areEqual(this.unitPlaceId, secureAccessLockboxGuidanceInput.unitPlaceId) && Intrinsics.areEqual(this.buildingPlaceIds, secureAccessLockboxGuidanceInput.buildingPlaceIds) && Intrinsics.areEqual(this.ingressPoint, secureAccessLockboxGuidanceInput.ingressPoint) && this.isManualLaunch == secureAccessLockboxGuidanceInput.isManualLaunch;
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

    public final String getGuidanceId() {
        return this.guidanceId;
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
        int iM = B$$ExternalSyntheticOutline0.m(this.guidanceId.hashCode() * 31, 31, this.transportRequestIds);
        String str = this.accessPointId;
        int iM2 = c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m(c$$ExternalSyntheticOutline0.m((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.stopId), 31, this.addressId), 31, this.substopKey);
        String str2 = this.unitPlaceId;
        return Boolean.hashCode(this.isManualLaunch) + c$$ExternalSyntheticOutline0.m(B$$ExternalSyntheticOutline0.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.buildingPlaceIds), 31, this.ingressPoint);
    }

    public final boolean isManualLaunch() {
        return this.isManualLaunch;
    }

    public String toString() {
        String str = this.guidanceId;
        List<String> list = this.transportRequestIds;
        String str2 = this.accessPointId;
        String str3 = this.stopId;
        String str4 = this.addressId;
        String str5 = this.substopKey;
        String str6 = this.unitPlaceId;
        List<String> list2 = this.buildingPlaceIds;
        String str7 = this.ingressPoint;
        boolean z2 = this.isManualLaunch;
        StringBuilder sbM = V$$ExternalSyntheticOutline0.m("SecureAccessLockboxGuidanceInput(guidanceId=", str, ", transportRequestIds=", ", accessPointId=", list);
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str2, ", stopId=", str3, ", addressId=");
        MetricSchema$$ExternalSyntheticOutline3.m(sbM, str4, ", substopKey=", str5, ", unitPlaceId=");
        D$$ExternalSyntheticOutline1.m(str6, ", buildingPlaceIds=", ", ingressPoint=", sbM, list2);
        return AnimatedContentKt$$ExternalSyntheticOutline0.m(str7, ", isManualLaunch=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM, z2);
    }
}
