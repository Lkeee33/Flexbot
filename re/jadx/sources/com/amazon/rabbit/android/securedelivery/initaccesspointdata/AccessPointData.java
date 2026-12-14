package com.amazon.rabbit.android.securedelivery.initaccesspointdata;

import a.C0742g$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.lastmile.itinerary.models.Geocode;
import com.amazon.rabbit.android.keyforbusiness.lockbox.common.HandleDeliveryExceptionTask;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.securedelivery.customview.SecureDeliveryMedia;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InitAccessPointDataContract.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\n\u0010\f\u001a\u00060\rj\u0002`\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\bHÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\r\u0010(\u001a\u00060\rj\u0002`\u000eHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jq\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\f\b\u0002\u0010\f\u001a\u00060\rj\u0002`\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\f\u001a\u00060\rj\u0002`\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014¨\u00061"}, d2 = {"Lcom/amazon/rabbit/android/securedelivery/initaccesspointdata/AccessPointData;", "", HandleDeliveryExceptionTask.KEY_ACCESS_POINT_ID, "", "accessPointMedia", "Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "packagePlacementMedia", "supportsOfflineMode", "", "supportsBluetoothProximityCheck", "supportsAutoOpen", "hasPlacementMat", "geocode", "Lcom/amazon/lastmile/itinerary/models/Geocode;", "Lcom/amazon/rabbit/android/itinerary/models/bundles/Geocode;", "secretKey", "deviceMediaKey", "<init>", "(Ljava/lang/String;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;ZZZZLcom/amazon/lastmile/itinerary/models/Geocode;Ljava/lang/String;Ljava/lang/String;)V", "getAccessPointId", "()Ljava/lang/String;", "getAccessPointMedia", "()Lcom/amazon/rabbit/android/securedelivery/customview/SecureDeliveryMedia;", "getPackagePlacementMedia", "getSupportsOfflineMode", "()Z", "getSupportsBluetoothProximityCheck", "getSupportsAutoOpen", "getHasPlacementMat", "getGeocode", "()Lcom/amazon/lastmile/itinerary/models/Geocode;", "getSecretKey", "getDeviceMediaKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "hashCode", "", "toString", "RabbitAndroidSecureDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AccessPointData {
    private final String accessPointId;
    private final SecureDeliveryMedia accessPointMedia;
    private final String deviceMediaKey;
    private final Geocode geocode;
    private final boolean hasPlacementMat;
    private final SecureDeliveryMedia packagePlacementMedia;
    private final String secretKey;
    private final boolean supportsAutoOpen;
    private final boolean supportsBluetoothProximityCheck;
    private final boolean supportsOfflineMode;

    public AccessPointData(String accessPointId, SecureDeliveryMedia accessPointMedia, SecureDeliveryMedia packagePlacementMedia, boolean z2, boolean z3, boolean z4, boolean z5, Geocode geocode, String secretKey, String deviceMediaKey) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointMedia, "accessPointMedia");
        Intrinsics.checkNotNullParameter(packagePlacementMedia, "packagePlacementMedia");
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(deviceMediaKey, "deviceMediaKey");
        this.accessPointId = accessPointId;
        this.accessPointMedia = accessPointMedia;
        this.packagePlacementMedia = packagePlacementMedia;
        this.supportsOfflineMode = z2;
        this.supportsBluetoothProximityCheck = z3;
        this.supportsAutoOpen = z4;
        this.hasPlacementMat = z5;
        this.geocode = geocode;
        this.secretKey = secretKey;
        this.deviceMediaKey = deviceMediaKey;
    }

    public static /* synthetic */ AccessPointData copy$default(AccessPointData accessPointData, String str, SecureDeliveryMedia secureDeliveryMedia, SecureDeliveryMedia secureDeliveryMedia2, boolean z2, boolean z3, boolean z4, boolean z5, Geocode geocode, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = accessPointData.accessPointId;
        }
        if ((i2 & 2) != 0) {
            secureDeliveryMedia = accessPointData.accessPointMedia;
        }
        if ((i2 & 4) != 0) {
            secureDeliveryMedia2 = accessPointData.packagePlacementMedia;
        }
        if ((i2 & 8) != 0) {
            z2 = accessPointData.supportsOfflineMode;
        }
        if ((i2 & 16) != 0) {
            z3 = accessPointData.supportsBluetoothProximityCheck;
        }
        if ((i2 & 32) != 0) {
            z4 = accessPointData.supportsAutoOpen;
        }
        if ((i2 & 64) != 0) {
            z5 = accessPointData.hasPlacementMat;
        }
        if ((i2 & 128) != 0) {
            geocode = accessPointData.geocode;
        }
        if ((i2 & 256) != 0) {
            str2 = accessPointData.secretKey;
        }
        if ((i2 & 512) != 0) {
            str3 = accessPointData.deviceMediaKey;
        }
        String str4 = str2;
        String str5 = str3;
        boolean z6 = z5;
        Geocode geocode2 = geocode;
        boolean z7 = z3;
        boolean z8 = z4;
        return accessPointData.copy(str, secureDeliveryMedia, secureDeliveryMedia2, z2, z7, z8, z6, geocode2, str4, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccessPointId() {
        return this.accessPointId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDeviceMediaKey() {
        return this.deviceMediaKey;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SecureDeliveryMedia getAccessPointMedia() {
        return this.accessPointMedia;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SecureDeliveryMedia getPackagePlacementMedia() {
        return this.packagePlacementMedia;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getSupportsOfflineMode() {
        return this.supportsOfflineMode;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getSupportsBluetoothProximityCheck() {
        return this.supportsBluetoothProximityCheck;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSupportsAutoOpen() {
        return this.supportsAutoOpen;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHasPlacementMat() {
        return this.hasPlacementMat;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Geocode getGeocode() {
        return this.geocode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSecretKey() {
        return this.secretKey;
    }

    public final AccessPointData copy(String accessPointId, SecureDeliveryMedia accessPointMedia, SecureDeliveryMedia packagePlacementMedia, boolean supportsOfflineMode, boolean supportsBluetoothProximityCheck, boolean supportsAutoOpen, boolean hasPlacementMat, Geocode geocode, String secretKey, String deviceMediaKey) {
        Intrinsics.checkNotNullParameter(accessPointId, "accessPointId");
        Intrinsics.checkNotNullParameter(accessPointMedia, "accessPointMedia");
        Intrinsics.checkNotNullParameter(packagePlacementMedia, "packagePlacementMedia");
        Intrinsics.checkNotNullParameter(geocode, "geocode");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(deviceMediaKey, "deviceMediaKey");
        return new AccessPointData(accessPointId, accessPointMedia, packagePlacementMedia, supportsOfflineMode, supportsBluetoothProximityCheck, supportsAutoOpen, hasPlacementMat, geocode, secretKey, deviceMediaKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessPointData)) {
            return false;
        }
        AccessPointData accessPointData = (AccessPointData) other;
        return Intrinsics.areEqual(this.accessPointId, accessPointData.accessPointId) && Intrinsics.areEqual(this.accessPointMedia, accessPointData.accessPointMedia) && Intrinsics.areEqual(this.packagePlacementMedia, accessPointData.packagePlacementMedia) && this.supportsOfflineMode == accessPointData.supportsOfflineMode && this.supportsBluetoothProximityCheck == accessPointData.supportsBluetoothProximityCheck && this.supportsAutoOpen == accessPointData.supportsAutoOpen && this.hasPlacementMat == accessPointData.hasPlacementMat && Intrinsics.areEqual(this.geocode, accessPointData.geocode) && Intrinsics.areEqual(this.secretKey, accessPointData.secretKey) && Intrinsics.areEqual(this.deviceMediaKey, accessPointData.deviceMediaKey);
    }

    public final String getAccessPointId() {
        return this.accessPointId;
    }

    public final SecureDeliveryMedia getAccessPointMedia() {
        return this.accessPointMedia;
    }

    public final String getDeviceMediaKey() {
        return this.deviceMediaKey;
    }

    public final Geocode getGeocode() {
        return this.geocode;
    }

    public final boolean getHasPlacementMat() {
        return this.hasPlacementMat;
    }

    public final SecureDeliveryMedia getPackagePlacementMedia() {
        return this.packagePlacementMedia;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final boolean getSupportsAutoOpen() {
        return this.supportsAutoOpen;
    }

    public final boolean getSupportsBluetoothProximityCheck() {
        return this.supportsBluetoothProximityCheck;
    }

    public final boolean getSupportsOfflineMode() {
        return this.supportsOfflineMode;
    }

    public int hashCode() {
        return this.deviceMediaKey.hashCode() + c$$ExternalSyntheticOutline0.m((this.geocode.hashCode() + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m((this.packagePlacementMedia.hashCode() + ((this.accessPointMedia.hashCode() + (this.accessPointId.hashCode() * 31)) * 31)) * 31, 31, this.supportsOfflineMode), 31, this.supportsBluetoothProximityCheck), 31, this.supportsAutoOpen), 31, this.hasPlacementMat)) * 31, 31, this.secretKey);
    }

    public String toString() {
        String str = this.accessPointId;
        SecureDeliveryMedia secureDeliveryMedia = this.accessPointMedia;
        SecureDeliveryMedia secureDeliveryMedia2 = this.packagePlacementMedia;
        boolean z2 = this.supportsOfflineMode;
        boolean z3 = this.supportsBluetoothProximityCheck;
        boolean z4 = this.supportsAutoOpen;
        boolean z5 = this.hasPlacementMat;
        Geocode geocode = this.geocode;
        String str2 = this.secretKey;
        String str3 = this.deviceMediaKey;
        StringBuilder sb = new StringBuilder("AccessPointData(accessPointId=");
        sb.append(str);
        sb.append(", accessPointMedia=");
        sb.append(secureDeliveryMedia);
        sb.append(", packagePlacementMedia=");
        sb.append(secureDeliveryMedia2);
        sb.append(", supportsOfflineMode=");
        sb.append(z2);
        sb.append(", supportsBluetoothProximityCheck=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", supportsAutoOpen=", z4, ", hasPlacementMat=");
        sb.append(z5);
        sb.append(", geocode=");
        sb.append(geocode);
        sb.append(", secretKey=");
        return C0742g$$ExternalSyntheticOutline0.m(sb, str2, ", deviceMediaKey=", str3, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
