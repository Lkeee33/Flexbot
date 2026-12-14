package com.amazon.rabbit.android.delivery.getfeatureflags;

import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsInteractor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010.\u001a\u00020/HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0012¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/delivery/getfeatureflags/ReasonSelectionFeatureFlags;", "", "isGavelEnabled", "", "addBusinessHoursButtonEnabled", "blockNeighborDelivery", "enableSidePorchDelivery", "enableTerraceDelivery", "enableDoorStepDelivery", "enableSWAFrontDoorDelivery", "alternateMailslotDimensionEnabled", "podForMailRoomAndMailSlotEnabled", "shouldBlockNameCollection", "shouldBlockReasonCodeSignatureCollection", "requiresCustomerNotesDisabled", "isDropPointEnabled", "<init>", "(ZZZZZZZZZZZZZ)V", "()Z", "getAddBusinessHoursButtonEnabled", "getBlockNeighborDelivery", "getEnableSidePorchDelivery", "getEnableTerraceDelivery", "getEnableDoorStepDelivery", "getEnableSWAFrontDoorDelivery", "getAlternateMailslotDimensionEnabled", "getPodForMailRoomAndMailSlotEnabled", "getShouldBlockNameCollection", "getShouldBlockReasonCodeSignatureCollection", "getRequiresCustomerNotesDisabled", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidStandardDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReasonSelectionFeatureFlags {
    private final boolean addBusinessHoursButtonEnabled;
    private final boolean alternateMailslotDimensionEnabled;
    private final boolean blockNeighborDelivery;
    private final boolean enableDoorStepDelivery;
    private final boolean enableSWAFrontDoorDelivery;
    private final boolean enableSidePorchDelivery;
    private final boolean enableTerraceDelivery;
    private final boolean isDropPointEnabled;
    private final boolean isGavelEnabled;
    private final boolean podForMailRoomAndMailSlotEnabled;
    private final boolean requiresCustomerNotesDisabled;
    private final boolean shouldBlockNameCollection;
    private final boolean shouldBlockReasonCodeSignatureCollection;

    public ReasonSelectionFeatureFlags(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.isGavelEnabled = z2;
        this.addBusinessHoursButtonEnabled = z3;
        this.blockNeighborDelivery = z4;
        this.enableSidePorchDelivery = z5;
        this.enableTerraceDelivery = z6;
        this.enableDoorStepDelivery = z7;
        this.enableSWAFrontDoorDelivery = z8;
        this.alternateMailslotDimensionEnabled = z9;
        this.podForMailRoomAndMailSlotEnabled = z10;
        this.shouldBlockNameCollection = z11;
        this.shouldBlockReasonCodeSignatureCollection = z12;
        this.requiresCustomerNotesDisabled = z13;
        this.isDropPointEnabled = z14;
    }

    public static /* synthetic */ ReasonSelectionFeatureFlags copy$default(ReasonSelectionFeatureFlags reasonSelectionFeatureFlags, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = reasonSelectionFeatureFlags.isGavelEnabled;
        }
        return reasonSelectionFeatureFlags.copy(z2, (i2 & 2) != 0 ? reasonSelectionFeatureFlags.addBusinessHoursButtonEnabled : z3, (i2 & 4) != 0 ? reasonSelectionFeatureFlags.blockNeighborDelivery : z4, (i2 & 8) != 0 ? reasonSelectionFeatureFlags.enableSidePorchDelivery : z5, (i2 & 16) != 0 ? reasonSelectionFeatureFlags.enableTerraceDelivery : z6, (i2 & 32) != 0 ? reasonSelectionFeatureFlags.enableDoorStepDelivery : z7, (i2 & 64) != 0 ? reasonSelectionFeatureFlags.enableSWAFrontDoorDelivery : z8, (i2 & 128) != 0 ? reasonSelectionFeatureFlags.alternateMailslotDimensionEnabled : z9, (i2 & 256) != 0 ? reasonSelectionFeatureFlags.podForMailRoomAndMailSlotEnabled : z10, (i2 & 512) != 0 ? reasonSelectionFeatureFlags.shouldBlockNameCollection : z11, (i2 & 1024) != 0 ? reasonSelectionFeatureFlags.shouldBlockReasonCodeSignatureCollection : z12, (i2 & 2048) != 0 ? reasonSelectionFeatureFlags.requiresCustomerNotesDisabled : z13, (i2 & 4096) != 0 ? reasonSelectionFeatureFlags.isDropPointEnabled : z14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsGavelEnabled() {
        return this.isGavelEnabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getShouldBlockNameCollection() {
        return this.shouldBlockNameCollection;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getShouldBlockReasonCodeSignatureCollection() {
        return this.shouldBlockReasonCodeSignatureCollection;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getRequiresCustomerNotesDisabled() {
        return this.requiresCustomerNotesDisabled;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsDropPointEnabled() {
        return this.isDropPointEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAddBusinessHoursButtonEnabled() {
        return this.addBusinessHoursButtonEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getBlockNeighborDelivery() {
        return this.blockNeighborDelivery;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEnableSidePorchDelivery() {
        return this.enableSidePorchDelivery;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getEnableTerraceDelivery() {
        return this.enableTerraceDelivery;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getEnableDoorStepDelivery() {
        return this.enableDoorStepDelivery;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEnableSWAFrontDoorDelivery() {
        return this.enableSWAFrontDoorDelivery;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAlternateMailslotDimensionEnabled() {
        return this.alternateMailslotDimensionEnabled;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getPodForMailRoomAndMailSlotEnabled() {
        return this.podForMailRoomAndMailSlotEnabled;
    }

    public final ReasonSelectionFeatureFlags copy(boolean isGavelEnabled, boolean addBusinessHoursButtonEnabled, boolean blockNeighborDelivery, boolean enableSidePorchDelivery, boolean enableTerraceDelivery, boolean enableDoorStepDelivery, boolean enableSWAFrontDoorDelivery, boolean alternateMailslotDimensionEnabled, boolean podForMailRoomAndMailSlotEnabled, boolean shouldBlockNameCollection, boolean shouldBlockReasonCodeSignatureCollection, boolean requiresCustomerNotesDisabled, boolean isDropPointEnabled) {
        return new ReasonSelectionFeatureFlags(isGavelEnabled, addBusinessHoursButtonEnabled, blockNeighborDelivery, enableSidePorchDelivery, enableTerraceDelivery, enableDoorStepDelivery, enableSWAFrontDoorDelivery, alternateMailslotDimensionEnabled, podForMailRoomAndMailSlotEnabled, shouldBlockNameCollection, shouldBlockReasonCodeSignatureCollection, requiresCustomerNotesDisabled, isDropPointEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReasonSelectionFeatureFlags)) {
            return false;
        }
        ReasonSelectionFeatureFlags reasonSelectionFeatureFlags = (ReasonSelectionFeatureFlags) other;
        return this.isGavelEnabled == reasonSelectionFeatureFlags.isGavelEnabled && this.addBusinessHoursButtonEnabled == reasonSelectionFeatureFlags.addBusinessHoursButtonEnabled && this.blockNeighborDelivery == reasonSelectionFeatureFlags.blockNeighborDelivery && this.enableSidePorchDelivery == reasonSelectionFeatureFlags.enableSidePorchDelivery && this.enableTerraceDelivery == reasonSelectionFeatureFlags.enableTerraceDelivery && this.enableDoorStepDelivery == reasonSelectionFeatureFlags.enableDoorStepDelivery && this.enableSWAFrontDoorDelivery == reasonSelectionFeatureFlags.enableSWAFrontDoorDelivery && this.alternateMailslotDimensionEnabled == reasonSelectionFeatureFlags.alternateMailslotDimensionEnabled && this.podForMailRoomAndMailSlotEnabled == reasonSelectionFeatureFlags.podForMailRoomAndMailSlotEnabled && this.shouldBlockNameCollection == reasonSelectionFeatureFlags.shouldBlockNameCollection && this.shouldBlockReasonCodeSignatureCollection == reasonSelectionFeatureFlags.shouldBlockReasonCodeSignatureCollection && this.requiresCustomerNotesDisabled == reasonSelectionFeatureFlags.requiresCustomerNotesDisabled && this.isDropPointEnabled == reasonSelectionFeatureFlags.isDropPointEnabled;
    }

    public final boolean getAddBusinessHoursButtonEnabled() {
        return this.addBusinessHoursButtonEnabled;
    }

    public final boolean getAlternateMailslotDimensionEnabled() {
        return this.alternateMailslotDimensionEnabled;
    }

    public final boolean getBlockNeighborDelivery() {
        return this.blockNeighborDelivery;
    }

    public final boolean getEnableDoorStepDelivery() {
        return this.enableDoorStepDelivery;
    }

    public final boolean getEnableSWAFrontDoorDelivery() {
        return this.enableSWAFrontDoorDelivery;
    }

    public final boolean getEnableSidePorchDelivery() {
        return this.enableSidePorchDelivery;
    }

    public final boolean getEnableTerraceDelivery() {
        return this.enableTerraceDelivery;
    }

    public final boolean getPodForMailRoomAndMailSlotEnabled() {
        return this.podForMailRoomAndMailSlotEnabled;
    }

    public final boolean getRequiresCustomerNotesDisabled() {
        return this.requiresCustomerNotesDisabled;
    }

    public final boolean getShouldBlockNameCollection() {
        return this.shouldBlockNameCollection;
    }

    public final boolean getShouldBlockReasonCodeSignatureCollection() {
        return this.shouldBlockReasonCodeSignatureCollection;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isDropPointEnabled) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isGavelEnabled) * 31, 31, this.addBusinessHoursButtonEnabled), 31, this.blockNeighborDelivery), 31, this.enableSidePorchDelivery), 31, this.enableTerraceDelivery), 31, this.enableDoorStepDelivery), 31, this.enableSWAFrontDoorDelivery), 31, this.alternateMailslotDimensionEnabled), 31, this.podForMailRoomAndMailSlotEnabled), 31, this.shouldBlockNameCollection), 31, this.shouldBlockReasonCodeSignatureCollection), 31, this.requiresCustomerNotesDisabled);
    }

    public final boolean isDropPointEnabled() {
        return this.isDropPointEnabled;
    }

    public final boolean isGavelEnabled() {
        return this.isGavelEnabled;
    }

    public String toString() {
        boolean z2 = this.isGavelEnabled;
        boolean z3 = this.addBusinessHoursButtonEnabled;
        boolean z4 = this.blockNeighborDelivery;
        boolean z5 = this.enableSidePorchDelivery;
        boolean z6 = this.enableTerraceDelivery;
        boolean z7 = this.enableDoorStepDelivery;
        boolean z8 = this.enableSWAFrontDoorDelivery;
        boolean z9 = this.alternateMailslotDimensionEnabled;
        boolean z10 = this.podForMailRoomAndMailSlotEnabled;
        boolean z11 = this.shouldBlockNameCollection;
        boolean z12 = this.shouldBlockReasonCodeSignatureCollection;
        boolean z13 = this.requiresCustomerNotesDisabled;
        boolean z14 = this.isDropPointEnabled;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("ReasonSelectionFeatureFlags(isGavelEnabled=", ", addBusinessHoursButtonEnabled=", ", blockNeighborDelivery=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", enableSidePorchDelivery=", z5, ", enableTerraceDelivery=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z6, ", enableDoorStepDelivery=", z7, ", enableSWAFrontDoorDelivery=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z8, ", alternateMailslotDimensionEnabled=", z9, ", podForMailRoomAndMailSlotEnabled=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z10, ", shouldBlockNameCollection=", z11, ", shouldBlockReasonCodeSignatureCollection=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z12, ", requiresCustomerNotesDisabled=", z13, ", isDropPointEnabled=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z14, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
