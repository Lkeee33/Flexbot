package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.mobile.attestation.AttestationMetricValue;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RouteProgressCountsData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\"\u001a\u00020#J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u000bHÆ\u0003JY\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00100\u001a\u000201HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u0011R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00062"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/RouteProgressCountsData;", "", "totalStopCount", "", "totalLocationCount", "totalPackageCount", "remainingStopCount", "remainingLocationCount", "remainingPackageCount", "totalGroupStopCount", "hasUnknownPickups", "", "<init>", "(IIIIIIIZ)V", "getTotalStopCount", "()I", "setTotalStopCount", "(I)V", "getTotalLocationCount", "setTotalLocationCount", "getTotalPackageCount", "setTotalPackageCount", "getRemainingStopCount", "setRemainingStopCount", "getRemainingLocationCount", "setRemainingLocationCount", "getRemainingPackageCount", "setRemainingPackageCount", "getTotalGroupStopCount", "setTotalGroupStopCount", "getHasUnknownPickups", "()Z", "setHasUnknownPickups", "(Z)V", AttestationMetricValue.FLOW_RESET, "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteProgressCountsData {
    private boolean hasUnknownPickups;
    private int remainingLocationCount;
    private int remainingPackageCount;
    private int remainingStopCount;
    private int totalGroupStopCount;
    private int totalLocationCount;
    private int totalPackageCount;
    private int totalStopCount;

    public RouteProgressCountsData() {
        this(0, 0, 0, 0, 0, 0, 0, false, 255, null);
    }

    public RouteProgressCountsData(int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
        this.totalStopCount = i2;
        this.totalLocationCount = i3;
        this.totalPackageCount = i4;
        this.remainingStopCount = i5;
        this.remainingLocationCount = i6;
        this.remainingPackageCount = i7;
        this.totalGroupStopCount = i8;
        this.hasUnknownPickups = z2;
    }

    public /* synthetic */ RouteProgressCountsData(int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this((i9 & 1) != 0 ? 0 : i2, (i9 & 2) != 0 ? 0 : i3, (i9 & 4) != 0 ? 0 : i4, (i9 & 8) != 0 ? 0 : i5, (i9 & 16) != 0 ? 0 : i6, (i9 & 32) != 0 ? 0 : i7, (i9 & 64) != 0 ? 0 : i8, (i9 & 128) != 0 ? false : z2);
    }

    public static /* synthetic */ RouteProgressCountsData copy$default(RouteProgressCountsData routeProgressCountsData, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i2 = routeProgressCountsData.totalStopCount;
        }
        if ((i9 & 2) != 0) {
            i3 = routeProgressCountsData.totalLocationCount;
        }
        if ((i9 & 4) != 0) {
            i4 = routeProgressCountsData.totalPackageCount;
        }
        if ((i9 & 8) != 0) {
            i5 = routeProgressCountsData.remainingStopCount;
        }
        if ((i9 & 16) != 0) {
            i6 = routeProgressCountsData.remainingLocationCount;
        }
        if ((i9 & 32) != 0) {
            i7 = routeProgressCountsData.remainingPackageCount;
        }
        if ((i9 & 64) != 0) {
            i8 = routeProgressCountsData.totalGroupStopCount;
        }
        if ((i9 & 128) != 0) {
            z2 = routeProgressCountsData.hasUnknownPickups;
        }
        int i10 = i8;
        boolean z3 = z2;
        int i11 = i6;
        int i12 = i7;
        return routeProgressCountsData.copy(i2, i3, i4, i5, i11, i12, i10, z3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalStopCount() {
        return this.totalStopCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotalLocationCount() {
        return this.totalLocationCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalPackageCount() {
        return this.totalPackageCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getRemainingStopCount() {
        return this.remainingStopCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRemainingLocationCount() {
        return this.remainingLocationCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRemainingPackageCount() {
        return this.remainingPackageCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalGroupStopCount() {
        return this.totalGroupStopCount;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasUnknownPickups() {
        return this.hasUnknownPickups;
    }

    public final RouteProgressCountsData copy(int totalStopCount, int totalLocationCount, int totalPackageCount, int remainingStopCount, int remainingLocationCount, int remainingPackageCount, int totalGroupStopCount, boolean hasUnknownPickups) {
        return new RouteProgressCountsData(totalStopCount, totalLocationCount, totalPackageCount, remainingStopCount, remainingLocationCount, remainingPackageCount, totalGroupStopCount, hasUnknownPickups);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteProgressCountsData)) {
            return false;
        }
        RouteProgressCountsData routeProgressCountsData = (RouteProgressCountsData) other;
        return this.totalStopCount == routeProgressCountsData.totalStopCount && this.totalLocationCount == routeProgressCountsData.totalLocationCount && this.totalPackageCount == routeProgressCountsData.totalPackageCount && this.remainingStopCount == routeProgressCountsData.remainingStopCount && this.remainingLocationCount == routeProgressCountsData.remainingLocationCount && this.remainingPackageCount == routeProgressCountsData.remainingPackageCount && this.totalGroupStopCount == routeProgressCountsData.totalGroupStopCount && this.hasUnknownPickups == routeProgressCountsData.hasUnknownPickups;
    }

    public final boolean getHasUnknownPickups() {
        return this.hasUnknownPickups;
    }

    public final int getRemainingLocationCount() {
        return this.remainingLocationCount;
    }

    public final int getRemainingPackageCount() {
        return this.remainingPackageCount;
    }

    public final int getRemainingStopCount() {
        return this.remainingStopCount;
    }

    public final int getTotalGroupStopCount() {
        return this.totalGroupStopCount;
    }

    public final int getTotalLocationCount() {
        return this.totalLocationCount;
    }

    public final int getTotalPackageCount() {
        return this.totalPackageCount;
    }

    public final int getTotalStopCount() {
        return this.totalStopCount;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasUnknownPickups) + F$$ExternalSyntheticOutline0.m(this.totalGroupStopCount, F$$ExternalSyntheticOutline0.m(this.remainingPackageCount, F$$ExternalSyntheticOutline0.m(this.remainingLocationCount, F$$ExternalSyntheticOutline0.m(this.remainingStopCount, F$$ExternalSyntheticOutline0.m(this.totalPackageCount, F$$ExternalSyntheticOutline0.m(this.totalLocationCount, Integer.hashCode(this.totalStopCount) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void reset() {
        this.totalStopCount = 0;
        this.totalLocationCount = 0;
        this.totalPackageCount = 0;
        this.remainingStopCount = 0;
        this.remainingLocationCount = 0;
        this.remainingPackageCount = 0;
        this.totalGroupStopCount = 0;
        this.hasUnknownPickups = false;
    }

    public final void setHasUnknownPickups(boolean z2) {
        this.hasUnknownPickups = z2;
    }

    public final void setRemainingLocationCount(int i2) {
        this.remainingLocationCount = i2;
    }

    public final void setRemainingPackageCount(int i2) {
        this.remainingPackageCount = i2;
    }

    public final void setRemainingStopCount(int i2) {
        this.remainingStopCount = i2;
    }

    public final void setTotalGroupStopCount(int i2) {
        this.totalGroupStopCount = i2;
    }

    public final void setTotalLocationCount(int i2) {
        this.totalLocationCount = i2;
    }

    public final void setTotalPackageCount(int i2) {
        this.totalPackageCount = i2;
    }

    public final void setTotalStopCount(int i2) {
        this.totalStopCount = i2;
    }

    public String toString() {
        int i2 = this.totalStopCount;
        int i3 = this.totalLocationCount;
        int i4 = this.totalPackageCount;
        int i5 = this.remainingStopCount;
        int i6 = this.remainingLocationCount;
        int i7 = this.remainingPackageCount;
        int i8 = this.totalGroupStopCount;
        boolean z2 = this.hasUnknownPickups;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RouteProgressCountsData(totalStopCount=", i2, ", totalLocationCount=", i3, ", totalPackageCount=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", remainingStopCount=", ", remainingLocationCount=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", remainingPackageCount=", ", totalGroupStopCount=", sbM);
        sbM.append(i8);
        sbM.append(", hasUnknownPickups=");
        sbM.append(z2);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
