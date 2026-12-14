package com.amazon.rabbit.android.attended.delivery.getfeatureflags;

import a.F$$ExternalSyntheticOutline0;
import a.J$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.camera.core.impl.AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0;
import androidx.savedstate.SavedStateReader$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.protobuf.DescriptorProtos$$ExternalSyntheticOutline0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003JO\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000e¨\u0006\u001f"}, d2 = {"Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/AttendedDeliveryFeatureFlags;", "", "useInAppChat", "", "isDogHazardEnabled", "isSignatureRequired", "shouldCollectName", "isPhotoCapturingVerificationEnabled", "maxOBDNaviDisplayCount", "", "isTamperProofEnabled", "<init>", "(ZZZZZIZ)V", "getUseInAppChat", "()Z", "getShouldCollectName", "getMaxOBDNaviDisplayCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidAttendedDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AttendedDeliveryFeatureFlags {
    private final boolean isDogHazardEnabled;
    private final boolean isPhotoCapturingVerificationEnabled;
    private final boolean isSignatureRequired;
    private final boolean isTamperProofEnabled;
    private final int maxOBDNaviDisplayCount;
    private final boolean shouldCollectName;
    private final boolean useInAppChat;

    public AttendedDeliveryFeatureFlags(boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7) {
        this.useInAppChat = z2;
        this.isDogHazardEnabled = z3;
        this.isSignatureRequired = z4;
        this.shouldCollectName = z5;
        this.isPhotoCapturingVerificationEnabled = z6;
        this.maxOBDNaviDisplayCount = i2;
        this.isTamperProofEnabled = z7;
    }

    public static /* synthetic */ AttendedDeliveryFeatureFlags copy$default(AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i2, boolean z7, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = attendedDeliveryFeatureFlags.useInAppChat;
        }
        if ((i3 & 2) != 0) {
            z3 = attendedDeliveryFeatureFlags.isDogHazardEnabled;
        }
        if ((i3 & 4) != 0) {
            z4 = attendedDeliveryFeatureFlags.isSignatureRequired;
        }
        if ((i3 & 8) != 0) {
            z5 = attendedDeliveryFeatureFlags.shouldCollectName;
        }
        if ((i3 & 16) != 0) {
            z6 = attendedDeliveryFeatureFlags.isPhotoCapturingVerificationEnabled;
        }
        if ((i3 & 32) != 0) {
            i2 = attendedDeliveryFeatureFlags.maxOBDNaviDisplayCount;
        }
        if ((i3 & 64) != 0) {
            z7 = attendedDeliveryFeatureFlags.isTamperProofEnabled;
        }
        int i4 = i2;
        boolean z8 = z7;
        boolean z9 = z6;
        boolean z10 = z4;
        return attendedDeliveryFeatureFlags.copy(z2, z3, z10, z5, z9, i4, z8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getUseInAppChat() {
        return this.useInAppChat;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsDogHazardEnabled() {
        return this.isDogHazardEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSignatureRequired() {
        return this.isSignatureRequired;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShouldCollectName() {
        return this.shouldCollectName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsPhotoCapturingVerificationEnabled() {
        return this.isPhotoCapturingVerificationEnabled;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxOBDNaviDisplayCount() {
        return this.maxOBDNaviDisplayCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsTamperProofEnabled() {
        return this.isTamperProofEnabled;
    }

    public final AttendedDeliveryFeatureFlags copy(boolean useInAppChat, boolean isDogHazardEnabled, boolean isSignatureRequired, boolean shouldCollectName, boolean isPhotoCapturingVerificationEnabled, int maxOBDNaviDisplayCount, boolean isTamperProofEnabled) {
        return new AttendedDeliveryFeatureFlags(useInAppChat, isDogHazardEnabled, isSignatureRequired, shouldCollectName, isPhotoCapturingVerificationEnabled, maxOBDNaviDisplayCount, isTamperProofEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttendedDeliveryFeatureFlags)) {
            return false;
        }
        AttendedDeliveryFeatureFlags attendedDeliveryFeatureFlags = (AttendedDeliveryFeatureFlags) other;
        return this.useInAppChat == attendedDeliveryFeatureFlags.useInAppChat && this.isDogHazardEnabled == attendedDeliveryFeatureFlags.isDogHazardEnabled && this.isSignatureRequired == attendedDeliveryFeatureFlags.isSignatureRequired && this.shouldCollectName == attendedDeliveryFeatureFlags.shouldCollectName && this.isPhotoCapturingVerificationEnabled == attendedDeliveryFeatureFlags.isPhotoCapturingVerificationEnabled && this.maxOBDNaviDisplayCount == attendedDeliveryFeatureFlags.maxOBDNaviDisplayCount && this.isTamperProofEnabled == attendedDeliveryFeatureFlags.isTamperProofEnabled;
    }

    public final int getMaxOBDNaviDisplayCount() {
        return this.maxOBDNaviDisplayCount;
    }

    public final boolean getShouldCollectName() {
        return this.shouldCollectName;
    }

    public final boolean getUseInAppChat() {
        return this.useInAppChat;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isTamperProofEnabled) + F$$ExternalSyntheticOutline0.m(this.maxOBDNaviDisplayCount, J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(J$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.useInAppChat) * 31, 31, this.isDogHazardEnabled), 31, this.isSignatureRequired), 31, this.shouldCollectName), 31, this.isPhotoCapturingVerificationEnabled), 31);
    }

    public final boolean isDogHazardEnabled() {
        return this.isDogHazardEnabled;
    }

    public final boolean isPhotoCapturingVerificationEnabled() {
        return this.isPhotoCapturingVerificationEnabled;
    }

    public final boolean isSignatureRequired() {
        return this.isSignatureRequired;
    }

    public final boolean isTamperProofEnabled() {
        return this.isTamperProofEnabled;
    }

    public String toString() {
        boolean z2 = this.useInAppChat;
        boolean z3 = this.isDogHazardEnabled;
        boolean z4 = this.isSignatureRequired;
        boolean z5 = this.shouldCollectName;
        boolean z6 = this.isPhotoCapturingVerificationEnabled;
        int i2 = this.maxOBDNaviDisplayCount;
        boolean z7 = this.isTamperProofEnabled;
        StringBuilder sbM = SavedStateReader$$ExternalSyntheticOutline0.m("AttendedDeliveryFeatureFlags(useInAppChat=", ", isDogHazardEnabled=", ", isSignatureRequired=", z2, z3);
        AutoValue_SurfaceSizeDefinition$$ExternalSyntheticOutline0.m(sbM, z4, ", shouldCollectName=", z5, ", isPhotoCapturingVerificationEnabled=");
        DescriptorProtos$$ExternalSyntheticOutline0.m(i2, ", maxOBDNaviDisplayCount=", ", isTamperProofEnabled=", sbM, z6);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, z7, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
