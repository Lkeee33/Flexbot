package com.amazon.flex.scheduling.dashboard;

import a.G$$ExternalSyntheticOutline0;
import a.c$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.StabilityInferred;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TodayDashboardDelegate.kt */
/* JADX INFO: loaded from: classes23.dex */
@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/amazon/flex/scheduling/dashboard/InstantOffersCopy;", "", "title", "", "onlineStatus", "offlineStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getOnlineStatus", "getOfflineStatus", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "FlexScheduling-Kotlin_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InstantOffersCopy {
    public static final int $stable = 0;
    private final String offlineStatus;
    private final String onlineStatus;
    private final String title;

    public InstantOffersCopy() {
        this(null, null, null, 7, null);
    }

    public InstantOffersCopy(String str, String onlineStatus, String offlineStatus) {
        Intrinsics.checkNotNullParameter(onlineStatus, "onlineStatus");
        Intrinsics.checkNotNullParameter(offlineStatus, "offlineStatus");
        this.title = str;
        this.onlineStatus = onlineStatus;
        this.offlineStatus = offlineStatus;
    }

    public /* synthetic */ InstantOffersCopy(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ InstantOffersCopy copy$default(InstantOffersCopy instantOffersCopy, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = instantOffersCopy.title;
        }
        if ((i2 & 2) != 0) {
            str2 = instantOffersCopy.onlineStatus;
        }
        if ((i2 & 4) != 0) {
            str3 = instantOffersCopy.offlineStatus;
        }
        return instantOffersCopy.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOnlineStatus() {
        return this.onlineStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfflineStatus() {
        return this.offlineStatus;
    }

    public final InstantOffersCopy copy(String title, String onlineStatus, String offlineStatus) {
        Intrinsics.checkNotNullParameter(onlineStatus, "onlineStatus");
        Intrinsics.checkNotNullParameter(offlineStatus, "offlineStatus");
        return new InstantOffersCopy(title, onlineStatus, offlineStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InstantOffersCopy)) {
            return false;
        }
        InstantOffersCopy instantOffersCopy = (InstantOffersCopy) other;
        return Intrinsics.areEqual(this.title, instantOffersCopy.title) && Intrinsics.areEqual(this.onlineStatus, instantOffersCopy.onlineStatus) && Intrinsics.areEqual(this.offlineStatus, instantOffersCopy.offlineStatus);
    }

    public final String getOfflineStatus() {
        return this.offlineStatus;
    }

    public final String getOnlineStatus() {
        return this.onlineStatus;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        return this.offlineStatus.hashCode() + c$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, 31, this.onlineStatus);
    }

    public String toString() {
        String str = this.title;
        String str2 = this.onlineStatus;
        return G$$ExternalSyntheticOutline0.m(MetricSchema$$ExternalSyntheticOutline2.m("InstantOffersCopy(title=", str, ", onlineStatus=", str2, ", offlineStatus="), this.offlineStatus, CrashDetailKeys.CLOSED_PARENTHESIS);
    }
}
