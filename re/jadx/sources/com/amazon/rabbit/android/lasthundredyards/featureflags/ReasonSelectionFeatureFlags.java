package com.amazon.rabbit.android.lasthundredyards.featureflags;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/amazon/rabbit/android/lasthundredyards/featureflags/ReasonSelectionFeatureFlags;", "", "isAutoReasonSelectionEnabled", "", "isPODGuidanceImagesEnabled", "<init>", "(ZZ)V", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "LastHundredYardsAndroid_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ReasonSelectionFeatureFlags {
    private final boolean isAutoReasonSelectionEnabled;
    private final boolean isPODGuidanceImagesEnabled;

    public ReasonSelectionFeatureFlags(boolean z2, boolean z3) {
        this.isAutoReasonSelectionEnabled = z2;
        this.isPODGuidanceImagesEnabled = z3;
    }

    public static /* synthetic */ ReasonSelectionFeatureFlags copy$default(ReasonSelectionFeatureFlags reasonSelectionFeatureFlags, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = reasonSelectionFeatureFlags.isAutoReasonSelectionEnabled;
        }
        if ((i2 & 2) != 0) {
            z3 = reasonSelectionFeatureFlags.isPODGuidanceImagesEnabled;
        }
        return reasonSelectionFeatureFlags.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsAutoReasonSelectionEnabled() {
        return this.isAutoReasonSelectionEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPODGuidanceImagesEnabled() {
        return this.isPODGuidanceImagesEnabled;
    }

    public final ReasonSelectionFeatureFlags copy(boolean isAutoReasonSelectionEnabled, boolean isPODGuidanceImagesEnabled) {
        return new ReasonSelectionFeatureFlags(isAutoReasonSelectionEnabled, isPODGuidanceImagesEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReasonSelectionFeatureFlags)) {
            return false;
        }
        ReasonSelectionFeatureFlags reasonSelectionFeatureFlags = (ReasonSelectionFeatureFlags) other;
        return this.isAutoReasonSelectionEnabled == reasonSelectionFeatureFlags.isAutoReasonSelectionEnabled && this.isPODGuidanceImagesEnabled == reasonSelectionFeatureFlags.isPODGuidanceImagesEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPODGuidanceImagesEnabled) + (Boolean.hashCode(this.isAutoReasonSelectionEnabled) * 31);
    }

    public final boolean isAutoReasonSelectionEnabled() {
        return this.isAutoReasonSelectionEnabled;
    }

    public final boolean isPODGuidanceImagesEnabled() {
        return this.isPODGuidanceImagesEnabled;
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("ReasonSelectionFeatureFlags(isAutoReasonSelectionEnabled=", ", isPODGuidanceImagesEnabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isAutoReasonSelectionEnabled, this.isPODGuidanceImagesEnabled);
    }
}
