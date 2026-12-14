package com.amazon.rabbit.android.presentation.view;

import a.F$$ExternalSyntheticOutline0;
import androidx.activity.BackEventCompat$$ExternalSyntheticOutline3;
import androidx.camera.camera2.internal.Camera2CapturePipeline$$ExternalSyntheticOutline0;
import com.amazon.rabbit.android.log.crash.CrashDetailKeys;
import defpackage.MetricSchema$$ExternalSyntheticOutline1;
import kotlin.Metadata;

/* JADX INFO: compiled from: BulkPackagesProgressData.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003JY\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006%"}, d2 = {"Lcom/amazon/rabbit/android/presentation/view/BulkPackagesProgressData;", "", "bulkPackageCount", "", "bulkPackageProgress", "toteCount", "stopCount", "percentage", "nonBulkPackageCount", "nonBulkPackageProgress", "nonBulkTotalPackageCount", "<init>", "(IIIIIIII)V", "getBulkPackageCount", "()I", "getBulkPackageProgress", "getToteCount", "getStopCount", "getPercentage", "getNonBulkPackageCount", "getNonBulkPackageProgress", "getNonBulkTotalPackageCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "", "RabbitAndroidItinerary_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BulkPackagesProgressData {
    private final int bulkPackageCount;
    private final int bulkPackageProgress;
    private final int nonBulkPackageCount;
    private final int nonBulkPackageProgress;
    private final int nonBulkTotalPackageCount;
    private final int percentage;
    private final int stopCount;
    private final int toteCount;

    public BulkPackagesProgressData(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.bulkPackageCount = i2;
        this.bulkPackageProgress = i3;
        this.toteCount = i4;
        this.stopCount = i5;
        this.percentage = i6;
        this.nonBulkPackageCount = i7;
        this.nonBulkPackageProgress = i8;
        this.nonBulkTotalPackageCount = i9;
    }

    public static /* synthetic */ BulkPackagesProgressData copy$default(BulkPackagesProgressData bulkPackagesProgressData, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            i2 = bulkPackagesProgressData.bulkPackageCount;
        }
        if ((i10 & 2) != 0) {
            i3 = bulkPackagesProgressData.bulkPackageProgress;
        }
        if ((i10 & 4) != 0) {
            i4 = bulkPackagesProgressData.toteCount;
        }
        if ((i10 & 8) != 0) {
            i5 = bulkPackagesProgressData.stopCount;
        }
        if ((i10 & 16) != 0) {
            i6 = bulkPackagesProgressData.percentage;
        }
        if ((i10 & 32) != 0) {
            i7 = bulkPackagesProgressData.nonBulkPackageCount;
        }
        if ((i10 & 64) != 0) {
            i8 = bulkPackagesProgressData.nonBulkPackageProgress;
        }
        if ((i10 & 128) != 0) {
            i9 = bulkPackagesProgressData.nonBulkTotalPackageCount;
        }
        int i11 = i8;
        int i12 = i9;
        int i13 = i6;
        int i14 = i7;
        return bulkPackagesProgressData.copy(i2, i3, i4, i5, i13, i14, i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBulkPackageCount() {
        return this.bulkPackageCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBulkPackageProgress() {
        return this.bulkPackageProgress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getToteCount() {
        return this.toteCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStopCount() {
        return this.stopCount;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getNonBulkPackageCount() {
        return this.nonBulkPackageCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getNonBulkPackageProgress() {
        return this.nonBulkPackageProgress;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getNonBulkTotalPackageCount() {
        return this.nonBulkTotalPackageCount;
    }

    public final BulkPackagesProgressData copy(int bulkPackageCount, int bulkPackageProgress, int toteCount, int stopCount, int percentage, int nonBulkPackageCount, int nonBulkPackageProgress, int nonBulkTotalPackageCount) {
        return new BulkPackagesProgressData(bulkPackageCount, bulkPackageProgress, toteCount, stopCount, percentage, nonBulkPackageCount, nonBulkPackageProgress, nonBulkTotalPackageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BulkPackagesProgressData)) {
            return false;
        }
        BulkPackagesProgressData bulkPackagesProgressData = (BulkPackagesProgressData) other;
        return this.bulkPackageCount == bulkPackagesProgressData.bulkPackageCount && this.bulkPackageProgress == bulkPackagesProgressData.bulkPackageProgress && this.toteCount == bulkPackagesProgressData.toteCount && this.stopCount == bulkPackagesProgressData.stopCount && this.percentage == bulkPackagesProgressData.percentage && this.nonBulkPackageCount == bulkPackagesProgressData.nonBulkPackageCount && this.nonBulkPackageProgress == bulkPackagesProgressData.nonBulkPackageProgress && this.nonBulkTotalPackageCount == bulkPackagesProgressData.nonBulkTotalPackageCount;
    }

    public final int getBulkPackageCount() {
        return this.bulkPackageCount;
    }

    public final int getBulkPackageProgress() {
        return this.bulkPackageProgress;
    }

    public final int getNonBulkPackageCount() {
        return this.nonBulkPackageCount;
    }

    public final int getNonBulkPackageProgress() {
        return this.nonBulkPackageProgress;
    }

    public final int getNonBulkTotalPackageCount() {
        return this.nonBulkTotalPackageCount;
    }

    public final int getPercentage() {
        return this.percentage;
    }

    public final int getStopCount() {
        return this.stopCount;
    }

    public final int getToteCount() {
        return this.toteCount;
    }

    public int hashCode() {
        return Integer.hashCode(this.nonBulkTotalPackageCount) + F$$ExternalSyntheticOutline0.m(this.nonBulkPackageProgress, F$$ExternalSyntheticOutline0.m(this.nonBulkPackageCount, F$$ExternalSyntheticOutline0.m(this.percentage, F$$ExternalSyntheticOutline0.m(this.stopCount, F$$ExternalSyntheticOutline0.m(this.toteCount, F$$ExternalSyntheticOutline0.m(this.bulkPackageProgress, Integer.hashCode(this.bulkPackageCount) * 31, 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        int i2 = this.bulkPackageCount;
        int i3 = this.bulkPackageProgress;
        int i4 = this.toteCount;
        int i5 = this.stopCount;
        int i6 = this.percentage;
        int i7 = this.nonBulkPackageCount;
        int i8 = this.nonBulkPackageProgress;
        int i9 = this.nonBulkTotalPackageCount;
        StringBuilder sbM = Camera2CapturePipeline$$ExternalSyntheticOutline0.m("BulkPackagesProgressData(bulkPackageCount=", i2, ", bulkPackageProgress=", i3, ", toteCount=");
        MetricSchema$$ExternalSyntheticOutline1.m(i4, i5, ", stopCount=", ", percentage=", sbM);
        MetricSchema$$ExternalSyntheticOutline1.m(i6, i7, ", nonBulkPackageCount=", ", nonBulkPackageProgress=", sbM);
        return BackEventCompat$$ExternalSyntheticOutline3.m(i8, i9, ", nonBulkTotalPackageCount=", CrashDetailKeys.CLOSED_PARENTHESIS, sbM);
    }
}
