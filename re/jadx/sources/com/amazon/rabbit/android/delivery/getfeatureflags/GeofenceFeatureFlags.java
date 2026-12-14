package com.amazon.rabbit.android.delivery.getfeatureflags;

import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GetFeatureFlagsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b-\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0014\u0010.\u001a\u00020\u00032\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004J\n\u00102\u001a\u000203HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0013¨\u00064"}, d2 = {"Lcom/amazon/rabbit/android/delivery/getfeatureflags/GeofenceFeatureFlags;", "", "isGeofenceEnabledOnReasonSelection", "", "geofenceBehaviorEnabled", "geofenceCorrectionEnabled", "isGeofenceEnabledOnSwipeToFinish", "useLocationSdk", "useLocationSdkGeofenceListener", "geofenceHardBlockEnabled", "mfnPickupGeofenceEnabled", "pickupGeofenceEnabled", "restaurantPickupGeofenceEnabled", "offlineSoftblockGeofencingEnabled", "polygonalGeofencesEnabled", "autoAdvanceFeatureEnabled", "isGeofenceDisabledWhenOffline", "<init>", "(ZZZZZZZZZZZZZZ)V", "()Z", "getGeofenceBehaviorEnabled", "getGeofenceCorrectionEnabled", "getUseLocationSdk", "getUseLocationSdkGeofenceListener", "getGeofenceHardBlockEnabled", "getMfnPickupGeofenceEnabled", "getPickupGeofenceEnabled", "getRestaurantPickupGeofenceEnabled", "getOfflineSoftblockGeofencingEnabled", "getPolygonalGeofencesEnabled", "getAutoAdvanceFeatureEnabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class GeofenceFeatureFlags {
    private final boolean autoAdvanceFeatureEnabled;
    private final boolean geofenceBehaviorEnabled;
    private final boolean geofenceCorrectionEnabled;
    private final boolean geofenceHardBlockEnabled;
    private final boolean isGeofenceDisabledWhenOffline;
    private final boolean isGeofenceEnabledOnReasonSelection;
    private final boolean isGeofenceEnabledOnSwipeToFinish;
    private final boolean mfnPickupGeofenceEnabled;
    private final boolean offlineSoftblockGeofencingEnabled;
    private final boolean pickupGeofenceEnabled;
    private final boolean polygonalGeofencesEnabled;
    private final boolean restaurantPickupGeofenceEnabled;
    private final boolean useLocationSdk;
    private final boolean useLocationSdkGeofenceListener;

    public GeofenceFeatureFlags(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.isGeofenceEnabledOnReasonSelection = z2;
        this.geofenceBehaviorEnabled = z3;
        this.geofenceCorrectionEnabled = z4;
        this.isGeofenceEnabledOnSwipeToFinish = z5;
        this.useLocationSdk = z6;
        this.useLocationSdkGeofenceListener = z7;
        this.geofenceHardBlockEnabled = z8;
        this.mfnPickupGeofenceEnabled = z9;
        this.pickupGeofenceEnabled = z10;
        this.restaurantPickupGeofenceEnabled = z11;
        this.offlineSoftblockGeofencingEnabled = z12;
        this.polygonalGeofencesEnabled = z13;
        this.autoAdvanceFeatureEnabled = z14;
        this.isGeofenceDisabledWhenOffline = z15;
    }

    public /* synthetic */ GeofenceFeatureFlags(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, z3, z4, z5, z6, z7, z8, z9, z10, z11, z12, z13, z14, (i2 & 8192) != 0 ? true : z15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsGeofenceEnabledOnReasonSelection() {
        return this.isGeofenceEnabledOnReasonSelection;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getRestaurantPickupGeofenceEnabled() {
        return this.restaurantPickupGeofenceEnabled;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getOfflineSoftblockGeofencingEnabled() {
        return this.offlineSoftblockGeofencingEnabled;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getPolygonalGeofencesEnabled() {
        return this.polygonalGeofencesEnabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getAutoAdvanceFeatureEnabled() {
        return this.autoAdvanceFeatureEnabled;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getIsGeofenceDisabledWhenOffline() {
        return this.isGeofenceDisabledWhenOffline;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getGeofenceBehaviorEnabled() {
        return this.geofenceBehaviorEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getGeofenceCorrectionEnabled() {
        return this.geofenceCorrectionEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsGeofenceEnabledOnSwipeToFinish() {
        return this.isGeofenceEnabledOnSwipeToFinish;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUseLocationSdk() {
        return this.useLocationSdk;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getUseLocationSdkGeofenceListener() {
        return this.useLocationSdkGeofenceListener;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getGeofenceHardBlockEnabled() {
        return this.geofenceHardBlockEnabled;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMfnPickupGeofenceEnabled() {
        return this.mfnPickupGeofenceEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPickupGeofenceEnabled() {
        return this.pickupGeofenceEnabled;
    }

    public final GeofenceFeatureFlags copy(boolean isGeofenceEnabledOnReasonSelection, boolean geofenceBehaviorEnabled, boolean geofenceCorrectionEnabled, boolean isGeofenceEnabledOnSwipeToFinish, boolean useLocationSdk, boolean useLocationSdkGeofenceListener, boolean geofenceHardBlockEnabled, boolean mfnPickupGeofenceEnabled, boolean pickupGeofenceEnabled, boolean restaurantPickupGeofenceEnabled, boolean offlineSoftblockGeofencingEnabled, boolean polygonalGeofencesEnabled, boolean autoAdvanceFeatureEnabled, boolean isGeofenceDisabledWhenOffline) {
        return new GeofenceFeatureFlags(isGeofenceEnabledOnReasonSelection, geofenceBehaviorEnabled, geofenceCorrectionEnabled, isGeofenceEnabledOnSwipeToFinish, useLocationSdk, useLocationSdkGeofenceListener, geofenceHardBlockEnabled, mfnPickupGeofenceEnabled, pickupGeofenceEnabled, restaurantPickupGeofenceEnabled, offlineSoftblockGeofencingEnabled, polygonalGeofencesEnabled, autoAdvanceFeatureEnabled, isGeofenceDisabledWhenOffline);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GeofenceFeatureFlags)) {
            return false;
        }
        GeofenceFeatureFlags geofenceFeatureFlags = (GeofenceFeatureFlags) other;
        return this.isGeofenceEnabledOnReasonSelection == geofenceFeatureFlags.isGeofenceEnabledOnReasonSelection && this.geofenceBehaviorEnabled == geofenceFeatureFlags.geofenceBehaviorEnabled && this.geofenceCorrectionEnabled == geofenceFeatureFlags.geofenceCorrectionEnabled && this.isGeofenceEnabledOnSwipeToFinish == geofenceFeatureFlags.isGeofenceEnabledOnSwipeToFinish && this.useLocationSdk == geofenceFeatureFlags.useLocationSdk && this.useLocationSdkGeofenceListener == geofenceFeatureFlags.useLocationSdkGeofenceListener && this.geofenceHardBlockEnabled == geofenceFeatureFlags.geofenceHardBlockEnabled && this.mfnPickupGeofenceEnabled == geofenceFeatureFlags.mfnPickupGeofenceEnabled && this.pickupGeofenceEnabled == geofenceFeatureFlags.pickupGeofenceEnabled && this.restaurantPickupGeofenceEnabled == geofenceFeatureFlags.restaurantPickupGeofenceEnabled && this.offlineSoftblockGeofencingEnabled == geofenceFeatureFlags.offlineSoftblockGeofencingEnabled && this.polygonalGeofencesEnabled == geofenceFeatureFlags.polygonalGeofencesEnabled && this.autoAdvanceFeatureEnabled == geofenceFeatureFlags.autoAdvanceFeatureEnabled && this.isGeofenceDisabledWhenOffline == geofenceFeatureFlags.isGeofenceDisabledWhenOffline;
    }

    public final boolean getAutoAdvanceFeatureEnabled() {
        return this.autoAdvanceFeatureEnabled;
    }

    public final boolean getGeofenceBehaviorEnabled() {
        return this.geofenceBehaviorEnabled;
    }

    public final boolean getGeofenceCorrectionEnabled() {
        return this.geofenceCorrectionEnabled;
    }

    public final boolean getGeofenceHardBlockEnabled() {
        return this.geofenceHardBlockEnabled;
    }

    public final boolean getMfnPickupGeofenceEnabled() {
        return this.mfnPickupGeofenceEnabled;
    }

    public final boolean getOfflineSoftblockGeofencingEnabled() {
        return this.offlineSoftblockGeofencingEnabled;
    }

    public final boolean getPickupGeofenceEnabled() {
        return this.pickupGeofenceEnabled;
    }

    public final boolean getPolygonalGeofencesEnabled() {
        return this.polygonalGeofencesEnabled;
    }

    public final boolean getRestaurantPickupGeofenceEnabled() {
        return this.restaurantPickupGeofenceEnabled;
    }

    public final boolean getUseLocationSdk() {
        return this.useLocationSdk;
    }

    public final boolean getUseLocationSdkGeofenceListener() {
        return this.useLocationSdkGeofenceListener;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isGeofenceDisabledWhenOffline) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isGeofenceEnabledOnReasonSelection) * 31, 31, this.geofenceBehaviorEnabled), 31, this.geofenceCorrectionEnabled), 31, this.isGeofenceEnabledOnSwipeToFinish), 31, this.useLocationSdk), 31, this.useLocationSdkGeofenceListener), 31, this.geofenceHardBlockEnabled), 31, this.mfnPickupGeofenceEnabled), 31, this.pickupGeofenceEnabled), 31, this.restaurantPickupGeofenceEnabled), 31, this.offlineSoftblockGeofencingEnabled), 31, this.polygonalGeofencesEnabled), 31, this.autoAdvanceFeatureEnabled);
    }

    public final boolean isGeofenceDisabledWhenOffline() {
        return this.isGeofenceDisabledWhenOffline;
    }

    public final boolean isGeofenceEnabledOnReasonSelection() {
        return this.isGeofenceEnabledOnReasonSelection;
    }

    public final boolean isGeofenceEnabledOnSwipeToFinish() {
        return this.isGeofenceEnabledOnSwipeToFinish;
    }

    public String toString() {
        boolean z2 = this.isGeofenceEnabledOnReasonSelection;
        boolean z3 = this.geofenceBehaviorEnabled;
        boolean z4 = this.geofenceCorrectionEnabled;
        boolean z5 = this.isGeofenceEnabledOnSwipeToFinish;
        boolean z6 = this.useLocationSdk;
        boolean z7 = this.useLocationSdkGeofenceListener;
        boolean z8 = this.geofenceHardBlockEnabled;
        boolean z9 = this.mfnPickupGeofenceEnabled;
        boolean z10 = this.pickupGeofenceEnabled;
        boolean z11 = this.restaurantPickupGeofenceEnabled;
        boolean z12 = this.offlineSoftblockGeofencingEnabled;
        boolean z13 = this.polygonalGeofencesEnabled;
        boolean z14 = this.autoAdvanceFeatureEnabled;
        boolean z15 = this.isGeofenceDisabledWhenOffline;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("GeofenceFeatureFlags(isGeofenceEnabledOnReasonSelection=", ", geofenceBehaviorEnabled=", ", geofenceCorrectionEnabled=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", isGeofenceEnabledOnSwipeToFinish=", z5, ", useLocationSdk=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z6, ", useLocationSdkGeofenceListener=", z7, ", geofenceHardBlockEnabled=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z8, ", mfnPickupGeofenceEnabled=", z9, ", pickupGeofenceEnabled=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z10, ", restaurantPickupGeofenceEnabled=", z11, ", offlineSoftblockGeofencingEnabled=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z12, ", polygonalGeofencesEnabled=", z13, ", autoAdvanceFeatureEnabled=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sbM, z14, ", isGeofenceDisabledWhenOffline=", z15, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
