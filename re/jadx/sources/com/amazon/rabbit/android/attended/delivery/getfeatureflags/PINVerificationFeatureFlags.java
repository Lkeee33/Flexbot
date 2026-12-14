package com.amazon.rabbit.android.attended.delivery.getfeatureflags;

import a.F$$ExternalSyntheticOutline0;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.media3.muxer.ByteBufferAllocator$$ExternalSyntheticLambda0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: GetFeatureFlagsTask.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/rabbit/android/attended/delivery/getfeatureflags/PINVerificationFeatureFlags;", "", "isPINVerificationEnabled", "", "maxStartPINVerificationNaviDisplayCount", "", "useInAppChat", "<init>", "(ZIZ)V", "()Z", "getMaxStartPINVerificationNaviDisplayCount", "()I", "getUseInAppChat", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidAttendedDelivery_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PINVerificationFeatureFlags {
    private final boolean isPINVerificationEnabled;
    private final int maxStartPINVerificationNaviDisplayCount;
    private final boolean useInAppChat;

    public PINVerificationFeatureFlags(boolean z2, int i2, boolean z3) {
        this.isPINVerificationEnabled = z2;
        this.maxStartPINVerificationNaviDisplayCount = i2;
        this.useInAppChat = z3;
    }

    public static /* synthetic */ PINVerificationFeatureFlags copy$default(PINVerificationFeatureFlags pINVerificationFeatureFlags, boolean z2, int i2, boolean z3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = pINVerificationFeatureFlags.isPINVerificationEnabled;
        }
        if ((i3 & 2) != 0) {
            i2 = pINVerificationFeatureFlags.maxStartPINVerificationNaviDisplayCount;
        }
        if ((i3 & 4) != 0) {
            z3 = pINVerificationFeatureFlags.useInAppChat;
        }
        return pINVerificationFeatureFlags.copy(z2, i2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPINVerificationEnabled() {
        return this.isPINVerificationEnabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMaxStartPINVerificationNaviDisplayCount() {
        return this.maxStartPINVerificationNaviDisplayCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getUseInAppChat() {
        return this.useInAppChat;
    }

    public final PINVerificationFeatureFlags copy(boolean isPINVerificationEnabled, int maxStartPINVerificationNaviDisplayCount, boolean useInAppChat) {
        return new PINVerificationFeatureFlags(isPINVerificationEnabled, maxStartPINVerificationNaviDisplayCount, useInAppChat);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PINVerificationFeatureFlags)) {
            return false;
        }
        PINVerificationFeatureFlags pINVerificationFeatureFlags = (PINVerificationFeatureFlags) other;
        return this.isPINVerificationEnabled == pINVerificationFeatureFlags.isPINVerificationEnabled && this.maxStartPINVerificationNaviDisplayCount == pINVerificationFeatureFlags.maxStartPINVerificationNaviDisplayCount && this.useInAppChat == pINVerificationFeatureFlags.useInAppChat;
    }

    public final int getMaxStartPINVerificationNaviDisplayCount() {
        return this.maxStartPINVerificationNaviDisplayCount;
    }

    public final boolean getUseInAppChat() {
        return this.useInAppChat;
    }

    public int hashCode() {
        return Boolean.hashCode(this.useInAppChat) + F$$ExternalSyntheticOutline0.m(this.maxStartPINVerificationNaviDisplayCount, Boolean.hashCode(this.isPINVerificationEnabled) * 31, 31);
    }

    public final boolean isPINVerificationEnabled() {
        return this.isPINVerificationEnabled;
    }

    public String toString() {
        boolean z2 = this.isPINVerificationEnabled;
        int i2 = this.maxStartPINVerificationNaviDisplayCount;
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(ByteBufferAllocator$$ExternalSyntheticLambda0.m("PINVerificationFeatureFlags(isPINVerificationEnabled=", i2, ", maxStartPINVerificationNaviDisplayCount=", ", useInAppChat=", z2), this.useInAppChat, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
