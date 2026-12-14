package com.amazon.rabbit.doorstepservices.tasks;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import com.google.firebase.FirebaseCommonRegistrar$$ExternalSyntheticLambda0;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/amazon/rabbit/doorstepservices/tasks/PreventReattemptItemVerificationFeatureFlags;", "", "isPreventReattemptItemVerificationEnabled", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "RabbitAndroidDoorStepServices_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreventReattemptItemVerificationFeatureFlags {
    private final boolean isPreventReattemptItemVerificationEnabled;

    public PreventReattemptItemVerificationFeatureFlags(boolean z2) {
        this.isPreventReattemptItemVerificationEnabled = z2;
    }

    public static /* synthetic */ PreventReattemptItemVerificationFeatureFlags copy$default(PreventReattemptItemVerificationFeatureFlags preventReattemptItemVerificationFeatureFlags, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = preventReattemptItemVerificationFeatureFlags.isPreventReattemptItemVerificationEnabled;
        }
        return preventReattemptItemVerificationFeatureFlags.copy(z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPreventReattemptItemVerificationEnabled() {
        return this.isPreventReattemptItemVerificationEnabled;
    }

    public final PreventReattemptItemVerificationFeatureFlags copy(boolean isPreventReattemptItemVerificationEnabled) {
        return new PreventReattemptItemVerificationFeatureFlags(isPreventReattemptItemVerificationEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PreventReattemptItemVerificationFeatureFlags) && this.isPreventReattemptItemVerificationEnabled == ((PreventReattemptItemVerificationFeatureFlags) other).isPreventReattemptItemVerificationEnabled;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPreventReattemptItemVerificationEnabled);
    }

    public final boolean isPreventReattemptItemVerificationEnabled() {
        return this.isPreventReattemptItemVerificationEnabled;
    }

    public String toString() {
        return FirebaseCommonRegistrar$$ExternalSyntheticLambda0.m("PreventReattemptItemVerificationFeatureFlags(isPreventReattemptItemVerificationEnabled=", CrashDetailKeys.CLOSED_PARENTHESIS, this.isPreventReattemptItemVerificationEnabled);
    }
}
