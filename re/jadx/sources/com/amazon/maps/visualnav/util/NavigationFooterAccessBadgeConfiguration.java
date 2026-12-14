package com.amazon.maps.visualnav.util;

import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.pqc.crypto.lms.LMSigParameters$1$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: NavigationFooterUtil.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/amazon/maps/visualnav/util/NavigationFooterAccessBadgeConfiguration;", "", "accessBadgeAvailable", "", "isPulsing", "<init>", "(ZZ)V", "getAccessBadgeAvailable", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "VisualNavigationAndroidSDK_ProdRelease"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class NavigationFooterAccessBadgeConfiguration {
    private final boolean accessBadgeAvailable;
    private final boolean isPulsing;

    /* JADX WARN: Illegal instructions before constructor call */
    public NavigationFooterAccessBadgeConfiguration() {
        boolean z2 = false;
        this(z2, z2, 3, null);
    }

    public NavigationFooterAccessBadgeConfiguration(boolean z2, boolean z3) {
        this.accessBadgeAvailable = z2;
        this.isPulsing = z3;
    }

    public /* synthetic */ NavigationFooterAccessBadgeConfiguration(boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z2, (i2 & 2) != 0 ? false : z3);
    }

    public static /* synthetic */ NavigationFooterAccessBadgeConfiguration copy$default(NavigationFooterAccessBadgeConfiguration navigationFooterAccessBadgeConfiguration, boolean z2, boolean z3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z2 = navigationFooterAccessBadgeConfiguration.accessBadgeAvailable;
        }
        if ((i2 & 2) != 0) {
            z3 = navigationFooterAccessBadgeConfiguration.isPulsing;
        }
        return navigationFooterAccessBadgeConfiguration.copy(z2, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAccessBadgeAvailable() {
        return this.accessBadgeAvailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsPulsing() {
        return this.isPulsing;
    }

    public final NavigationFooterAccessBadgeConfiguration copy(boolean accessBadgeAvailable, boolean isPulsing) {
        return new NavigationFooterAccessBadgeConfiguration(accessBadgeAvailable, isPulsing);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationFooterAccessBadgeConfiguration)) {
            return false;
        }
        NavigationFooterAccessBadgeConfiguration navigationFooterAccessBadgeConfiguration = (NavigationFooterAccessBadgeConfiguration) other;
        return this.accessBadgeAvailable == navigationFooterAccessBadgeConfiguration.accessBadgeAvailable && this.isPulsing == navigationFooterAccessBadgeConfiguration.isPulsing;
    }

    public final boolean getAccessBadgeAvailable() {
        return this.accessBadgeAvailable;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPulsing) + (Boolean.hashCode(this.accessBadgeAvailable) * 31);
    }

    public final boolean isPulsing() {
        return this.isPulsing;
    }

    public String toString() {
        return LMSigParameters$1$$ExternalSyntheticOutline0.m("NavigationFooterAccessBadgeConfiguration(accessBadgeAvailable=", ", isPulsing=", CrashDetailKeys.CLOSED_PARENTHESIS, this.accessBadgeAvailable, this.isPulsing);
    }
}
