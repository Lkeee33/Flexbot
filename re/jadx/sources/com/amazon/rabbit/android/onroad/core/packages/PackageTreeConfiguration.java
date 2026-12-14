package com.amazon.rabbit.android.onroad.core.packages;

import a.J$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.amazon.rabbit.android.onroad.core.containers.ContainerInfoLevel;
import com.google.crypto.tink.aead.AesGcmSivProtoSerialization$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PackageTreeConfiguration.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0014\u0010#\u001a\u00020\u00052\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0011¨\u0006)"}, d2 = {"Lcom/amazon/rabbit/android/onroad/core/packages/PackageTreeConfiguration;", "", "containerInfoLevel", "Lcom/amazon/rabbit/android/onroad/core/containers/ContainerInfoLevel;", "showUnifiedDeliveryServices", "", "showCustomerName", "showDivider", "showStatus", "configurableContainerLevel", "alwaysExpandableContainer", "isChildOfBuildingOrFloor", "<init>", "(Lcom/amazon/rabbit/android/onroad/core/containers/ContainerInfoLevel;ZZZZZZZ)V", "getContainerInfoLevel", "()Lcom/amazon/rabbit/android/onroad/core/containers/ContainerInfoLevel;", "getShowUnifiedDeliveryServices", "()Z", "getShowCustomerName", "getShowDivider", "setShowDivider", "(Z)V", "getShowStatus", "setShowStatus", "getConfigurableContainerLevel", "getAlwaysExpandableContainer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidOnRoadCore_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PackageTreeConfiguration {
    private final boolean alwaysExpandableContainer;
    private final boolean configurableContainerLevel;
    private final ContainerInfoLevel containerInfoLevel;
    private final boolean isChildOfBuildingOrFloor;
    private final boolean showCustomerName;
    private boolean showDivider;
    private boolean showStatus;
    private final boolean showUnifiedDeliveryServices;

    public PackageTreeConfiguration() {
        this(null, false, false, false, false, false, false, false, 255, null);
    }

    public PackageTreeConfiguration(ContainerInfoLevel containerInfoLevel, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(containerInfoLevel, "containerInfoLevel");
        this.containerInfoLevel = containerInfoLevel;
        this.showUnifiedDeliveryServices = z2;
        this.showCustomerName = z3;
        this.showDivider = z4;
        this.showStatus = z5;
        this.configurableContainerLevel = z6;
        this.alwaysExpandableContainer = z7;
        this.isChildOfBuildingOrFloor = z8;
    }

    public /* synthetic */ PackageTreeConfiguration(ContainerInfoLevel containerInfoLevel, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ContainerInfoLevel.NONE : containerInfoLevel, (i2 & 2) != 0 ? true : z2, (i2 & 4) != 0 ? false : z3, (i2 & 8) != 0 ? false : z4, (i2 & 16) != 0 ? true : z5, (i2 & 32) != 0 ? false : z6, (i2 & 64) != 0 ? false : z7, (i2 & 128) != 0 ? false : z8);
    }

    public static /* synthetic */ PackageTreeConfiguration copy$default(PackageTreeConfiguration packageTreeConfiguration, ContainerInfoLevel containerInfoLevel, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            containerInfoLevel = packageTreeConfiguration.containerInfoLevel;
        }
        if ((i2 & 2) != 0) {
            z2 = packageTreeConfiguration.showUnifiedDeliveryServices;
        }
        if ((i2 & 4) != 0) {
            z3 = packageTreeConfiguration.showCustomerName;
        }
        if ((i2 & 8) != 0) {
            z4 = packageTreeConfiguration.showDivider;
        }
        if ((i2 & 16) != 0) {
            z5 = packageTreeConfiguration.showStatus;
        }
        if ((i2 & 32) != 0) {
            z6 = packageTreeConfiguration.configurableContainerLevel;
        }
        if ((i2 & 64) != 0) {
            z7 = packageTreeConfiguration.alwaysExpandableContainer;
        }
        if ((i2 & 128) != 0) {
            z8 = packageTreeConfiguration.isChildOfBuildingOrFloor;
        }
        boolean z9 = z7;
        boolean z10 = z8;
        boolean z11 = z5;
        boolean z12 = z6;
        return packageTreeConfiguration.copy(containerInfoLevel, z2, z3, z4, z11, z12, z9, z10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContainerInfoLevel getContainerInfoLevel() {
        return this.containerInfoLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowUnifiedDeliveryServices() {
        return this.showUnifiedDeliveryServices;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getShowCustomerName() {
        return this.showCustomerName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowDivider() {
        return this.showDivider;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShowStatus() {
        return this.showStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getConfigurableContainerLevel() {
        return this.configurableContainerLevel;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getAlwaysExpandableContainer() {
        return this.alwaysExpandableContainer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsChildOfBuildingOrFloor() {
        return this.isChildOfBuildingOrFloor;
    }

    public final PackageTreeConfiguration copy(ContainerInfoLevel containerInfoLevel, boolean showUnifiedDeliveryServices, boolean showCustomerName, boolean showDivider, boolean showStatus, boolean configurableContainerLevel, boolean alwaysExpandableContainer, boolean isChildOfBuildingOrFloor) {
        Intrinsics.checkNotNullParameter(containerInfoLevel, "containerInfoLevel");
        return new PackageTreeConfiguration(containerInfoLevel, showUnifiedDeliveryServices, showCustomerName, showDivider, showStatus, configurableContainerLevel, alwaysExpandableContainer, isChildOfBuildingOrFloor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageTreeConfiguration)) {
            return false;
        }
        PackageTreeConfiguration packageTreeConfiguration = (PackageTreeConfiguration) other;
        return this.containerInfoLevel == packageTreeConfiguration.containerInfoLevel && this.showUnifiedDeliveryServices == packageTreeConfiguration.showUnifiedDeliveryServices && this.showCustomerName == packageTreeConfiguration.showCustomerName && this.showDivider == packageTreeConfiguration.showDivider && this.showStatus == packageTreeConfiguration.showStatus && this.configurableContainerLevel == packageTreeConfiguration.configurableContainerLevel && this.alwaysExpandableContainer == packageTreeConfiguration.alwaysExpandableContainer && this.isChildOfBuildingOrFloor == packageTreeConfiguration.isChildOfBuildingOrFloor;
    }

    public final boolean getAlwaysExpandableContainer() {
        return this.alwaysExpandableContainer;
    }

    public final boolean getConfigurableContainerLevel() {
        return this.configurableContainerLevel;
    }

    public final ContainerInfoLevel getContainerInfoLevel() {
        return this.containerInfoLevel;
    }

    public final boolean getShowCustomerName() {
        return this.showCustomerName;
    }

    public final boolean getShowDivider() {
        return this.showDivider;
    }

    public final boolean getShowStatus() {
        return this.showStatus;
    }

    public final boolean getShowUnifiedDeliveryServices() {
        return this.showUnifiedDeliveryServices;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isChildOfBuildingOrFloor) + J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(this.containerInfoLevel.hashCode() * 31, 31, this.showUnifiedDeliveryServices), 31, this.showCustomerName), 31, this.showDivider), 31, this.showStatus), 31, this.configurableContainerLevel), 31, this.alwaysExpandableContainer);
    }

    public final boolean isChildOfBuildingOrFloor() {
        return this.isChildOfBuildingOrFloor;
    }

    public final void setShowDivider(boolean z2) {
        this.showDivider = z2;
    }

    public final void setShowStatus(boolean z2) {
        this.showStatus = z2;
    }

    public String toString() {
        ContainerInfoLevel containerInfoLevel = this.containerInfoLevel;
        boolean z2 = this.showUnifiedDeliveryServices;
        boolean z3 = this.showCustomerName;
        boolean z4 = this.showDivider;
        boolean z5 = this.showStatus;
        boolean z6 = this.configurableContainerLevel;
        boolean z7 = this.alwaysExpandableContainer;
        boolean z8 = this.isChildOfBuildingOrFloor;
        StringBuilder sb = new StringBuilder("PackageTreeConfiguration(containerInfoLevel=");
        sb.append(containerInfoLevel);
        sb.append(", showUnifiedDeliveryServices=");
        sb.append(z2);
        sb.append(", showCustomerName=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z3, ", showDivider=", z4, ", showStatus=");
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sb, z5, ", configurableContainerLevel=", z6, ", alwaysExpandableContainer=");
        return AesGcmSivProtoSerialization$$ExternalSyntheticLambda1.m(sb, z7, ", isChildOfBuildingOrFloor=", z8, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
