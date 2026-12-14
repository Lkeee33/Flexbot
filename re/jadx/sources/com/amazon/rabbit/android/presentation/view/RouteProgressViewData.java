package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RouteProgressViewData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003Js\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010*\u001a\u00020+HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/RouteProgressViewData;", "", "remainingStopCount", "", "remainingLocationCount", "remainingPackageCount", "stopProgress", "locationProgress", "packageProgress", "totalGroupStopCount", "unknownPickupsInfo", "Lkotlin/Pair;", "bulkPackagesProgress", "Lcom/amazon/rabbit/android/presentation/view/BulkPackagesProgressData;", "<init>", "(IIIIIIILkotlin/Pair;Lcom/amazon/rabbit/android/presentation/view/BulkPackagesProgressData;)V", "getRemainingStopCount", "()I", "getRemainingLocationCount", "getRemainingPackageCount", "getStopProgress", "getLocationProgress", "getPackageProgress", "getTotalGroupStopCount", "getUnknownPickupsInfo", "()Lkotlin/Pair;", "getBulkPackagesProgress", "()Lcom/amazon/rabbit/android/presentation/view/BulkPackagesProgressData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RouteProgressViewData {
    private final BulkPackagesProgressData bulkPackagesProgress;
    private final int locationProgress;
    private final int packageProgress;
    private final int remainingLocationCount;
    private final int remainingPackageCount;
    private final int remainingStopCount;
    private final int stopProgress;
    private final int totalGroupStopCount;
    private final Pair<Integer, Integer> unknownPickupsInfo;

    public RouteProgressViewData(int i2, int i3, int i4, int i5, int i6, int i7, int i8, Pair<Integer, Integer> pair, BulkPackagesProgressData bulkPackagesProgressData) {
        this.remainingStopCount = i2;
        this.remainingLocationCount = i3;
        this.remainingPackageCount = i4;
        this.stopProgress = i5;
        this.locationProgress = i6;
        this.packageProgress = i7;
        this.totalGroupStopCount = i8;
        this.unknownPickupsInfo = pair;
        this.bulkPackagesProgress = bulkPackagesProgressData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RouteProgressViewData copy$default(RouteProgressViewData routeProgressViewData, int i2, int i3, int i4, int i5, int i6, int i7, int i8, Pair pair, BulkPackagesProgressData bulkPackagesProgressData, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            i2 = routeProgressViewData.remainingStopCount;
        }
        if ((i9 & 2) != 0) {
            i3 = routeProgressViewData.remainingLocationCount;
        }
        if ((i9 & 4) != 0) {
            i4 = routeProgressViewData.remainingPackageCount;
        }
        if ((i9 & 8) != 0) {
            i5 = routeProgressViewData.stopProgress;
        }
        if ((i9 & 16) != 0) {
            i6 = routeProgressViewData.locationProgress;
        }
        if ((i9 & 32) != 0) {
            i7 = routeProgressViewData.packageProgress;
        }
        if ((i9 & 64) != 0) {
            i8 = routeProgressViewData.totalGroupStopCount;
        }
        if ((i9 & 128) != 0) {
            pair = routeProgressViewData.unknownPickupsInfo;
        }
        if ((i9 & 256) != 0) {
            bulkPackagesProgressData = routeProgressViewData.bulkPackagesProgress;
        }
        Pair pair2 = pair;
        BulkPackagesProgressData bulkPackagesProgressData2 = bulkPackagesProgressData;
        int i10 = i7;
        int i11 = i8;
        int i12 = i6;
        int i13 = i4;
        return routeProgressViewData.copy(i2, i3, i13, i5, i12, i10, i11, pair2, bulkPackagesProgressData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRemainingStopCount() {
        return this.remainingStopCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemainingLocationCount() {
        return this.remainingLocationCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRemainingPackageCount() {
        return this.remainingPackageCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStopProgress() {
        return this.stopProgress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLocationProgress() {
        return this.locationProgress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPackageProgress() {
        return this.packageProgress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTotalGroupStopCount() {
        return this.totalGroupStopCount;
    }

    public final Pair<Integer, Integer> component8() {
        return this.unknownPickupsInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final BulkPackagesProgressData getBulkPackagesProgress() {
        return this.bulkPackagesProgress;
    }

    public final RouteProgressViewData copy(int remainingStopCount, int remainingLocationCount, int remainingPackageCount, int stopProgress, int locationProgress, int packageProgress, int totalGroupStopCount, Pair<Integer, Integer> unknownPickupsInfo, BulkPackagesProgressData bulkPackagesProgress) {
        return new RouteProgressViewData(remainingStopCount, remainingLocationCount, remainingPackageCount, stopProgress, locationProgress, packageProgress, totalGroupStopCount, unknownPickupsInfo, bulkPackagesProgress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteProgressViewData)) {
            return false;
        }
        RouteProgressViewData routeProgressViewData = (RouteProgressViewData) other;
        return this.remainingStopCount == routeProgressViewData.remainingStopCount && this.remainingLocationCount == routeProgressViewData.remainingLocationCount && this.remainingPackageCount == routeProgressViewData.remainingPackageCount && this.stopProgress == routeProgressViewData.stopProgress && this.locationProgress == routeProgressViewData.locationProgress && this.packageProgress == routeProgressViewData.packageProgress && this.totalGroupStopCount == routeProgressViewData.totalGroupStopCount && Intrinsics.areEqual(this.unknownPickupsInfo, routeProgressViewData.unknownPickupsInfo) && Intrinsics.areEqual(this.bulkPackagesProgress, routeProgressViewData.bulkPackagesProgress);
    }

    public final BulkPackagesProgressData getBulkPackagesProgress() {
        return this.bulkPackagesProgress;
    }

    public final int getLocationProgress() {
        return this.locationProgress;
    }

    public final int getPackageProgress() {
        return this.packageProgress;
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

    public final int getStopProgress() {
        return this.stopProgress;
    }

    public final int getTotalGroupStopCount() {
        return this.totalGroupStopCount;
    }

    public final Pair<Integer, Integer> getUnknownPickupsInfo() {
        return this.unknownPickupsInfo;
    }

    public int hashCode() {
        int iM = F$$ExternalSyntheticOutline0.m(this.totalGroupStopCount, F$$ExternalSyntheticOutline0.m(this.packageProgress, F$$ExternalSyntheticOutline0.m(this.locationProgress, F$$ExternalSyntheticOutline0.m(this.stopProgress, F$$ExternalSyntheticOutline0.m(this.remainingPackageCount, F$$ExternalSyntheticOutline0.m(this.remainingLocationCount, Integer.hashCode(this.remainingStopCount) * 31, 31), 31), 31), 31), 31), 31);
        Pair<Integer, Integer> pair = this.unknownPickupsInfo;
        int iHashCode = (iM + (pair == null ? 0 : pair.hashCode())) * 31;
        BulkPackagesProgressData bulkPackagesProgressData = this.bulkPackagesProgress;
        return iHashCode + (bulkPackagesProgressData != null ? bulkPackagesProgressData.hashCode() : 0);
    }

    public String toString() {
        int i2 = this.remainingStopCount;
        int i3 = this.remainingLocationCount;
        int i4 = this.remainingPackageCount;
        int i5 = this.stopProgress;
        int i6 = this.locationProgress;
        int i7 = this.packageProgress;
        int i8 = this.totalGroupStopCount;
        Pair<Integer, Integer> pair = this.unknownPickupsInfo;
        BulkPackagesProgressData bulkPackagesProgressData = this.bulkPackagesProgress;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("RouteProgressViewData(remainingStopCount=", i2, ", remainingLocationCount=", i3, ", remainingPackageCount=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", stopProgress=", ", locationProgress=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", packageProgress=", ", totalGroupStopCount=", sbM);
        sbM.append(i8);
        sbM.append(", unknownPickupsInfo=");
        sbM.append(pair);
        sbM.append(", bulkPackagesProgress=");
        sbM.append(bulkPackagesProgressData);
        sbM.append(CrashDetailKeys.CLOSED_PARENTHESIS);
        return sbM.toString();
    }
}
